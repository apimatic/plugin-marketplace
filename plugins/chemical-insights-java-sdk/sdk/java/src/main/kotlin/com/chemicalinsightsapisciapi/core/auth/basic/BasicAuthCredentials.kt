package com.chemicalinsightsapisciapi.core.auth.basic

import com.chemicalinsightsapisciapi.core.environmentVariable

class BasicAuthCredentials private constructor(val username: String, val password: String) {

    class Builder(private val username: String, private val password: String) {
        fun build(): BasicAuthCredentials = BasicAuthCredentials(username, password)
    }

    companion object {
        @JvmStatic
        fun builder(username: String, password: String): Builder = Builder(username, password)
    }
}

@JvmSynthetic
internal fun BasicAuthCredentials?.withEnvironmentDefaults(
    usernameVariable: String,
    passwordVariable: String,
): BasicAuthCredentials? {
    if (this != null) return this
    val username = environmentVariable(usernameVariable)
    val password = environmentVariable(passwordVariable)
    return if (username != null && password != null)
        BasicAuthCredentials.builder(username, password).build()
    else null
}
