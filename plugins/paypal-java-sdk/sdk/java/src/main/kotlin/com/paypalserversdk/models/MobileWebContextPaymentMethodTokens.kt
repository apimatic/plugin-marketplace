package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.ReturnFlowPaymentMethodTokens
import java.util.Objects
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Buyer's mobile web browser context to app switch to the PayPal consumer app. */
@Serializable(with = MobileWebContextPaymentMethodTokens.Serializer::class)
@KeepGeneratedSerializer
class MobileWebContextPaymentMethodTokens
private constructor(
    /**
     * Merchant preference on how the buyer can navigate back to merchant website post approving the
     * transaction on the PayPal App.
     */
    @SerialName("return_flow")
    @EncodeDefault
    @get:JvmName("returnFlow")
    val returnFlow: ReturnFlowPaymentMethodTokens = ReturnFlowPaymentMethodTokens.AUTO,
    /**
     * User agent from the request originating from the buyer's device. This will be used to
     * identify the buyer's operating system and browser versions. NOTE: Merchants must not alter or
     * modify the buyer's device user agent.
     */
    @SerialName("buyer_user_agent")
    @get:JvmName("buyerUserAgent")
    val buyerUserAgent: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun returnFlow(returnFlow: ReturnFlowPaymentMethodTokens): FinalStage

        fun buyerUserAgent(buyerUserAgent: String?): FinalStage

        fun build(): MobileWebContextPaymentMethodTokens
    }

    private class Builder : FinalStage {
        private var returnFlow: ReturnFlowPaymentMethodTokens = ReturnFlowPaymentMethodTokens.AUTO
        private var buyerUserAgent: String? = null

        constructor()

        constructor(from: MobileWebContextPaymentMethodTokens) {
            returnFlow = from.returnFlow
            buyerUserAgent = from.buyerUserAgent
        }

        override fun returnFlow(returnFlow: ReturnFlowPaymentMethodTokens): Builder = apply {
            this.returnFlow = returnFlow
        }

        override fun buyerUserAgent(buyerUserAgent: String?): Builder = apply {
            this.buyerUserAgent = buyerUserAgent
        }

        override fun build(): MobileWebContextPaymentMethodTokens =
            MobileWebContextPaymentMethodTokens(
                returnFlow = returnFlow,
                buyerUserAgent = buyerUserAgent,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is MobileWebContextPaymentMethodTokens &&
                returnFlow == other.returnFlow &&
                buyerUserAgent == other.buyerUserAgent)

    override fun hashCode(): Int = Objects.hash(returnFlow, buyerUserAgent)

    override fun toString(): String =
        "MobileWebContextPaymentMethodTokens{returnFlow=$returnFlow, buyerUserAgent=$buyerUserAgent}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<MobileWebContextPaymentMethodTokens>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
