package com.chemicalinsightsapisciapi.core.request

import com.chemicalinsightsapisciapi.core.ParameterFlattener
import com.chemicalinsightsapisciapi.core.http.HttpRequestBody
import com.chemicalinsightsapisciapi.core.models.Param
import java.io.OutputStream
import java.net.URLEncoder

internal class FormUrlEncodedRequest private constructor(private val fields: List<Param>) :
    RequestType {

    override val canRetry = true

    override fun toHttpRequestBody(): HttpRequestBody {
        val bytes = fields.toFormUrlEncoded().toByteArray(Charsets.UTF_8)
        return object : HttpRequestBody {
            override val contentType = "application/x-www-form-urlencoded"
            override val contentLength = bytes.size.toLong()
            override val repeatable = true

            override fun writeTo(outputStream: OutputStream) = outputStream.write(bytes)
        }
    }

    private fun List<Param>.toFormUrlEncoded(): String =
        flatMap(ParameterFlattener::flatten).joinToString("&") { field ->
            "${formEncode(field.key)}=${formEncode(field.text)}"
        }

    /**
     * application/x-www-form-urlencoded: the JDK algorithm as is (a space is `+`), the bytes OkHttp
     * 5's FormBody writes.
     */
    private fun formEncode(value: String): String = URLEncoder.encode(value, "UTF-8")

    companion object {
        fun of(fields: List<Param>): RequestType = FormUrlEncodedRequest(fields)
    }
}
