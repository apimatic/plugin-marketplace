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
 * The plan status. Open: a value this SDK was not generated with reads as an instance whose
 * `known()` is `Known._UNKNOWN` and whose `value` keeps the wire text, and writes back unchanged.
 */
@Serializable(with = SubscriptionPlanStatus.Serializer::class)
class SubscriptionPlanStatus private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /** The plan was created. You cannot create subscriptions for a plan in this state. */
        CREATED,
        /** The plan is inactive. */
        INACTIVE,
        /** The plan is active. You can only create subscriptions for a plan in this state. */
        ACTIVE,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<SubscriptionPlanStatus>(
            KNOWN,
            { raw -> SubscriptionPlanStatus(raw, Known._UNKNOWN) },
        )

    companion object {
        /** The plan was created. You cannot create subscriptions for a plan in this state. */
        @JvmField
        val CREATED: SubscriptionPlanStatus = SubscriptionPlanStatus("CREATED", Known.CREATED)

        /** The plan is inactive. */
        @JvmField
        val INACTIVE: SubscriptionPlanStatus = SubscriptionPlanStatus("INACTIVE", Known.INACTIVE)

        /** The plan is active. You can only create subscriptions for a plan in this state. */
        @JvmField
        val ACTIVE: SubscriptionPlanStatus = SubscriptionPlanStatus("ACTIVE", Known.ACTIVE)

        private val KNOWN: Map<String, SubscriptionPlanStatus> =
            listOf(CREATED, INACTIVE, ACTIVE).associateByTo(LinkedHashMap()) { constant ->
                constant.value
            }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<SubscriptionPlanStatus> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<SubscriptionPlanStatus> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
