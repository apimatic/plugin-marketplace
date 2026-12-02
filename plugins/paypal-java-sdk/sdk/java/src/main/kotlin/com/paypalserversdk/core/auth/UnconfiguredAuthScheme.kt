package com.paypalserversdk.core.auth

import com.paypalserversdk.core.exceptions.AuthException
import com.paypalserversdk.core.http.HttpRequest
import com.paypalserversdk.core.models.CallContext
import java.util.concurrent.CompletableFuture

internal class UnconfiguredAuthScheme(val name: String) : AuthScheme {

    override fun apply(request: HttpRequest.Builder): AuthOutcome =
        throw AuthException.unconfigured(CallContext.of(request), missingAlternatives())

    override fun applyAsync(request: HttpRequest.Builder): CompletableFuture<AuthOutcome> =
        CompletableFuture.completedFuture(request).thenApply { builder -> apply(builder) }
}
