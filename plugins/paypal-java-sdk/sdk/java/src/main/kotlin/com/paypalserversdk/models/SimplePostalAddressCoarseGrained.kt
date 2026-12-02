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
 * A simple postal address with coarse-grained fields. Do not use for an international address. Use
 * for backward compatibility only. Does not contain phone.
 */
@Serializable(with = SimplePostalAddressCoarseGrained.Serializer::class)
@KeepGeneratedSerializer
class SimplePostalAddressCoarseGrained
private constructor(
    /** The first line of the address. For example, number or street. */
    @SerialName("line1") @get:JvmName("line1") val line1: String,
    /** The second line of the address. For example, suite or apartment number. */
    @SerialName("line2") @get:JvmName("line2") val line2: String? = null,
    /** The city name. */
    @SerialName("city") @get:JvmName("city") val city: String,
    /**
     * The [code](/docs/api/reference/state-codes/) for a US state or the equivalent for other
     * countries. Required for transactions if the address is in one of these countries:
     * [Argentina](/docs/api/reference/state-codes/#argentina),
     * [Brazil](/docs/api/reference/state-codes/#brazil),
     * [Canada](/docs/api/reference/state-codes/#canada),
     * [China](/docs/api/reference/state-codes/#china),
     * [India](/docs/api/reference/state-codes/#india),
     * [Italy](/docs/api/reference/state-codes/#italy),
     * [Japan](/docs/api/reference/state-codes/#japan),
     * [Mexico](/docs/api/reference/state-codes/#mexico),
     * [Thailand](/docs/api/reference/state-codes/#thailand), or
     * [United States](/docs/api/reference/state-codes/#usa). Maximum length is 40 single-byte
     * characters.
     */
    @SerialName("state") @get:JvmName("state") val state: String? = null,
    /**
     * The [two-character ISO 3166-1 code](/docs/integration/direct/rest/country-codes/) that
     * identifies the country or region. Note: The country code for Great Britain is GB and not UK
     * as used in the top-level domain names for that country. Use the `C2` country code for China
     * worldwide for comparable uncontrolled price (CUP) method, bank card, and cross-border
     * transactions.
     */
    @SerialName("country_code") @get:JvmName("countryCode") val countryCode: String,
    /**
     * The postal code, which is the zip code or equivalent. Typically required for countries with a
     * postal code or an equivalent. See [postal code](https://en.wikipedia.org/wiki/Postal_code).
     */
    @SerialName("postal_code") @get:JvmName("postalCode") val postalCode: String? = null,
) : JsonSerializable {

    interface Line1Stage {
        fun line1(line1: String): CityStage
    }

    interface CityStage {
        fun city(city: String): CountryCodeStage
    }

    interface CountryCodeStage {
        fun countryCode(countryCode: String): FinalStage
    }

    interface FinalStage {
        fun line1(line1: String): FinalStage

        fun line2(line2: String?): FinalStage

        fun city(city: String): FinalStage

        fun state(state: String?): FinalStage

        fun countryCode(countryCode: String): FinalStage

        fun postalCode(postalCode: String?): FinalStage

        fun build(): SimplePostalAddressCoarseGrained
    }

    private class Builder : Line1Stage, CityStage, CountryCodeStage, FinalStage {
        private var line1: String? = null
        private var line2: String? = null
        private var city: String? = null
        private var state: String? = null
        private var countryCode: String? = null
        private var postalCode: String? = null

        constructor()

        constructor(from: SimplePostalAddressCoarseGrained) {
            line1 = from.line1
            line2 = from.line2
            city = from.city
            state = from.state
            countryCode = from.countryCode
            postalCode = from.postalCode
        }

        override fun line1(line1: String): Builder = apply { this.line1 = line1 }

        override fun line2(line2: String?): Builder = apply { this.line2 = line2 }

        override fun city(city: String): Builder = apply { this.city = city }

        override fun state(state: String?): Builder = apply { this.state = state }

        override fun countryCode(countryCode: String): Builder = apply {
            this.countryCode = countryCode
        }

        override fun postalCode(postalCode: String?): Builder = apply {
            this.postalCode = postalCode
        }

        override fun build(): SimplePostalAddressCoarseGrained =
            SimplePostalAddressCoarseGrained(
                line1 = checkNotNull(line1) { "line1 is required" },
                line2 = line2,
                city = checkNotNull(city) { "city is required" },
                state = state,
                countryCode = checkNotNull(countryCode) { "countryCode is required" },
                postalCode = postalCode,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is SimplePostalAddressCoarseGrained &&
                line1 == other.line1 &&
                line2 == other.line2 &&
                city == other.city &&
                state == other.state &&
                countryCode == other.countryCode &&
                postalCode == other.postalCode)

    override fun hashCode(): Int = Objects.hash(line1, line2, city, state, countryCode, postalCode)

    override fun toString(): String =
        "SimplePostalAddressCoarseGrained{line1=$line1, line2=$line2, city=$city, state=$state, countryCode=$countryCode, postalCode=$postalCode}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<SimplePostalAddressCoarseGrained>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): Line1Stage = Builder()
    }
}
