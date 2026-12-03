package com.chemicalinsightsapisciapi.core

/**
 * Reads the named environment variable; unset, empty or whitespace-only reads as null, anything
 * else is returned untrimmed.
 */
internal fun environmentVariable(name: String): String? = System.getenv(name)?.ifBlank { null }
