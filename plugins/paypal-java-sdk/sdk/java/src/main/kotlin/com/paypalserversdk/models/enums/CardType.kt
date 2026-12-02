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
 * Type of card. i.e Credit, Debit and so on. Open: a value this SDK was not generated with reads as
 * an instance whose `known()` is `Known._UNKNOWN` and whose `value` keeps the wire text, and writes
 * back unchanged.
 */
@Serializable(with = CardType.Serializer::class)
class CardType private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /** A credit card. */
        CREDIT,
        /** A debit card. */
        DEBIT,
        /** A Prepaid card. */
        PREPAID,
        /** A store card. */
        STORE,
        /** Card type cannot be determined. */
        UNKNOWN,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<CardType>(KNOWN, { raw -> CardType(raw, Known._UNKNOWN) })

    companion object {
        /** A credit card. */
        @JvmField val CREDIT: CardType = CardType("CREDIT", Known.CREDIT)

        /** A debit card. */
        @JvmField val DEBIT: CardType = CardType("DEBIT", Known.DEBIT)

        /** A Prepaid card. */
        @JvmField val PREPAID: CardType = CardType("PREPAID", Known.PREPAID)

        /** A store card. */
        @JvmField val STORE: CardType = CardType("STORE", Known.STORE)

        /** Card type cannot be determined. */
        @JvmField val UNKNOWN: CardType = CardType("UNKNOWN", Known.UNKNOWN)

        private val KNOWN: Map<String, CardType> =
            listOf(CREDIT, DEBIT, PREPAID, STORE, UNKNOWN).associateByTo(LinkedHashMap()) { constant
                ->
                constant.value
            }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<CardType> = Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<CardType> = Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
