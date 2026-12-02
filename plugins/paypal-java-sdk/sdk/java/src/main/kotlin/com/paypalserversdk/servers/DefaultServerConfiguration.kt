package com.paypalserversdk.servers

import com.paypalserversdk.core.models.UrlTemplate

class DefaultServerConfiguration private constructor(val baseUrl: String) {

    internal fun resolve(path: String): UrlTemplate = UrlTemplate(baseUrl, path)

    class Builder {
        private var baseUrl = "https://api-m.sandbox.paypal.com"

        fun baseUrl(baseUrl: String): Builder = apply { this.baseUrl = baseUrl }

        fun build(): DefaultServerConfiguration = DefaultServerConfiguration(baseUrl)
    }

    companion object {
        @JvmStatic fun builder(): Builder = Builder()

        @JvmStatic fun default(): DefaultServerConfiguration = builder().build()
    }
}
