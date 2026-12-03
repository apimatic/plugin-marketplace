package com.chemicalinsightsapisciapi.core.http

import java.util.concurrent.CancellationException
import java.util.concurrent.CopyOnWriteArrayList
import java.util.concurrent.atomic.AtomicBoolean

/**
 * One call's cancel signal. Whatever starts work for the call registers how to stop it, and
 * cancelling the call runs each registered action once, on the thread that cancels. A token is
 * cancelled at most once and never reset.
 */
internal class CancellationToken {

    /** Takes back an action that no longer needs to run, because the work it stops has ended. */
    fun interface Registration {
        fun unregister()
    }

    private val cancelled = AtomicBoolean()
    private val actions = CopyOnWriteArrayList<() -> Unit>()

    val isCancelled: Boolean
        get() = cancelled.get()

    fun throwIfCancelled() {
        if (isCancelled) throw CancellationException("The call was cancelled.")
    }

    fun cancel() {
        if (!cancelled.compareAndSet(false, true)) return
        // An action runs only if this thread is the one that removes it, so a late onCancel cannot
        // run it twice.
        for (action in actions) {
            if (actions.remove(action)) action()
        }
    }

    /** Registers [action] to run on cancel; on a token already cancelled it runs now. */
    fun onCancel(action: () -> Unit): Registration {
        actions.add(action)
        if (isCancelled && actions.remove(action)) {
            action()
            return Registration {}
        }
        return Registration { actions.remove(action) }
    }
}
