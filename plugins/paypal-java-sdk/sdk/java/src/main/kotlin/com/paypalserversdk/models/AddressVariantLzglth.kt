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
 * The portable international postal address. Maps to
 * [AddressValidationMetadata](https://github.com/googlei18n/libaddressinput/wiki/AddressValidationMetadata)
 * and HTML 5.1
 * [Autofilling form controls: the autocomplete attribute](https://www.w3.org/TR/html51/sec-forms.html#autofilling-form-controls-the-autocomplete-attribute).
 */
@Serializable(with = AddressVariantLzglth.Serializer::class)
@KeepGeneratedSerializer
class AddressVariantLzglth
private constructor(
    /**
     * The first line of the address, such as number and street, for example, `173 Drury Lane`.
     * Needed for data entry, and Compliance and Risk checks. This field needs to pass the full
     * address.
     */
    @SerialName("address_line_1") @get:JvmName("addressLine1") val addressLine1: String? = null,
    /** The second line of the address, for example, a suite or apartment number. */
    @SerialName("address_line_2") @get:JvmName("addressLine2") val addressLine2: String? = null,
    /** A city, town, or village. Smaller than `admin_area_level_1`. */
    @SerialName("admin_area_2") @get:JvmName("adminArea2") val adminArea2: String? = null,
    /**
     * The highest-level sub-division in a country, which is usually a province, state, or
     * ISO-3166-2 subdivision. This data is formatted for postal delivery, for example, `CA` and not
     * `California`. Value, by country, is:<ul><li>UK. A county.</li><li>US. A
     * state.</li><li>Canada. A province.</li><li>Japan. A prefecture.</li><li>Switzerland. A
     * *kanton*.</li></ul>
     */
    @SerialName("admin_area_1") @get:JvmName("adminArea1") val adminArea1: String? = null,
    /**
     * The postal code, which is the ZIP code or equivalent. Typically required for countries with a
     * postal code or an equivalent. See [postal code](https://en.wikipedia.org/wiki/Postal_code).
     */
    @SerialName("postal_code") @get:JvmName("postalCode") val postalCode: String? = null,
    /**
     * The [2-character ISO 3166-1 code](/api/rest/reference/country-codes/) that identifies the
     * country or region. Note: The country code for Great Britain is GB and not UK as used in the
     * top-level domain names for that country. Use the `C2` country code for China worldwide for
     * comparable uncontrolled price (CUP) method, bank card, and cross-border transactions.
     */
    @SerialName("country_code") @get:JvmName("countryCode") val countryCode: String,
) : JsonSerializable {

    interface CountryCodeStage {
        fun countryCode(countryCode: String): FinalStage
    }

    interface FinalStage {
        fun addressLine1(addressLine1: String?): FinalStage

        fun addressLine2(addressLine2: String?): FinalStage

        fun adminArea2(adminArea2: String?): FinalStage

        fun adminArea1(adminArea1: String?): FinalStage

        fun postalCode(postalCode: String?): FinalStage

        fun countryCode(countryCode: String): FinalStage

        fun build(): AddressVariantLzglth
    }

    private class Builder : CountryCodeStage, FinalStage {
        private var addressLine1: String? = null
        private var addressLine2: String? = null
        private var adminArea2: String? = null
        private var adminArea1: String? = null
        private var postalCode: String? = null
        private var countryCode: String? = null

        constructor()

        constructor(from: AddressVariantLzglth) {
            addressLine1 = from.addressLine1
            addressLine2 = from.addressLine2
            adminArea2 = from.adminArea2
            adminArea1 = from.adminArea1
            postalCode = from.postalCode
            countryCode = from.countryCode
        }

        override fun addressLine1(addressLine1: String?): Builder = apply {
            this.addressLine1 = addressLine1
        }

        override fun addressLine2(addressLine2: String?): Builder = apply {
            this.addressLine2 = addressLine2
        }

        override fun adminArea2(adminArea2: String?): Builder = apply {
            this.adminArea2 = adminArea2
        }

        override fun adminArea1(adminArea1: String?): Builder = apply {
            this.adminArea1 = adminArea1
        }

        override fun postalCode(postalCode: String?): Builder = apply {
            this.postalCode = postalCode
        }

        override fun countryCode(countryCode: String): Builder = apply {
            this.countryCode = countryCode
        }

        override fun build(): AddressVariantLzglth =
            AddressVariantLzglth(
                addressLine1 = addressLine1,
                addressLine2 = addressLine2,
                adminArea2 = adminArea2,
                adminArea1 = adminArea1,
                postalCode = postalCode,
                countryCode = checkNotNull(countryCode) { "countryCode is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is AddressVariantLzglth &&
                addressLine1 == other.addressLine1 &&
                addressLine2 == other.addressLine2 &&
                adminArea2 == other.adminArea2 &&
                adminArea1 == other.adminArea1 &&
                postalCode == other.postalCode &&
                countryCode == other.countryCode)

    override fun hashCode(): Int =
        Objects.hash(addressLine1, addressLine2, adminArea2, adminArea1, postalCode, countryCode)

    override fun toString(): String =
        "AddressVariantLzglth{addressLine1=$addressLine1, addressLine2=$addressLine2, adminArea2=$adminArea2, adminArea1=$adminArea1, postalCode=$postalCode, countryCode=$countryCode}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<AddressVariantLzglth>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): CountryCodeStage = Builder()
    }
}
