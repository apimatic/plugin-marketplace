package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Information used to pay using P24(Przelewy24). */
@Serializable(with = P24PaymentObject.Serializer::class)
@KeepGeneratedSerializer
class P24PaymentObject
private constructor(
    /** The full name representation like Mr J Smith. */
    @SerialName("name") @get:JvmName("name") val name: String? = null,
    /**
     * The internationalized email address. Note: Up to 64 characters are allowed before and 255
     * characters are allowed after the @ sign. However, the generally accepted maximum length for
     * an email address is 254 characters. The pattern verifies that an unquoted @ sign exists.
     */
    @SerialName("email") @get:JvmName("email") val email: String? = null,
    /**
     * The [two-character ISO 3166-1 code](/api/rest/reference/country-codes/) that identifies the
     * country or region. Note: The country code for Great Britain is GB and not UK as used in the
     * top-level domain names for that country. Use the `C2` country code for China worldwide for
     * comparable uncontrolled price (CUP) method, bank card, and cross-border transactions.
     */
    @SerialName("country_code") @get:JvmName("countryCode") val countryCode: String? = null,
    /** P24 generated payment description. */
    @SerialName("payment_descriptor")
    @get:JvmName("paymentDescriptor")
    val paymentDescriptor: String? = null,
    /** Numeric identifier of the payment scheme or bank used for the payment. */
    @SerialName("method_id") @get:JvmName("methodId") val methodId: String? = null,
    /** Friendly name of the payment scheme or bank used for the payment. */
    @SerialName("method_description")
    @get:JvmName("methodDescription")
    val methodDescription: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun name(name: String?): FinalStage

        fun email(email: String?): FinalStage

        fun countryCode(countryCode: String?): FinalStage

        fun paymentDescriptor(paymentDescriptor: String?): FinalStage

        fun methodId(methodId: String?): FinalStage

        fun methodDescription(methodDescription: String?): FinalStage

        fun build(): P24PaymentObject
    }

    private class Builder : FinalStage {
        private var name: String? = null
        private var email: String? = null
        private var countryCode: String? = null
        private var paymentDescriptor: String? = null
        private var methodId: String? = null
        private var methodDescription: String? = null

        constructor()

        constructor(from: P24PaymentObject) {
            name = from.name
            email = from.email
            countryCode = from.countryCode
            paymentDescriptor = from.paymentDescriptor
            methodId = from.methodId
            methodDescription = from.methodDescription
        }

        override fun name(name: String?): Builder = apply { this.name = name }

        override fun email(email: String?): Builder = apply { this.email = email }

        override fun countryCode(countryCode: String?): Builder = apply {
            this.countryCode = countryCode
        }

        override fun paymentDescriptor(paymentDescriptor: String?): Builder = apply {
            this.paymentDescriptor = paymentDescriptor
        }

        override fun methodId(methodId: String?): Builder = apply { this.methodId = methodId }

        override fun methodDescription(methodDescription: String?): Builder = apply {
            this.methodDescription = methodDescription
        }

        override fun build(): P24PaymentObject =
            P24PaymentObject(
                name = name,
                email = email,
                countryCode = countryCode,
                paymentDescriptor = paymentDescriptor,
                methodId = methodId,
                methodDescription = methodDescription,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is P24PaymentObject &&
                name == other.name &&
                email == other.email &&
                countryCode == other.countryCode &&
                paymentDescriptor == other.paymentDescriptor &&
                methodId == other.methodId &&
                methodDescription == other.methodDescription)

    override fun hashCode(): Int =
        Objects.hash(name, email, countryCode, paymentDescriptor, methodId, methodDescription)

    override fun toString(): String =
        "P24PaymentObject{name=$name, email=$email, countryCode=$countryCode, paymentDescriptor=$paymentDescriptor, methodId=$methodId, methodDescription=$methodDescription}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<P24PaymentObject>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
