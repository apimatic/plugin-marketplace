package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The customer who approves and pays for the order. The customer is also known as the payer. */
@Serializable(with = PayerBasePaymentMethodTokens.Serializer::class)
@KeepGeneratedSerializer
class PayerBasePaymentMethodTokens
private constructor(
    /**
     * The internationalized email address.<blockquote><strong>Note:</strong> Up to 64 characters
     * are allowed before and 255 characters are allowed after the <code>@</code> sign. However, the
     * generally accepted maximum length for an email address is 254 characters. The pattern
     * verifies that an unquoted <code>@</code> sign exists.</blockquote>
     */
    @SerialName("email_address") @get:JvmName("emailAddress") val emailAddress: String? = null,
    /** The account identifier for a PayPal account. */
    @SerialName("payer_id") @get:JvmName("payerId") val payerId: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun emailAddress(emailAddress: String?): FinalStage

        fun payerId(payerId: String?): FinalStage

        fun build(): PayerBasePaymentMethodTokens
    }

    private class Builder : FinalStage {
        private var emailAddress: String? = null
        private var payerId: String? = null

        constructor()

        constructor(from: PayerBasePaymentMethodTokens) {
            emailAddress = from.emailAddress
            payerId = from.payerId
        }

        override fun emailAddress(emailAddress: String?): Builder = apply {
            this.emailAddress = emailAddress
        }

        override fun payerId(payerId: String?): Builder = apply { this.payerId = payerId }

        override fun build(): PayerBasePaymentMethodTokens =
            PayerBasePaymentMethodTokens(emailAddress = emailAddress, payerId = payerId)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is PayerBasePaymentMethodTokens &&
                emailAddress == other.emailAddress &&
                payerId == other.payerId)

    override fun hashCode(): Int = Objects.hash(emailAddress, payerId)

    override fun toString(): String =
        "PayerBasePaymentMethodTokens{emailAddress=$emailAddress, payerId=$payerId}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<PayerBasePaymentMethodTokens>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
