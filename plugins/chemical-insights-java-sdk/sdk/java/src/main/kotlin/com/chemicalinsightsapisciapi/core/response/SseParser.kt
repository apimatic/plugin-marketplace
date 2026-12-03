package com.chemicalinsightsapisciapi.core.response

import java.io.ByteArrayOutputStream
import java.io.IOException
import java.io.InputStream

internal class SseParser(private val stream: InputStream) {

    private var atStartOfBody = true
    private var skipLineFeed = false

    @Throws(IOException::class)
    fun next(): ByteArray? {
        val data = ByteArrayOutputStream()
        var hasData = false
        while (true) {
            val line = readLine() ?: return null
            if (line.isEmpty()) {
                if (hasData) return data.toByteArray()
                continue
            }
            val colon = line.indexOf(COLON)
            if (colon == 0) continue
            val nameLength = if (colon < 0) line.size else colon
            if (nameLength != DATA.size || !line.startsWith(DATA)) continue

            if (hasData) data.write(LINE_FEED)
            if (colon >= 0) {
                val valueStart =
                    if (colon + 1 < line.size && line[colon + 1] == SPACE) colon + 2 else colon + 1
                data.write(line, valueStart, line.size - valueStart)
            }
            hasData = true
        }
    }

    private fun readLine(): ByteArray? {
        val line = ByteArrayOutputStream()
        var next = stream.read()
        if (skipLineFeed) {
            skipLineFeed = false
            if (next == LINE_FEED) next = stream.read()
        }
        while (next >= 0 && next != LINE_FEED && next != CARRIAGE_RETURN) {
            line.write(next)
            next = stream.read()
        }
        if (next < 0) return null
        skipLineFeed = next == CARRIAGE_RETURN

        val bytes = line.toByteArray()
        if (!atStartOfBody) return bytes
        atStartOfBody = false
        return if (bytes.startsWith(BYTE_ORDER_MARK))
            bytes.copyOfRange(BYTE_ORDER_MARK.size, bytes.size)
        else bytes
    }

    private fun ByteArray.startsWith(prefix: ByteArray): Boolean =
        size >= prefix.size && prefix.indices.all { index -> this[index] == prefix[index] }

    private companion object {
        const val LINE_FEED = 0x0A
        const val CARRIAGE_RETURN = 0x0D
        const val COLON: Byte = 0x3A
        const val SPACE: Byte = 0x20
        val DATA: ByteArray = "data".toByteArray(Charsets.US_ASCII)
        val BYTE_ORDER_MARK: ByteArray = byteArrayOf(0xEF.toByte(), 0xBB.toByte(), 0xBF.toByte())
    }
}
