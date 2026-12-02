package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.PaymentInitiator
import com.paypalserversdk.models.enums.StoredPaymentSourcePaymentType
import com.paypalserversdk.models.enums.StoredPaymentSourceUsageType
import java.util.Objects
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * Provides additional details to process a payment using a `payment_source` that has been stored or
 * is intended to be stored (also referred to as stored_credential or card-on-file). Parameter
 * compatibility: `payment_type=ONE_TIME` is compatible only with `payment_initiator=CUSTOMER`.
 * `usage=FIRST` is compatible only with `payment_initiator=CUSTOMER`.
 * `previous_transaction_reference` or `previous_network_transaction_reference` is compatible only
 * with `payment_initiator=MERCHANT`. Only one of the parameters - `previous_transaction_reference`
 * and `previous_network_transaction_reference` - can be present in the request.
 */
@Serializable(with = StoredPaymentSource.Serializer::class)
@KeepGeneratedSerializer
class StoredPaymentSource
private constructor(
    /** The person or party who initiated or triggered the payment. */
    @SerialName("payment_initiator")
    @get:JvmName("paymentInitiator")
    val paymentInitiator: PaymentInitiator,
    /** Indicates the type of the stored payment_source payment. */
    @SerialName("payment_type")
    @get:JvmName("paymentType")
    val paymentType: StoredPaymentSourcePaymentType,
    /**
     * Indicates if this is a `first` or `subsequent` payment using a stored payment source (also
     * referred to as stored credential or card on file).
     */
    @SerialName("usage")
    @EncodeDefault
    @get:JvmName("usage")
    val usage: StoredPaymentSourceUsageType = StoredPaymentSourceUsageType.DERIVED,
    /** Reference values used by the card network to identify a transaction. */
    @SerialName("previous_network_transaction_reference")
    @get:JvmName("previousNetworkTransactionReference")
    val previousNetworkTransactionReference: NetworkTransaction? = null,
) : JsonSerializable {

    interface PaymentInitiatorStage {
        fun paymentInitiator(paymentInitiator: PaymentInitiator): PaymentTypeStage
    }

    interface PaymentTypeStage {
        fun paymentType(paymentType: StoredPaymentSourcePaymentType): FinalStage
    }

    interface FinalStage {
        fun paymentInitiator(paymentInitiator: PaymentInitiator): FinalStage

        fun paymentType(paymentType: StoredPaymentSourcePaymentType): FinalStage

        fun usage(usage: StoredPaymentSourceUsageType): FinalStage

        fun previousNetworkTransactionReference(
            previousNetworkTransactionReference: NetworkTransaction?
        ): FinalStage

        fun build(): StoredPaymentSource
    }

    private class Builder : PaymentInitiatorStage, PaymentTypeStage, FinalStage {
        private var paymentInitiator: PaymentInitiator? = null
        private var paymentType: StoredPaymentSourcePaymentType? = null
        private var usage: StoredPaymentSourceUsageType = StoredPaymentSourceUsageType.DERIVED
        private var previousNetworkTransactionReference: NetworkTransaction? = null

        constructor()

        constructor(from: StoredPaymentSource) {
            paymentInitiator = from.paymentInitiator
            paymentType = from.paymentType
            usage = from.usage
            previousNetworkTransactionReference = from.previousNetworkTransactionReference
        }

        override fun paymentInitiator(paymentInitiator: PaymentInitiator): Builder = apply {
            this.paymentInitiator = paymentInitiator
        }

        override fun paymentType(paymentType: StoredPaymentSourcePaymentType): Builder = apply {
            this.paymentType = paymentType
        }

        override fun usage(usage: StoredPaymentSourceUsageType): Builder = apply {
            this.usage = usage
        }

        override fun previousNetworkTransactionReference(
            previousNetworkTransactionReference: NetworkTransaction?
        ): Builder = apply {
            this.previousNetworkTransactionReference = previousNetworkTransactionReference
        }

        override fun build(): StoredPaymentSource =
            StoredPaymentSource(
                paymentInitiator =
                    checkNotNull(paymentInitiator) { "paymentInitiator is required" },
                paymentType = checkNotNull(paymentType) { "paymentType is required" },
                usage = usage,
                previousNetworkTransactionReference = previousNetworkTransactionReference,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is StoredPaymentSource &&
                paymentInitiator == other.paymentInitiator &&
                paymentType == other.paymentType &&
                usage == other.usage &&
                previousNetworkTransactionReference == other.previousNetworkTransactionReference)

    override fun hashCode(): Int =
        Objects.hash(paymentInitiator, paymentType, usage, previousNetworkTransactionReference)

    override fun toString(): String =
        "StoredPaymentSource{paymentInitiator=$paymentInitiator, paymentType=$paymentType, usage=$usage, previousNetworkTransactionReference=$previousNetworkTransactionReference}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<StoredPaymentSource>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): PaymentInitiatorStage = Builder()
    }
}
