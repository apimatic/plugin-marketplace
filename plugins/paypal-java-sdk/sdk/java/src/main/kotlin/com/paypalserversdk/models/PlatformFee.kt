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
@Serializable(with = PlatformFee.Serializer::class)
@KeepGeneratedSerializer
class PlatformFee
private constructor(
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("amount") @get:JvmName("amount") val amount: Money,
    /**
     * The details for the merchant who receives the funds and fulfills the order. The merchant is
     * also known as the payee.
     */
    @SerialName("payee") @get:JvmName("payee") val payee: PayeeBase? = null,
) : JsonSerializable {

    interface AmountStage {
        fun amount(amount: Money): FinalStage
    }

    interface FinalStage {
        fun amount(amount: Money): FinalStage

        fun payee(payee: PayeeBase?): FinalStage

        fun build(): PlatformFee
    }

    private class Builder : AmountStage, FinalStage {
        private var amount: Money? = null
        private var payee: PayeeBase? = null

        constructor()

        constructor(from: PlatformFee) {
            amount = from.amount
            payee = from.payee
        }

        override fun amount(amount: Money): Builder = apply { this.amount = amount }

        override fun payee(payee: PayeeBase?): Builder = apply { this.payee = payee }

        override fun build(): PlatformFee =
            PlatformFee(amount = checkNotNull(amount) { "amount is required" }, payee = payee)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is PlatformFee && amount == other.amount && payee == other.payee)

    override fun hashCode(): Int = Objects.hash(amount, payee)

    override fun toString(): String = "PlatformFee{amount=$amount, payee=$payee}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<PlatformFee>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): AmountStage = Builder()
    }
}
