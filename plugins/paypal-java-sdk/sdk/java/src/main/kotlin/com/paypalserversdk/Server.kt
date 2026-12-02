package com.paypalserversdk

import com.paypalserversdk.core.models.UrlTemplate

internal class Server(private val configuration: ServerConfiguration) {

    fun default_(path: String): UrlTemplate = configuration.default_.resolve(path)
}
