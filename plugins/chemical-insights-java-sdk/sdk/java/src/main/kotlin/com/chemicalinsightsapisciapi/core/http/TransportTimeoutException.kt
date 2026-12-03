package com.chemicalinsightsapisciapi.core.http

import java.io.IOException
import java.net.SocketTimeoutException
import java.time.Duration

/**
 * A call that ran past a limit of its transport: no response headers within the transport's
 * timeout, or no more of the response body within the read timeout the call ran under. It is a
 * [SocketTimeoutException], the JDK's own timeout for a read, so a caller reading a body sees the
 * type a socket gives, it is retried like any other transport failure and it is never read as a
 * cancel.
 */
internal class TransportTimeoutException(val limit: Duration, cause: IOException?) :
    SocketTimeoutException("timeout") {
    init {
        if (cause != null) initCause(cause)
    }
}
