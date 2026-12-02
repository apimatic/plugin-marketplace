package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * Reauthorizes an authorized PayPal account payment, by ID. To ensure that funds are still
 * available, reauthorize a payment after its initial three-day honor period expires. You can
 * reauthorize a payment only once from days four to 29. If 30 days have transpired since the date
 * of the original authorization, you must create an authorized payment instead of reauthorizing the
 * original authorized payment. A reauthorized payment itself has a new honor period of three days.
 * You can reauthorize an authorized payment once. The allowed amount depends on context and
 * geography, for example in US it is up to 115% of the original authorized amount, not to exceed an
 * increase of $75 USD. Supports only the `amount` request parameter.
 */
@Serializable(with = ReauthorizeRequest.Serializer::class)
@KeepGeneratedSerializer
class ReauthorizeRequest
private constructor(
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("amount") @get:JvmName("amount") val amount: Money? = null
) : JsonSerializable {

    interface FinalStage {
        fun amount(amount: Money?): FinalStage

        fun build(): ReauthorizeRequest
    }

    private class Builder : FinalStage {
        private var amount: Money? = null

        constructor()

        constructor(from: ReauthorizeRequest) {
            amount = from.amount
        }

        override fun amount(amount: Money?): Builder = apply { this.amount = amount }

        override fun build(): ReauthorizeRequest = ReauthorizeRequest(amount = amount)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is ReauthorizeRequest && amount == other.amount)

    override fun hashCode(): Int = Objects.hash(amount)

    override fun toString(): String = "ReauthorizeRequest{amount=$amount}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ReauthorizeRequest>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
