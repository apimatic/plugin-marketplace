package com.chemicalinsightsapisciapi.core.http

import java.io.Closeable
import java.io.OutputStream

interface HttpRequestBody : Closeable {
    val contentType: String?

    /** Length in bytes; -1 (unknown) is sent chunked, override when the length is known. */
    val contentLength: Long
        get() = -1L

    /**
     * True when writeTo may run more than once (retry, redirect); false is the safe default for a
     * stream.
     */
    val repeatable: Boolean
        get() = false

    fun writeTo(outputStream: OutputStream)

    /**
     * Called once per execution by the transport; no checked exception for Java; no-op unless a
     * stream is held.
     */
    override fun close() {}
}
