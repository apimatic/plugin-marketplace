package com.chemicalinsightsapisciapi

import com.chemicalinsightsapisciapi.core.models.UrlTemplate

internal class Server(private val configuration: ServerConfiguration) {

    fun default_(path: String): UrlTemplate = configuration.default_.resolve(path)

    fun secondary(path: String): UrlTemplate = configuration.secondary.resolve(path)
}
