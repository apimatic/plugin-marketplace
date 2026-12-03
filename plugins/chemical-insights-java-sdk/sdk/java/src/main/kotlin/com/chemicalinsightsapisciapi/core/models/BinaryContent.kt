package com.chemicalinsightsapisciapi.core.models

import java.io.ByteArrayInputStream
import java.io.Closeable
import java.io.File
import java.io.FileInputStream
import java.io.IOException
import java.io.InputStream

class BinaryContent
private constructor(
    @get:JvmName("stream") val stream: InputStream,
    @get:JvmName("contentType") val contentType: String?,
    @get:JvmName("fileName") val fileName: String?,
) : Closeable {

    override fun toString(): String = "BinaryContent{contentType=$contentType, fileName=$fileName}"

    override fun close() = stream.close()

    class Builder
    internal constructor(private val stream: InputStream, private var fileName: String?) {
        private var contentType: String? = null

        fun contentType(contentType: String?): Builder = apply { this.contentType = contentType }

        fun fileName(fileName: String?): Builder = apply { this.fileName = fileName }

        fun build(): BinaryContent = BinaryContent(stream, contentType, fileName)
    }

    companion object {
        @JvmStatic fun builder(stream: InputStream): Builder = Builder(stream, null)

        @JvmStatic
        fun builder(bytes: ByteArray): Builder = Builder(ByteArrayInputStream(bytes), null)

        @JvmStatic
        @Throws(IOException::class)
        fun builder(file: File): Builder = Builder(FileInputStream(file), file.name)
    }
}
