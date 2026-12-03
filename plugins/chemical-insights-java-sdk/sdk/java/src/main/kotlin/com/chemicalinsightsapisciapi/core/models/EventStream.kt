package com.chemicalinsightsapisciapi.core.models

import java.io.Closeable
import java.util.concurrent.atomic.AtomicBoolean
import java.util.function.Consumer

class EventStream<T : Any>
internal constructor(
    private val events: Iterator<T>,
    private val source: Closeable,
) : Iterable<T>, Closeable {

    private val iterated = AtomicBoolean()
    private val closed = AtomicBoolean()

    override fun iterator(): Iterator<T> {
        check(iterated.compareAndSet(false, true)) { "An event stream can be iterated only once" }
        check(!closed.get()) { "The event stream is closed" }
        return object : Iterator<T> {
            private var ready = false

            override fun hasNext(): Boolean {
                if (ready) return true
                if (closed.get()) return false
                ready =
                    try {
                        events.hasNext()
                    } catch (failure: Throwable) {
                        // close() from another thread aborts the read in progress; that is the end,
                        // not a failure.
                        if (closed.get() && failure is RuntimeException) return false
                        release(failure)
                        throw failure
                    }
                if (!ready) release(null)
                return ready
            }

            override fun next(): T {
                if (!hasNext()) throw NoSuchElementException("The event stream has ended")
                ready = false
                return events.next()
            }
        }
    }

    override fun forEach(action: Consumer<in T>) {
        try {
            for (event in this) action.accept(event)
        } finally {
            close()
        }
    }

    override fun close() = release(null)

    private fun release(failure: Throwable?) {
        if (!closed.compareAndSet(false, true)) return
        try {
            source.close()
        } catch (closeFailure: Exception) {
            failure?.addSuppressed(closeFailure)
        }
    }
}
