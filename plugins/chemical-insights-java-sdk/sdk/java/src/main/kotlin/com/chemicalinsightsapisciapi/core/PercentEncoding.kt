package com.chemicalinsightsapisciapi.core

private const val UNRESERVED = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-._~"
private const val HEX_DIGITS = "0123456789ABCDEF"

internal fun percentEncode(value: String): String {
    val encoded = StringBuilder(value.length)
    for (byte in value.toByteArray(Charsets.UTF_8)) {
        val octet = byte.toInt() and 0xFF
        if (octet.toChar() in UNRESERVED) {
            encoded.append(octet.toChar())
        } else {
            encoded.append('%').append(HEX_DIGITS[octet shr 4]).append(HEX_DIGITS[octet and 0x0F])
        }
    }
    return encoded.toString()
}
