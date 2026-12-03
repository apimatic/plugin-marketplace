package com.chemicalinsightsapisciapi.core.auth.oauth2

import com.chemicalinsightsapisciapi.core.auth.AuthOutcome
import com.chemicalinsightsapisciapi.core.auth.RevocableAuthScheme
import com.chemicalinsightsapisciapi.core.http.CancellationToken
import com.chemicalinsightsapisciapi.core.http.HttpRequest
import java.io.IOException
import java.io.InterruptedIOException
import java.time.Clock
import java.util.concurrent.CompletableFuture
import java.util.concurrent.CompletionException
import java.util.concurrent.locks.ReentrantLock
import kotlin.concurrent.withLock

// One token, fetched once at a time across the sync and async paths: whoever finds the cache empty
// fetches in its own mode, the callers that arrive meanwhile wait on that fetch, and a failed fetch
// stays with the caller that ran it. A caller that stops waiting leaves the fetch to the others,
// and the last one to leave cancels it. The two fetch functions are the grant, in each mode, as the
// owning scheme performs it; the async one is handed the token that cancels it.
internal class OAuth2TokenCache(
    private val clock: Clock,
    private val fetch: () -> OAuthToken,
    private val fetchAsync: (CancellationToken) -> CompletableFuture<OAuthToken>,
) : RevocableAuthScheme {

    private val lock = ReentrantLock()

    @Volatile private var cached: OAuthToken? = null

    private var inFlight: InFlight? = null

    override fun apply(request: HttpRequest.Builder): AuthOutcome {
        val token = token()
        request.setHeader("Authorization", "Bearer ${token.accessToken}")
        return AuthOutcome.Applied
    }

    // Cancelling the request's token ends this caller's wait; the fetch goes on while another
    // caller waits for it.
    override fun applyAsync(request: HttpRequest.Builder): CompletableFuture<AuthOutcome> {
        val acquiring = tokenAsync()
        val registration = request.cancellation.onCancel { acquiring.cancel(false) }
        return acquiring.handle<AuthOutcome> { token, failure ->
            registration.unregister()
            if (failure != null) throw failure
            request.setHeader("Authorization", "Bearer ${token.accessToken}")
            AuthOutcome.Applied
        }
    }

    // Drops the cached token only when it is the one the rejected request carried, so a token
    // issued after it survives and concurrent 401s cost one re-acquisition.
    override fun invalidate(rejected: HttpRequest) {
        val header = rejected.headers["Authorization"]?.singleOrNull() ?: return
        if (!header.startsWith("Bearer ", ignoreCase = true)) return
        val rejectedToken = header.substring("Bearer ".length)

        val current = cached
        if (current == null || current.accessToken != rejectedToken) return
        lock.withLock {
            if (cached?.accessToken == rejectedToken) cached = null
        }
    }

    @Throws(IOException::class)
    private fun token(): OAuthToken {
        while (true) {
            val cached = this.cached
            if (cached != null && !cached.isExpired(clock.instant())) return cached

            val waiting = CompletableFuture<OAuthToken?>()
            val waiter: (OAuthToken?) -> Unit = { fetched -> waiting.complete(fetched) }
            var owner = false
            val shared = lock.withLock {
                val current = this.cached
                if (current != null && !current.isExpired(clock.instant())) return current
                (inFlight
                        ?: InFlight().also { started ->
                            inFlight = started
                            owner = true
                        })
                    .also { joined -> joined.waiters.add(waiter) }
            }

            if (owner) {
                val token =
                    try {
                        fetch().received(clock.instant())
                    } catch (failure: Throwable) {
                        val waiters = lock.withLock {
                            inFlight = null
                            shared.waiters.toList().also { shared.waiters.clear() }
                        }
                        waiters.forEach { joined -> joined(null) }
                        throw failure
                    }
                val waiters = lock.withLock {
                    this.cached = token
                    inFlight = null
                    shared.waiters.toList().also { shared.waiters.clear() }
                }
                waiters.forEach { joined -> joined(token) }
                return token
            }

            val fetched =
                try {
                    waiting.get()
                } catch (_: InterruptedException) {
                    val last = lock.withLock {
                        shared.waiters.remove(waiter)
                        shared.waiters.isEmpty()
                    }
                    if (last) shared.cancellation.cancel()
                    Thread.currentThread().interrupt()
                    throw InterruptedIOException("Interrupted while waiting for a token.")
                }
            if (fetched != null) return fetched
        }
    }

    private fun tokenAsync(): CompletableFuture<OAuthToken> {
        val cached = this.cached
        if (cached != null && !cached.isExpired(clock.instant()))
            return CompletableFuture.completedFuture(cached)

        // Each caller gets its own future, so one caller's cancel never reaches another's.
        val own = CompletableFuture<OAuthToken>()
        val waiter: (OAuthToken?) -> Unit = { fetched ->
            if (fetched != null) {
                own.complete(fetched)
            } else if (!own.isDone) {
                // The fetch failed with the caller that ran it, so this caller fetches for itself.
                val retrying = tokenAsync()
                own.whenComplete { _, _ -> retrying.cancel(false) }
                retrying.whenComplete { retried, failure ->
                    if (failure != null) own.completeExceptionally(failure)
                    else own.complete(retried)
                }
            }
        }
        var owner = false
        val shared = lock.withLock {
            val current = this.cached
            if (current != null && !current.isExpired(clock.instant()))
                return CompletableFuture.completedFuture(current)
            (inFlight
                    ?: InFlight().also { started ->
                        inFlight = started
                        owner = true
                    })
                .also { joined -> joined.waiters.add(waiter) }
        }

        own.whenComplete { _, _ ->
            if (!own.isCancelled) return@whenComplete
            val last = lock.withLock {
                shared.waiters.remove(waiter)
                shared.waiters.isEmpty()
            }
            if (last) shared.cancellation.cancel()
        }
        if (!owner) return own

        // The fetch belongs to the cache from here on: it runs to its end even when this caller has
        // left.
        val fetching =
            try {
                fetchAsync(shared.cancellation)
            } catch (failure: Exception) {
                CompletableFuture<OAuthToken>().apply { completeExceptionally(failure) }
            }
        fetching.whenComplete { fetched, failure ->
            if (failure != null) {
                val waiters = lock.withLock {
                    inFlight = null
                    shared.waiters.remove(waiter)
                    shared.waiters.toList().also { shared.waiters.clear() }
                }
                waiters.forEach { joined -> joined(null) }
                own.completeExceptionally(
                    if (failure is CompletionException && failure.cause != null) failure.cause!!
                    else failure
                )
            } else {
                val token = fetched.received(clock.instant())
                val waiters = lock.withLock {
                    this.cached = token
                    inFlight = null
                    shared.waiters.toList().also { shared.waiters.clear() }
                }
                waiters.forEach { joined -> joined(token) }
            }
        }
        return own
    }

    // A fetch in flight. `waiters` has one entry per caller waiting on it, the caller that runs it
    // included, and is read and written under the lock; when the fetch ends each is handed the
    // token, or null when the fetch failed and the caller fetches for itself. `cancellation` stops
    // an async fetch once no caller is left waiting.
    private class InFlight {
        val cancellation = CancellationToken()
        val waiters = ArrayList<(OAuthToken?) -> Unit>()
    }
}
