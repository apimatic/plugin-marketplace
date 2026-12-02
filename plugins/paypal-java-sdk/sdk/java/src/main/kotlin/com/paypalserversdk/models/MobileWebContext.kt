package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.MobileReturnFlow
import java.util.Objects
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Buyer's mobile web browser context to app switch to the PayPal consumer app. */
@Serializable(with = MobileWebContext.Serializer::class)
@KeepGeneratedSerializer
class MobileWebContext
private constructor(
    /**
     * Merchant preference on how the buyer can navigate back to merchant website post approving the
     * transaction on the PayPal App.
     */
    @SerialName("return_flow")
    @EncodeDefault
    @get:JvmName("returnFlow")
    val returnFlow: MobileReturnFlow = MobileReturnFlow.AUTO,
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
        fun returnFlow(returnFlow: MobileReturnFlow): FinalStage

        fun buyerUserAgent(buyerUserAgent: String?): FinalStage

        fun build(): MobileWebContext
    }

    private class Builder : FinalStage {
        private var returnFlow: MobileReturnFlow = MobileReturnFlow.AUTO
        private var buyerUserAgent: String? = null

        constructor()

        constructor(from: MobileWebContext) {
            returnFlow = from.returnFlow
            buyerUserAgent = from.buyerUserAgent
        }

        override fun returnFlow(returnFlow: MobileReturnFlow): Builder = apply {
            this.returnFlow = returnFlow
        }

        override fun buyerUserAgent(buyerUserAgent: String?): Builder = apply {
            this.buyerUserAgent = buyerUserAgent
        }

        override fun build(): MobileWebContext =
            MobileWebContext(returnFlow = returnFlow, buyerUserAgent = buyerUserAgent)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is MobileWebContext &&
                returnFlow == other.returnFlow &&
                buyerUserAgent == other.buyerUserAgent)

    override fun hashCode(): Int = Objects.hash(returnFlow, buyerUserAgent)

    override fun toString(): String =
        "MobileWebContext{returnFlow=$returnFlow, buyerUserAgent=$buyerUserAgent}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<MobileWebContext>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
