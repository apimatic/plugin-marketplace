package com.chemicalinsightsapisciapi.core.http

import java.io.IOException
import java.util.concurrent.CompletableFuture

interface HttpClient {
    @Throws(IOException::class) fun execute(request: HttpRequest): HttpResponse

    fun executeAsync(request: HttpRequest): CompletableFuture<HttpResponse>
}
