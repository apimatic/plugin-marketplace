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
 * Verification status of Card. Open: a value this SDK was not generated with reads as an instance
 * whose `known()` is `Known._UNKNOWN` and whose `value` keeps the wire text, and writes back
 * unchanged.
 */
@Serializable(with = CardVerificationStatus.Serializer::class)
class CardVerificationStatus private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /** Card has been verified */
        VERIFIED,
        /** Card verification has failed */
        FAILED,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<CardVerificationStatus>(
            KNOWN,
            { raw -> CardVerificationStatus(raw, Known._UNKNOWN) },
        )

    companion object {
        /** Card has been verified */
        @JvmField
        val VERIFIED: CardVerificationStatus = CardVerificationStatus("VERIFIED", Known.VERIFIED)

        /** Card verification has failed */
        @JvmField
        val FAILED: CardVerificationStatus = CardVerificationStatus("FAILED", Known.FAILED)

        private val KNOWN: Map<String, CardVerificationStatus> =
            listOf(VERIFIED, FAILED).associateByTo(LinkedHashMap()) { constant -> constant.value }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<CardVerificationStatus> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<CardVerificationStatus> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
