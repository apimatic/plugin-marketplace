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
 * The details for the merchant who receives the funds and fulfills the order. The merchant is also
 * known as the payee.
 */
@Serializable(with = PayeeBase.Serializer::class)
@KeepGeneratedSerializer
class PayeeBase
private constructor(
    /**
     * The internationalized email address. Note: Up to 64 characters are allowed before and 255
     * characters are allowed after the @ sign. However, the generally accepted maximum length for
     * an email address is 254 characters. The pattern verifies that an unquoted @ sign exists.
     */
    @SerialName("email_address") @get:JvmName("emailAddress") val emailAddress: String? = null,
    /** The account identifier for a PayPal account. */
    @SerialName("merchant_id") @get:JvmName("merchantId") val merchantId: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun emailAddress(emailAddress: String?): FinalStage

        fun merchantId(merchantId: String?): FinalStage

        fun build(): PayeeBase
    }

    private class Builder : FinalStage {
        private var emailAddress: String? = null
        private var merchantId: String? = null

        constructor()

        constructor(from: PayeeBase) {
            emailAddress = from.emailAddress
            merchantId = from.merchantId
        }

        override fun emailAddress(emailAddress: String?): Builder = apply {
            this.emailAddress = emailAddress
        }

        override fun merchantId(merchantId: String?): Builder = apply {
            this.merchantId = merchantId
        }

        override fun build(): PayeeBase =
            PayeeBase(emailAddress = emailAddress, merchantId = merchantId)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is PayeeBase &&
                emailAddress == other.emailAddress &&
                merchantId == other.merchantId)

    override fun hashCode(): Int = Objects.hash(emailAddress, merchantId)

    override fun toString(): String =
        "PayeeBase{emailAddress=$emailAddress, merchantId=$merchantId}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<PayeeBase>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
