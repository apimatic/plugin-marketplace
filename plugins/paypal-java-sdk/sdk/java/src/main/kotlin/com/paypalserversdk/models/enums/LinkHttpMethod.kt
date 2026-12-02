package com.paypalserversdk.models.enums

import com.paypalserversdk.core.enums.StringEnum
import com.paypalserversdk.core.enums.StringEnumSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Collections
import java.util.Optional
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * The HTTP method required to make the related call. Open: a value this SDK was not generated with
 * reads as an instance whose `known()` is `Known._UNKNOWN` and whose `value` keeps the wire text,
 * and writes back unchanged.
 */
@Serializable(with = LinkHttpMethod.Serializer::class)
class LinkHttpMethod private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        GET,
        POST,
        PUT,
        DELETE,
        HEAD,
        CONNECT,
        OPTIONS,
        PATCH,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<LinkHttpMethod>(KNOWN, { raw -> LinkHttpMethod(raw, Known._UNKNOWN) })

    companion object {
        @JvmField val GET: LinkHttpMethod = LinkHttpMethod("GET", Known.GET)

        @JvmField val POST: LinkHttpMethod = LinkHttpMethod("POST", Known.POST)

        @JvmField val PUT: LinkHttpMethod = LinkHttpMethod("PUT", Known.PUT)

        @JvmField val DELETE: LinkHttpMethod = LinkHttpMethod("DELETE", Known.DELETE)

        @JvmField val HEAD: LinkHttpMethod = LinkHttpMethod("HEAD", Known.HEAD)

        @JvmField val CONNECT: LinkHttpMethod = LinkHttpMethod("CONNECT", Known.CONNECT)

        @JvmField val OPTIONS: LinkHttpMethod = LinkHttpMethod("OPTIONS", Known.OPTIONS)

        @JvmField val PATCH: LinkHttpMethod = LinkHttpMethod("PATCH", Known.PATCH)

        private val KNOWN: Map<String, LinkHttpMethod> =
            listOf(GET, POST, PUT, DELETE, HEAD, CONNECT, OPTIONS, PATCH).associateByTo(
                LinkedHashMap()
            ) { constant ->
                constant.value
            }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<LinkHttpMethod> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<LinkHttpMethod> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
