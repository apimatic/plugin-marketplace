package com.chemicalinsightsapisciapi.servers

import com.chemicalinsightsapisciapi.core.models.UrlTemplate

class SecondaryServerConfiguration private constructor(val baseUrl: String) {

    internal fun resolve(path: String): UrlTemplate = UrlTemplate(baseUrl, path)

    class Builder {
        private var baseUrl = "https://ulri-ci-api-dev-01.azurewebsites.net"

        fun baseUrl(baseUrl: String): Builder = apply { this.baseUrl = baseUrl }

        fun build(): SecondaryServerConfiguration = SecondaryServerConfiguration(baseUrl)
    }

    companion object {
        @JvmStatic fun builder(): Builder = Builder()

        @JvmStatic fun default(): SecondaryServerConfiguration = builder().build()
    }
}
