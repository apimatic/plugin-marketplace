package com.chemicalinsightsapisciapi.core.auth.oauth2

import java.util.concurrent.CompletableFuture
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors

/**
 * Gets the authorization code from the user: typically opens [authorizationUrl] in a browser, waits
 * for the redirect to the configured redirect URI, and returns its `code` query parameter. It runs
 * on first token acquisition and again whenever a refresh is rejected.
 */
fun interface AuthorizationCodePrompt {

    fun prompt(authorizationUrl: String): String

    /**
     * The async path's prompt. The default runs [prompt] on an SDK thread, never on the caller's
     * thread and never on an OkHttp dispatcher thread, since a person is waiting; override it to
     * prompt without a thread. Cancelling the returned future interrupts that thread.
     */
    fun promptAsync(authorizationUrl: String): CompletableFuture<String> {
        val prompted = CompletableFuture<String>()
        val prompting = promptExecutor.submit {
            try {
                prompted.complete(prompt(authorizationUrl))
            } catch (failure: Throwable) {
                prompted.completeExceptionally(failure)
            }
        }
        prompted.whenComplete { _, _ -> if (prompted.isCancelled) prompting.cancel(true) }
        return prompted
    }
}

private val promptExecutor: ExecutorService by lazy {
    Executors.newCachedThreadPool { runnable ->
        Thread(runnable, "sdk-auth-prompt").apply { isDaemon = true }
    }
}
