package com.chemicalinsightsapisciapi.core

import com.chemicalinsightsapisciapi.core.http.CancellationToken
import java.util.concurrent.CompletableFuture

/**
 * The future a call hands to its caller. Cancelling it, or completing it with a failure, cancels
 * the call's token, and with it whatever the call is still doing: an authentication, a request in
 * flight, a wait before a retry, a body read. Completing it with a value leaves the call running;
 * the call discards its own result when that arrives.
 */
internal class CallFuture<T>(private val cancellation: CancellationToken) : CompletableFuture<T>() {

    override fun cancel(mayInterruptIfRunning: Boolean): Boolean {
        val cancelled = super.cancel(mayInterruptIfRunning)
        if (cancelled) cancellation.cancel()
        return cancelled
    }

    override fun completeExceptionally(failure: Throwable): Boolean {
        val failed = super.completeExceptionally(failure)
        if (failed) cancellation.cancel()
        return failed
    }

    // An override on a Java 9+ runtime, where thenApply and the other stage methods call it for the
    // future they return. Java 8 has no such method, so there it is never called and a derived
    // future is a plain one.
    fun <U> newIncompleteFuture(): CompletableFuture<U> = DerivedFuture(this)
}

private class DerivedFuture<T>(private val parent: CompletableFuture<*>) : CompletableFuture<T>() {

    override fun cancel(mayInterruptIfRunning: Boolean): Boolean {
        val cancelled = super.cancel(mayInterruptIfRunning)
        if (cancelled) parent.cancel(mayInterruptIfRunning)
        return cancelled
    }

    override fun completeExceptionally(failure: Throwable): Boolean {
        val failed = super.completeExceptionally(failure)
        if (failed) parent.completeExceptionally(failure)
        return failed
    }

    fun <U> newIncompleteFuture(): CompletableFuture<U> = DerivedFuture(this)
}
