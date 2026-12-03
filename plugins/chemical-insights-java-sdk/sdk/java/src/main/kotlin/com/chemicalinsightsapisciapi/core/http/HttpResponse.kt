package com.chemicalinsightsapisciapi.core.http

import java.io.Closeable
import java.io.InputStream

class HttpResponse(
    val statusCode: Int,
    headers: Map<String, List<String>>,
    val body: InputStream,
) : Closeable {

    val headers: Map<String, List<String>> = headers.toHeaderMap()

    override fun close() = body.close()
}
