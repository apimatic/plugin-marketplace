package com.chemicalinsightsapisciapi.core.auth

import com.chemicalinsightsapisciapi.core.exceptions.AuthException
import com.chemicalinsightsapisciapi.core.http.HttpRequest
import com.chemicalinsightsapisciapi.core.models.CallContext
import java.util.concurrent.CompletableFuture
import java.util.concurrent.CompletionException

internal interface AuthScheme {

    fun apply(request: HttpRequest.Builder): AuthOutcome

    fun applyAsync(request: HttpRequest.Builder): CompletableFuture<AuthOutcome>

    companion object {
        fun none(): AuthScheme = NoneAuthScheme

        fun all(vararg schemes: AuthScheme): AuthScheme {
            require(schemes.isNotEmpty()) { "Must provide at least one scheme." }
            return AllAuthScheme(schemes.toList())
        }

        fun any(vararg schemes: AuthScheme): AuthScheme {
            require(schemes.isNotEmpty()) { "Must provide at least one scheme." }
            return AnyAuthScheme(schemes.toList())
        }
    }
}

// A scheme with a token cache: a 401 hands it the request it was sent with, and it drops that
// token.
internal interface RevocableAuthScheme : AuthScheme {
    fun invalidate(rejected: HttpRequest)
}

// A scheme with one token per scope set, asked for the scheme to use at a call site that declares
// scopes.
internal interface ScopedAuthScheme : AuthScheme {
    fun forScopes(vararg scopes: String): AuthScheme
}

internal interface CompositeAuthScheme : RevocableAuthScheme {
    val isConfigured: Boolean

    val isRevocable: Boolean

    val missingAlternatives: List<List<String>>
}

internal fun AuthScheme.isConfigured(): Boolean =
    when (this) {
        is UnconfiguredAuthScheme -> false
        is CompositeAuthScheme -> isConfigured
        else -> true
    }

internal fun AuthScheme.missingAlternatives(): List<List<String>> =
    when (this) {
        is UnconfiguredAuthScheme -> listOf(listOf(name))
        is CompositeAuthScheme -> missingAlternatives
        else -> emptyList()
    }

internal fun AuthScheme.isRevocable(): Boolean =
    when (this) {
        is CompositeAuthScheme -> isRevocable
        else -> this is RevocableAuthScheme
    }

internal fun AuthScheme.invalidate(rejected: HttpRequest) {
    if (this is RevocableAuthScheme) invalidate(rejected)
}

internal fun AuthScheme.forScopes(vararg scopes: String): AuthScheme =
    if (this is ScopedAuthScheme) forScopes(*scopes) else this

internal fun AuthScheme.orAnonymous(): AuthScheme = AnonymousFallbackAuthScheme(this)

internal sealed class AuthOutcome {
    data object Applied : AuthOutcome()

    data class Unsatisfied(val schemes: List<String>) : AuthOutcome() {
        constructor(scheme: String) : this(listOf(scheme))

        init {
            require(schemes.isNotEmpty()) { "At least one unsatisfied scheme is required." }
        }
    }
}

private object NoneAuthScheme : AuthScheme {
    override fun apply(request: HttpRequest.Builder): AuthOutcome = AuthOutcome.Applied

    override fun applyAsync(request: HttpRequest.Builder): CompletableFuture<AuthOutcome> =
        CompletableFuture.completedFuture(AuthOutcome.Applied)
}

private class AllAuthScheme(private val schemes: List<AuthScheme>) : CompositeAuthScheme {

    override val isConfigured = schemes.all { scheme -> scheme.isConfigured() }

    override val isRevocable = isConfigured && schemes.any { scheme -> scheme.isRevocable() }

    override val missingAlternatives: List<List<String>>
        get() =
            if (isConfigured) emptyList()
            else listOf(schemes.flatMap { scheme -> scheme.missingAlternatives().flatten() })

    override fun apply(request: HttpRequest.Builder): AuthOutcome {
        if (!isConfigured)
            throw AuthException.unconfigured(CallContext.of(request), missingAlternatives)
        for (scheme in schemes) {
            val outcome = scheme.apply(request)
            if (outcome is AuthOutcome.Unsatisfied) return outcome
        }
        return AuthOutcome.Applied
    }

    // A member stops through the request's token, so the chain only checks it before starting the
    // next one.
    override fun applyAsync(request: HttpRequest.Builder): CompletableFuture<AuthOutcome> {
        var applying =
            CompletableFuture.completedFuture(request).thenApply<AuthOutcome> { builder ->
                if (!isConfigured)
                    throw AuthException.unconfigured(CallContext.of(builder), missingAlternatives)
                AuthOutcome.Applied
            }
        for (scheme in schemes) {
            applying = applying.thenCompose { outcome ->
                if (outcome is AuthOutcome.Unsatisfied)
                    return@thenCompose CompletableFuture.completedFuture(outcome)
                request.cancellation.throwIfCancelled()
                scheme.applyAsync(request)
            }
        }
        return applying
    }

    override fun invalidate(rejected: HttpRequest) = schemes.forEach { scheme ->
        scheme.invalidate(rejected)
    }
}

private class AnyAuthScheme(private val schemes: List<AuthScheme>) : CompositeAuthScheme {

    override val isConfigured = schemes.any { scheme -> scheme.isConfigured() }

    override val isRevocable = schemes.any { scheme -> scheme.isRevocable() }

    override val missingAlternatives: List<List<String>>
        get() =
            if (isConfigured) emptyList()
            else schemes.flatMap { scheme -> scheme.missingAlternatives() }

    override fun apply(request: HttpRequest.Builder): AuthOutcome {
        val failures = ArrayList<Throwable>()
        val unsatisfied = ArrayList<String>()
        for (scheme in schemes) {
            if (!scheme.isConfigured()) continue
            try {
                when (val outcome = scheme.apply(request)) {
                    AuthOutcome.Applied -> return outcome
                    is AuthOutcome.Unsatisfied -> unsatisfied.addAll(outcome.schemes)
                }
            } catch (failure: Exception) {
                if (Thread.currentThread().isInterrupted) throw failure
                failures.add(failure)
            }
        }
        if (failures.isNotEmpty())
            throw AuthException.failed(CallContext.of(request), failures, unsatisfied)
        if (unsatisfied.isNotEmpty()) return AuthOutcome.Unsatisfied(unsatisfied.distinct())
        throw AuthException.unconfigured(CallContext.of(request), missingAlternatives)
    }

    // A member stops through the request's token, so the chain only checks it before starting the
    // next one.
    override fun applyAsync(request: HttpRequest.Builder): CompletableFuture<AuthOutcome> {
        val failures = ArrayList<Throwable>()
        val unsatisfied = ArrayList<String>()
        var trying: CompletableFuture<AuthOutcome?> = CompletableFuture.completedFuture(null)
        for (scheme in schemes) {
            if (!scheme.isConfigured()) continue
            trying = trying.thenCompose { applied ->
                if (applied != null) return@thenCompose CompletableFuture.completedFuture(applied)
                request.cancellation.throwIfCancelled()
                // A member reports a failure through its future, but one that throws instead is a
                // failure all the same, as the sync path's try around apply() treats it; what to
                // record is decided in handle below.
                val applying =
                    try {
                        scheme.applyAsync(request)
                    } catch (failure: Exception) {
                        CompletableFuture<AuthOutcome>().apply { completeExceptionally(failure) }
                    }
                applying.handle { outcome, failure ->
                    // A member that the call's cancel stopped did not fail: the call ends here as
                    // cancelled.
                    request.cancellation.throwIfCancelled()
                    val cause =
                        if (failure is CompletionException && failure.cause != null) failure.cause!!
                        else failure
                    when {
                        // Only an Exception is a scheme failure to record, as on the sync path; an
                        // Error propagates.
                        cause != null && cause !is Exception -> throw cause
                        cause != null -> failures.add(cause)
                        outcome == AuthOutcome.Applied -> return@handle outcome
                        outcome is AuthOutcome.Unsatisfied -> unsatisfied.addAll(outcome.schemes)
                    }
                    null
                }
            }
        }
        return trying.thenApply { applied ->
            when {
                applied != null -> applied
                failures.isNotEmpty() ->
                    throw AuthException.failed(CallContext.of(request), failures, unsatisfied)
                unsatisfied.isNotEmpty() -> AuthOutcome.Unsatisfied(unsatisfied.distinct())
                else ->
                    throw AuthException.unconfigured(CallContext.of(request), missingAlternatives)
            }
        }
    }

    override fun invalidate(rejected: HttpRequest) = schemes.forEach { scheme ->
        scheme.invalidate(rejected)
    }
}

private class AnonymousFallbackAuthScheme(private val scheme: AuthScheme) : CompositeAuthScheme {

    override val isConfigured = true

    override val isRevocable = scheme.isRevocable()

    override val missingAlternatives: List<List<String>> = emptyList()

    override fun apply(request: HttpRequest.Builder): AuthOutcome =
        if (scheme.isConfigured()) scheme.apply(request) else AuthOutcome.Applied

    override fun applyAsync(request: HttpRequest.Builder): CompletableFuture<AuthOutcome> =
        if (scheme.isConfigured()) scheme.applyAsync(request)
        else CompletableFuture.completedFuture(AuthOutcome.Applied)

    override fun invalidate(rejected: HttpRequest) = scheme.invalidate(rejected)
}
