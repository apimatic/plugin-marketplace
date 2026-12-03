package com.chemicalinsightsapisciapi.core.http

import java.net.URI
import java.util.Collections
import java.util.TreeMap

class HttpRequest
private constructor(
    val method: HttpMethod,
    val uri: URI,
    val headers: Map<String, List<String>>,
    val body: HttpRequestBody?,
    internal val cancellation: CancellationToken,
) {

    class Builder(val method: HttpMethod, uri: URI) {
        var uri: URI = uri
            private set

        private val headers: MutableMap<String, MutableList<String>> =
            TreeMap(String.CASE_INSENSITIVE_ORDER)
        private var body: HttpRequestBody? = null

        // The cancel signal of the call this request belongs to; a request built outside a call
        // gets its own.
        internal var cancellation: CancellationToken = CancellationToken()
            private set

        fun uri(uri: URI): Builder = apply { this.uri = uri }

        fun header(name: String): List<String> = headers[name].orEmpty().toList()

        fun addHeader(name: String, value: String): Builder = apply {
            headers.getOrPut(name) { ArrayList() }.add(value)
        }

        fun setHeader(name: String, value: String): Builder = apply {
            headers.remove(name)
            headers[name] = arrayListOf(value)
        }

        fun body(body: HttpRequestBody?): Builder = apply { this.body = body }

        internal fun cancellation(cancellation: CancellationToken): Builder = apply {
            this.cancellation = cancellation
        }

        fun build(): HttpRequest =
            HttpRequest(
                method = method,
                uri = uri,
                headers = headers.toHeaderMap(),
                body = body,
                cancellation = cancellation,
            )
    }

    companion object {
        @JvmStatic fun builder(method: HttpMethod, uri: URI): Builder = Builder(method, uri)
    }
}

internal fun Map<String, List<String>>.toHeaderMap(): Map<String, List<String>> {
    val headers = TreeMap<String, List<String>>(String.CASE_INSENSITIVE_ORDER)
    forEach { (name, values) ->
        headers[name] = Collections.unmodifiableList(headers[name].orEmpty() + values)
    }
    return Collections.unmodifiableMap(headers)
}
