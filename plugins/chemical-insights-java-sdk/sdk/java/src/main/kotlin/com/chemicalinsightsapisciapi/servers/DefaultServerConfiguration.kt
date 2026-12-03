package com.chemicalinsightsapisciapi.servers

import com.chemicalinsightsapisciapi.core.models.UrlTemplate

class DefaultServerConfiguration private constructor(val baseUrl: String) {

    internal fun resolve(path: String): UrlTemplate = UrlTemplate(baseUrl, path)

    class Builder {
        private var baseUrl = "http://localhost:9300"

        fun baseUrl(baseUrl: String): Builder = apply { this.baseUrl = baseUrl }

        fun build(): DefaultServerConfiguration = DefaultServerConfiguration(baseUrl)
    }

    companion object {
        @JvmStatic fun builder(): Builder = Builder()

        @JvmStatic fun default(): DefaultServerConfiguration = builder().build()
    }
}
