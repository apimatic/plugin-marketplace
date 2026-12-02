package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Information used to pay Bancontact. */
@Serializable(with = BancontactPaymentObject.Serializer::class)
@KeepGeneratedSerializer
class BancontactPaymentObject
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
     * The business identification code (BIC). In payments systems, a BIC is used to identify a
     * specific business, most commonly a bank.
     */
    @SerialName("bic") @get:JvmName("bic") val bic: String? = null,
    /** The last characters of the IBAN used to pay. */
    @SerialName("iban_last_chars") @get:JvmName("ibanLastChars") val ibanLastChars: String? = null,
    /** The last digits of the card used to fund the Bancontact payment. */
    @SerialName("card_last_digits")
    @get:JvmName("cardLastDigits")
    val cardLastDigits: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun name(name: String?): FinalStage

        fun countryCode(countryCode: String?): FinalStage

        fun bic(bic: String?): FinalStage

        fun ibanLastChars(ibanLastChars: String?): FinalStage

        fun cardLastDigits(cardLastDigits: String?): FinalStage

        fun build(): BancontactPaymentObject
    }

    private class Builder : FinalStage {
        private var name: String? = null
        private var countryCode: String? = null
        private var bic: String? = null
        private var ibanLastChars: String? = null
        private var cardLastDigits: String? = null

        constructor()

        constructor(from: BancontactPaymentObject) {
            name = from.name
            countryCode = from.countryCode
            bic = from.bic
            ibanLastChars = from.ibanLastChars
            cardLastDigits = from.cardLastDigits
        }

        override fun name(name: String?): Builder = apply { this.name = name }

        override fun countryCode(countryCode: String?): Builder = apply {
            this.countryCode = countryCode
        }

        override fun bic(bic: String?): Builder = apply { this.bic = bic }

        override fun ibanLastChars(ibanLastChars: String?): Builder = apply {
            this.ibanLastChars = ibanLastChars
        }

        override fun cardLastDigits(cardLastDigits: String?): Builder = apply {
            this.cardLastDigits = cardLastDigits
        }

        override fun build(): BancontactPaymentObject =
            BancontactPaymentObject(
                name = name,
                countryCode = countryCode,
                bic = bic,
                ibanLastChars = ibanLastChars,
                cardLastDigits = cardLastDigits,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is BancontactPaymentObject &&
                name == other.name &&
                countryCode == other.countryCode &&
                bic == other.bic &&
                ibanLastChars == other.ibanLastChars &&
                cardLastDigits == other.cardLastDigits)

    override fun hashCode(): Int =
        Objects.hash(name, countryCode, bic, ibanLastChars, cardLastDigits)

    override fun toString(): String =
        "BancontactPaymentObject{name=$name, countryCode=$countryCode, bic=$bic, ibanLastChars=$ibanLastChars, cardLastDigits=$cardLastDigits}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<BancontactPaymentObject>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
