package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.PaymentInitiator
import com.paypalserversdk.models.enums.StoredPaymentSourceUsageType
import com.paypalserversdk.models.enums.UsagePattern
import java.util.Objects
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * Provides additional details to process a payment using the PayPal wallet billing agreement or a
 * vaulted payment method that has been stored or is intended to be stored.
 */
@Serializable(with = PayPalWalletStoredCredential.Serializer::class)
@KeepGeneratedSerializer
class PayPalWalletStoredCredential
private constructor(
    /** The person or party who initiated or triggered the payment. */
    @SerialName("payment_initiator")
    @get:JvmName("paymentInitiator")
    val paymentInitiator: PaymentInitiator,
    /**
     * DEPRECATED. Expected business/pricing model for the billing agreement, Please use
     * usage_pattern instead.
     */
    @SerialName("charge_pattern")
    @get:JvmName("chargePattern")
    val chargePattern: UsagePattern? = null,
    /** Expected business/pricing model for the billing agreement. */
    @SerialName("usage_pattern")
    @get:JvmName("usagePattern")
    val usagePattern: UsagePattern? = null,
    /**
     * Indicates if this is a `first` or `subsequent` payment using a stored payment source (also
     * referred to as stored credential or card on file).
     */
    @SerialName("usage")
    @EncodeDefault
    @get:JvmName("usage")
    val usage: StoredPaymentSourceUsageType = StoredPaymentSourceUsageType.DERIVED,
) : JsonSerializable {

    interface PaymentInitiatorStage {
        fun paymentInitiator(paymentInitiator: PaymentInitiator): FinalStage
    }

    interface FinalStage {
        fun paymentInitiator(paymentInitiator: PaymentInitiator): FinalStage

        fun chargePattern(chargePattern: UsagePattern?): FinalStage

        fun usagePattern(usagePattern: UsagePattern?): FinalStage

        fun usage(usage: StoredPaymentSourceUsageType): FinalStage

        fun build(): PayPalWalletStoredCredential
    }

    private class Builder : PaymentInitiatorStage, FinalStage {
        private var paymentInitiator: PaymentInitiator? = null
        private var chargePattern: UsagePattern? = null
        private var usagePattern: UsagePattern? = null
        private var usage: StoredPaymentSourceUsageType = StoredPaymentSourceUsageType.DERIVED

        constructor()

        constructor(from: PayPalWalletStoredCredential) {
            paymentInitiator = from.paymentInitiator
            chargePattern = from.chargePattern
            usagePattern = from.usagePattern
            usage = from.usage
        }

        override fun paymentInitiator(paymentInitiator: PaymentInitiator): Builder = apply {
            this.paymentInitiator = paymentInitiator
        }

        override fun chargePattern(chargePattern: UsagePattern?): Builder = apply {
            this.chargePattern = chargePattern
        }

        override fun usagePattern(usagePattern: UsagePattern?): Builder = apply {
            this.usagePattern = usagePattern
        }

        override fun usage(usage: StoredPaymentSourceUsageType): Builder = apply {
            this.usage = usage
        }

        override fun build(): PayPalWalletStoredCredential =
            PayPalWalletStoredCredential(
                paymentInitiator =
                    checkNotNull(paymentInitiator) { "paymentInitiator is required" },
                chargePattern = chargePattern,
                usagePattern = usagePattern,
                usage = usage,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is PayPalWalletStoredCredential &&
                paymentInitiator == other.paymentInitiator &&
                chargePattern == other.chargePattern &&
                usagePattern == other.usagePattern &&
                usage == other.usage)

    override fun hashCode(): Int =
        Objects.hash(paymentInitiator, chargePattern, usagePattern, usage)

    override fun toString(): String =
        "PayPalWalletStoredCredential{paymentInitiator=$paymentInitiator, chargePattern=$chargePattern, usagePattern=$usagePattern, usage=$usage}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<PayPalWalletStoredCredential>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): PaymentInitiatorStage = Builder()
    }
}
