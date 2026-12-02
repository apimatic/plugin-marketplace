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
 * The method used for card verification. Open: a value this SDK was not generated with reads as an
 * instance whose `known()` is `Known._UNKNOWN` and whose `value` keeps the wire text, and writes
 * back unchanged.
 */
@Serializable(with = SubscriptionCardVerificationMethod.Serializer::class)
class SubscriptionCardVerificationMethod
private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /**
         * Selecting this option will attempt to force a strong customer authentication for the
         * authorization/transaction. In countries where SCA has been defined and implemented it
         * will result in a contingency and HATEOAS link being returned. The API caller should
         * redirect the payer to that link so that they can authenticate themselves against their
         * issuing bank or other entity. As noted, the HATEOAS link is only available in all regions
         * where strong authentication is supported, (e.g. in European countries where 3DS is live).
         * Merchants can use this setting as an additional layer of security if they choose to. In
         * all cases, when an authorization is requested the AVS/CVV results will be returned in the
         * response.
         */
        SCA_ALWAYS,
        /**
         * This is the default. When an authorization or transaction is attempted this option will
         * return a contingency and HATEOAS link only when local regulations require strong customer
         * authentication, (e.g. 3DS in countries and use cases where it is mandated). The API
         * caller should redirect the payer to the link so that they can authenticate themselves. In
         * all cases, when an authorization is requested the AVS/CVV results will be returned in the
         * response.
         */
        SCA_WHEN_REQUIRED,
        /**
         * The contingency surfaced as an additional security layer that helps prevent unauthorized
         * card-not-present transactions and protects the merchant from exposure to fraud.
         */
        _3_D_SECURE,
        /**
         * Places a temporary hold on the card to ensure its validity. This process protects the
         * merchant from exposure to fraud. This verification method will confirm that the address
         * information or CVV included matches what the issuing bank has on file for the associated
         * card, ensuring that only authorized card users are able to make purchases from you.
         */
        AVS_CVV,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<SubscriptionCardVerificationMethod>(
            KNOWN,
            { raw -> SubscriptionCardVerificationMethod(raw, Known._UNKNOWN) },
        )

    companion object {
        /**
         * Selecting this option will attempt to force a strong customer authentication for the
         * authorization/transaction. In countries where SCA has been defined and implemented it
         * will result in a contingency and HATEOAS link being returned. The API caller should
         * redirect the payer to that link so that they can authenticate themselves against their
         * issuing bank or other entity. As noted, the HATEOAS link is only available in all regions
         * where strong authentication is supported, (e.g. in European countries where 3DS is live).
         * Merchants can use this setting as an additional layer of security if they choose to. In
         * all cases, when an authorization is requested the AVS/CVV results will be returned in the
         * response.
         */
        @JvmField
        val SCA_ALWAYS: SubscriptionCardVerificationMethod =
            SubscriptionCardVerificationMethod("SCA_ALWAYS", Known.SCA_ALWAYS)

        /**
         * This is the default. When an authorization or transaction is attempted this option will
         * return a contingency and HATEOAS link only when local regulations require strong customer
         * authentication, (e.g. 3DS in countries and use cases where it is mandated). The API
         * caller should redirect the payer to the link so that they can authenticate themselves. In
         * all cases, when an authorization is requested the AVS/CVV results will be returned in the
         * response.
         */
        @JvmField
        val SCA_WHEN_REQUIRED: SubscriptionCardVerificationMethod =
            SubscriptionCardVerificationMethod("SCA_WHEN_REQUIRED", Known.SCA_WHEN_REQUIRED)

        /**
         * The contingency surfaced as an additional security layer that helps prevent unauthorized
         * card-not-present transactions and protects the merchant from exposure to fraud.
         */
        @JvmField
        val _3_D_SECURE: SubscriptionCardVerificationMethod =
            SubscriptionCardVerificationMethod("3D_SECURE", Known._3_D_SECURE)

        /**
         * Places a temporary hold on the card to ensure its validity. This process protects the
         * merchant from exposure to fraud. This verification method will confirm that the address
         * information or CVV included matches what the issuing bank has on file for the associated
         * card, ensuring that only authorized card users are able to make purchases from you.
         */
        @JvmField
        val AVS_CVV: SubscriptionCardVerificationMethod =
            SubscriptionCardVerificationMethod("AVS_CVV", Known.AVS_CVV)

        private val KNOWN: Map<String, SubscriptionCardVerificationMethod> =
            listOf(SCA_ALWAYS, SCA_WHEN_REQUIRED, _3_D_SECURE, AVS_CVV).associateByTo(
                LinkedHashMap()
            ) { constant ->
                constant.value
            }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<SubscriptionCardVerificationMethod> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<SubscriptionCardVerificationMethod> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
