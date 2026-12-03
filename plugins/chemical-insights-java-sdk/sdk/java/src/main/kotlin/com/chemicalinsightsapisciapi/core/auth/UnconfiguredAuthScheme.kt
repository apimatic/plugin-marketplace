package com.chemicalinsightsapisciapi.core.auth

import com.chemicalinsightsapisciapi.core.exceptions.AuthException
import com.chemicalinsightsapisciapi.core.http.HttpRequest
import com.chemicalinsightsapisciapi.core.models.CallContext
import java.util.concurrent.CompletableFuture

internal class UnconfiguredAuthScheme(val name: String) : AuthScheme {

    override fun apply(request: HttpRequest.Builder): AuthOutcome =
        throw AuthException.unconfigured(CallContext.of(request), missingAlternatives())

    override fun applyAsync(request: HttpRequest.Builder): CompletableFuture<AuthOutcome> =
        CompletableFuture.completedFuture(request).thenApply { builder -> apply(builder) }
}
