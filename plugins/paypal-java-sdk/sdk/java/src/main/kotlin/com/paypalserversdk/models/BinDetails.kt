package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Collections
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Bank Identification Number (BIN) details used to fund a payment. */
@Serializable(with = BinDetails.Serializer::class)
@KeepGeneratedSerializer
class BinDetails
private constructor(
    /**
     * The Bank Identification Number (BIN) signifies the number that is being used to identify the
     * granular level details (except the PII information) of the card.
     */
    @SerialName("bin") @get:JvmName("bin") val bin: String? = null,
    /** The issuer of the card instrument. */
    @SerialName("issuing_bank") @get:JvmName("issuingBank") val issuingBank: String? = null,
    /**
     * The [two-character ISO 3166-1 code](/api/rest/reference/country-codes/) that identifies the
     * country or region. Note: The country code for Great Britain is GB and not UK as used in the
     * top-level domain names for that country. Use the `C2` country code for China worldwide for
     * comparable uncontrolled price (CUP) method, bank card, and cross-border transactions.
     */
    @SerialName("bin_country_code")
    @get:JvmName("binCountryCode")
    val binCountryCode: String? = null,
    /**
     * The type of card product assigned to the BIN by the issuer. These values are defined by the
     * issuer and may change over time. Some examples include: PREPAID_GIFT, CONSUMER, CORPORATE.
     */
    @SerialName("products") @get:JvmName("products") val products: List<String>? = null,
) : JsonSerializable {

    interface FinalStage {
        fun bin(bin: String?): FinalStage

        fun issuingBank(issuingBank: String?): FinalStage

        fun binCountryCode(binCountryCode: String?): FinalStage

        fun products(products: List<String>?): FinalStage

        fun build(): BinDetails
    }

    private class Builder : FinalStage {
        private var bin: String? = null
        private var issuingBank: String? = null
        private var binCountryCode: String? = null
        private var products: List<String>? = null

        constructor()

        constructor(from: BinDetails) {
            bin = from.bin
            issuingBank = from.issuingBank
            binCountryCode = from.binCountryCode
            products = from.products
        }

        override fun bin(bin: String?): Builder = apply { this.bin = bin }

        override fun issuingBank(issuingBank: String?): Builder = apply {
            this.issuingBank = issuingBank
        }

        override fun binCountryCode(binCountryCode: String?): Builder = apply {
            this.binCountryCode = binCountryCode
        }

        override fun products(products: List<String>?): Builder = apply { this.products = products }

        override fun build(): BinDetails =
            BinDetails(
                bin = bin,
                issuingBank = issuingBank,
                binCountryCode = binCountryCode,
                products =
                    products?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is BinDetails &&
                bin == other.bin &&
                issuingBank == other.issuingBank &&
                binCountryCode == other.binCountryCode &&
                products == other.products)

    override fun hashCode(): Int = Objects.hash(bin, issuingBank, binCountryCode, products)

    override fun toString(): String =
        "BinDetails{bin=$bin, issuingBank=$issuingBank, binCountryCode=$binCountryCode, products=$products}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<BinDetails>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
