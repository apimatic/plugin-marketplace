package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Information needed to pay using Trustly. */
@Serializable(with = TrustlyPaymentObject.Serializer::class)
@KeepGeneratedSerializer
class TrustlyPaymentObject
private constructor(
    /** The full name representation like Mr J Smith. */
    @SerialName("name") @get:JvmName("name") val name: String? = null,
    /**
     * The [two-character ISO 3166-1 code](/api/rest/reference/country-codes/) that identifies the
     * country or region. Note: The country code for Great Britain is GB and not UK as used in the
     * top-level domain names for that country. Use the `C2` country code for China worldwide for
     * comparable uncontrolled price (CUP) method, bank card, and cross-border transactions.
     */
    @SerialName("country_code") @get:JvmName("countryCode") val countryCode: String? = null,
    /**
     * The internationalized email address. Note: Up to 64 characters are allowed before and 255
     * characters are allowed after the @ sign. However, the generally accepted maximum length for
     * an email address is 254 characters. The pattern verifies that an unquoted @ sign exists.
     */
    @SerialName("email") @get:JvmName("email") val email: String? = null,
    /**
     * The business identification code (BIC). In payments systems, a BIC is used to identify a
     * specific business, most commonly a bank.
     */
    @SerialName("bic") @get:JvmName("bic") val bic: String? = null,
    /** The last characters of the IBAN used to pay. */
    @SerialName("iban_last_chars") @get:JvmName("ibanLastChars") val ibanLastChars: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun name(name: String?): FinalStage

        fun countryCode(countryCode: String?): FinalStage

        fun email(email: String?): FinalStage

        fun bic(bic: String?): FinalStage

        fun ibanLastChars(ibanLastChars: String?): FinalStage

        fun build(): TrustlyPaymentObject
    }

    private class Builder : FinalStage {
        private var name: String? = null
        private var countryCode: String? = null
        private var email: String? = null
        private var bic: String? = null
        private var ibanLastChars: String? = null

        constructor()

        constructor(from: TrustlyPaymentObject) {
            name = from.name
            countryCode = from.countryCode
            email = from.email
            bic = from.bic
            ibanLastChars = from.ibanLastChars
        }

        override fun name(name: String?): Builder = apply { this.name = name }

        override fun countryCode(countryCode: String?): Builder = apply {
            this.countryCode = countryCode
        }

        override fun email(email: String?): Builder = apply { this.email = email }

        override fun bic(bic: String?): Builder = apply { this.bic = bic }

        override fun ibanLastChars(ibanLastChars: String?): Builder = apply {
            this.ibanLastChars = ibanLastChars
        }

        override fun build(): TrustlyPaymentObject =
            TrustlyPaymentObject(
                name = name,
                countryCode = countryCode,
                email = email,
                bic = bic,
                ibanLastChars = ibanLastChars,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is TrustlyPaymentObject &&
                name == other.name &&
                countryCode == other.countryCode &&
                email == other.email &&
                bic == other.bic &&
                ibanLastChars == other.ibanLastChars)

    override fun hashCode(): Int = Objects.hash(name, countryCode, email, bic, ibanLastChars)

    override fun toString(): String =
        "TrustlyPaymentObject{name=$name, countryCode=$countryCode, email=$email, bic=$bic, ibanLastChars=$ibanLastChars}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<TrustlyPaymentObject>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
