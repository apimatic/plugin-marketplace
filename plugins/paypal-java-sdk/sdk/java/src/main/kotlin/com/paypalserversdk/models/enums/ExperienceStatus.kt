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
 * This field indicates the status of PayPal's Checkout experience throughout the order lifecycle.
 * The values reflect the current stage of the checkout process. Open: a value this SDK was not
 * generated with reads as an instance whose `known()` is `Known._UNKNOWN` and whose `value` keeps
 * the wire text, and writes back unchanged.
 */
@Serializable(with = ExperienceStatus.Serializer::class)
class ExperienceStatus private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /** PayPal checkout process has not yet begun. */
        NOT_STARTED,
        /**
         * PayPal checkout initiated. User is on the checkout page for order review before approval.
         */
        IN_PROGRESS,
        /**
         * PayPal checkout is canceled (by closing the checkout window or clicking cancel) before
         * the order approval.
         */
        CANCELED,
        /** Order is approved. User has completed the checkout process. */
        APPROVED,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<ExperienceStatus>(
            KNOWN,
            { raw -> ExperienceStatus(raw, Known._UNKNOWN) },
        )

    companion object {
        /** PayPal checkout process has not yet begun. */
        @JvmField
        val NOT_STARTED: ExperienceStatus = ExperienceStatus("NOT_STARTED", Known.NOT_STARTED)

        /**
         * PayPal checkout initiated. User is on the checkout page for order review before approval.
         */
        @JvmField
        val IN_PROGRESS: ExperienceStatus = ExperienceStatus("IN_PROGRESS", Known.IN_PROGRESS)

        /**
         * PayPal checkout is canceled (by closing the checkout window or clicking cancel) before
         * the order approval.
         */
        @JvmField val CANCELED: ExperienceStatus = ExperienceStatus("CANCELED", Known.CANCELED)

        /** Order is approved. User has completed the checkout process. */
        @JvmField val APPROVED: ExperienceStatus = ExperienceStatus("APPROVED", Known.APPROVED)

        private val KNOWN: Map<String, ExperienceStatus> =
            listOf(NOT_STARTED, IN_PROGRESS, CANCELED, APPROVED).associateByTo(LinkedHashMap()) {
                constant ->
                constant.value
            }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<ExperienceStatus> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<ExperienceStatus> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
