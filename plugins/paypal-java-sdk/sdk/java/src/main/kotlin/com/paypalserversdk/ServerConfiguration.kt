package com.paypalserversdk

import com.paypalserversdk.servers.DefaultServerConfiguration

class ServerConfiguration private constructor(val default_: DefaultServerConfiguration) {

    class Builder {
        private var default_: DefaultServerConfiguration = DefaultServerConfiguration.default()

        fun default_(default_: DefaultServerConfiguration): Builder = apply {
            this.default_ = default_
        }

        fun build(): ServerConfiguration = ServerConfiguration(default_)
    }

    companion object {
        @JvmStatic fun builder(): Builder = Builder()

        @JvmStatic fun default(): ServerConfiguration = builder().build()
    }
}
