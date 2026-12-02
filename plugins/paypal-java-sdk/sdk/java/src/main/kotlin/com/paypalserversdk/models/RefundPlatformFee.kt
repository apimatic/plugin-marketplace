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
 * The platform or partner fee, commission, or brokerage fee that is associated with the
 * transaction. Not a separate or isolated transaction leg from the external perspective. The
 * platform fee is limited in scope and is always associated with the original payment for the
 * purchase unit.
 */
@Serializable(with = RefundPlatformFee.Serializer::class)
@KeepGeneratedSerializer
class RefundPlatformFee
private constructor(
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("amount") @get:JvmName("amount") val amount: Money
) : JsonSerializable {

    interface AmountStage {
        fun amount(amount: Money): FinalStage
    }

    interface FinalStage {
        fun amount(amount: Money): FinalStage

        fun build(): RefundPlatformFee
    }

    private class Builder : AmountStage, FinalStage {
        private var amount: Money? = null

        constructor()

        constructor(from: RefundPlatformFee) {
            amount = from.amount
        }

        override fun amount(amount: Money): Builder = apply { this.amount = amount }

        override fun build(): RefundPlatformFee =
            RefundPlatformFee(amount = checkNotNull(amount) { "amount is required" })
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is RefundPlatformFee && amount == other.amount)

    override fun hashCode(): Int = Objects.hash(amount)

    override fun toString(): String = "RefundPlatformFee{amount=$amount}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<RefundPlatformFee>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): AmountStage = Builder()
    }
}
