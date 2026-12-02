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
 * The customer's tax ID type. Open: a value this SDK was not generated with reads as an instance
 * whose `known()` is `Known._UNKNOWN` and whose `value` keeps the wire text, and writes back
 * unchanged.
 */
@Serializable(with = TaxIdType.Serializer::class)
class TaxIdType private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /** The individual tax ID type, typically is 11 characters long. */
        BR_CPF,
        /** The business tax ID type, typically is 14 characters long. */
        BR_CNPJ,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<TaxIdType>(KNOWN, { raw -> TaxIdType(raw, Known._UNKNOWN) })

    companion object {
        /** The individual tax ID type, typically is 11 characters long. */
        @JvmField val BR_CPF: TaxIdType = TaxIdType("BR_CPF", Known.BR_CPF)

        /** The business tax ID type, typically is 14 characters long. */
        @JvmField val BR_CNPJ: TaxIdType = TaxIdType("BR_CNPJ", Known.BR_CNPJ)

        private val KNOWN: Map<String, TaxIdType> =
            listOf(BR_CPF, BR_CNPJ).associateByTo(LinkedHashMap()) { constant -> constant.value }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<TaxIdType> = Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<TaxIdType> = Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
