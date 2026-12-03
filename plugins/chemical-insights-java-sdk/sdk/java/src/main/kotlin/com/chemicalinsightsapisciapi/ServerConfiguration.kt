package com.chemicalinsightsapisciapi

import com.chemicalinsightsapisciapi.servers.DefaultServerConfiguration
import com.chemicalinsightsapisciapi.servers.SecondaryServerConfiguration

class ServerConfiguration
private constructor(
    val default_: DefaultServerConfiguration,
    val secondary: SecondaryServerConfiguration,
) {

    class Builder {
        private var default_: DefaultServerConfiguration = DefaultServerConfiguration.default()
        private var secondary: SecondaryServerConfiguration = SecondaryServerConfiguration.default()

        fun default_(default_: DefaultServerConfiguration): Builder = apply {
            this.default_ = default_
        }

        fun secondary(secondary: SecondaryServerConfiguration): Builder = apply {
            this.secondary = secondary
        }

        fun build(): ServerConfiguration = ServerConfiguration(default_, secondary)
    }

    companion object {
        @JvmStatic fun builder(): Builder = Builder()

        @JvmStatic fun default(): ServerConfiguration = builder().build()
    }
}
