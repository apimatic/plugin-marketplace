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
@Serializable(with = LinkHttpMethodOrders.Serializer::class)
class LinkHttpMethodOrders private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /** The HTTP GET method. */
        GET,
        /** The HTTP POST method. */
        POST,
        /** The HTTP PUT method. */
        PUT,
        /** The HTTP DELETE method. */
        DELETE,
        /** The HTTP HEAD method. */
        HEAD,
        /** The HTTP CONNECT method. */
        CONNECT,
        /** The HTTP OPTIONS method. */
        OPTIONS,
        /** The HTTP PATCH method. */
        PATCH,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<LinkHttpMethodOrders>(
            KNOWN,
            { raw -> LinkHttpMethodOrders(raw, Known._UNKNOWN) },
        )

    companion object {
        /** The HTTP GET method. */
        @JvmField val GET: LinkHttpMethodOrders = LinkHttpMethodOrders("GET", Known.GET)

        /** The HTTP POST method. */
        @JvmField val POST: LinkHttpMethodOrders = LinkHttpMethodOrders("POST", Known.POST)

        /** The HTTP PUT method. */
        @JvmField val PUT: LinkHttpMethodOrders = LinkHttpMethodOrders("PUT", Known.PUT)

        /** The HTTP DELETE method. */
        @JvmField val DELETE: LinkHttpMethodOrders = LinkHttpMethodOrders("DELETE", Known.DELETE)

        /** The HTTP HEAD method. */
        @JvmField val HEAD: LinkHttpMethodOrders = LinkHttpMethodOrders("HEAD", Known.HEAD)

        /** The HTTP CONNECT method. */
        @JvmField val CONNECT: LinkHttpMethodOrders = LinkHttpMethodOrders("CONNECT", Known.CONNECT)

        /** The HTTP OPTIONS method. */
        @JvmField val OPTIONS: LinkHttpMethodOrders = LinkHttpMethodOrders("OPTIONS", Known.OPTIONS)

        /** The HTTP PATCH method. */
        @JvmField val PATCH: LinkHttpMethodOrders = LinkHttpMethodOrders("PATCH", Known.PATCH)

        private val KNOWN: Map<String, LinkHttpMethodOrders> =
            listOf(GET, POST, PUT, DELETE, HEAD, CONNECT, OPTIONS, PATCH).associateByTo(
                LinkedHashMap()
            ) { constant ->
                constant.value
            }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<LinkHttpMethodOrders> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<LinkHttpMethodOrders> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
