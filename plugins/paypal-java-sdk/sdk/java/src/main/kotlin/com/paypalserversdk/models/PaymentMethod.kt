package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.PayeePaymentMethodPreference
import java.util.Objects
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The customer and merchant payment preferences. */
@Serializable(with = PaymentMethod.Serializer::class)
@KeepGeneratedSerializer
class PaymentMethod
private constructor(
    /** The merchant-preferred payment methods. */
    @SerialName("payee_preferred")
    @EncodeDefault
    @get:JvmName("payeePreferred")
    val payeePreferred: PayeePaymentMethodPreference = PayeePaymentMethodPreference.UNRESTRICTED
) : JsonSerializable {

    interface FinalStage {
        fun payeePreferred(payeePreferred: PayeePaymentMethodPreference): FinalStage

        fun build(): PaymentMethod
    }

    private class Builder : FinalStage {
        private var payeePreferred: PayeePaymentMethodPreference =
            PayeePaymentMethodPreference.UNRESTRICTED

        constructor()

        constructor(from: PaymentMethod) {
            payeePreferred = from.payeePreferred
        }

        override fun payeePreferred(payeePreferred: PayeePaymentMethodPreference): Builder = apply {
            this.payeePreferred = payeePreferred
        }

        override fun build(): PaymentMethod = PaymentMethod(payeePreferred = payeePreferred)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is PaymentMethod && payeePreferred == other.payeePreferred)

    override fun hashCode(): Int = Objects.hash(payeePreferred)

    override fun toString(): String = "PaymentMethod{payeePreferred=$payeePreferred}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<PaymentMethod>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
