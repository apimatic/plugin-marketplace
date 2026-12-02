package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Payer confirms the intent to pay for the Order using the provided payment source. */
@Serializable(with = ConfirmOrderRequest.Serializer::class)
@KeepGeneratedSerializer
class ConfirmOrderRequest
private constructor(
    /** The payment source definition. */
    @SerialName("payment_source") @get:JvmName("paymentSource") val paymentSource: PaymentSource,
    /** Customizes the payer confirmation experience. */
    @SerialName("application_context")
    @get:JvmName("applicationContext")
    val applicationContext: OrderConfirmApplicationContext? = null,
) : JsonSerializable {

    interface PaymentSourceStage {
        fun paymentSource(paymentSource: PaymentSource): FinalStage
    }

    interface FinalStage {
        fun paymentSource(paymentSource: PaymentSource): FinalStage

        fun applicationContext(applicationContext: OrderConfirmApplicationContext?): FinalStage

        fun build(): ConfirmOrderRequest
    }

    private class Builder : PaymentSourceStage, FinalStage {
        private var paymentSource: PaymentSource? = null
        private var applicationContext: OrderConfirmApplicationContext? = null

        constructor()

        constructor(from: ConfirmOrderRequest) {
            paymentSource = from.paymentSource
            applicationContext = from.applicationContext
        }

        override fun paymentSource(paymentSource: PaymentSource): Builder = apply {
            this.paymentSource = paymentSource
        }

        override fun applicationContext(
            applicationContext: OrderConfirmApplicationContext?
        ): Builder = apply { this.applicationContext = applicationContext }

        override fun build(): ConfirmOrderRequest =
            ConfirmOrderRequest(
                paymentSource = checkNotNull(paymentSource) { "paymentSource is required" },
                applicationContext = applicationContext,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ConfirmOrderRequest &&
                paymentSource == other.paymentSource &&
                applicationContext == other.applicationContext)

    override fun hashCode(): Int = Objects.hash(paymentSource, applicationContext)

    override fun toString(): String =
        "ConfirmOrderRequest{paymentSource=$paymentSource, applicationContext=$applicationContext}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ConfirmOrderRequest>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): PaymentSourceStage = Builder()
    }
}
