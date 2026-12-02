package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Information needed to pay using Bancontact. */
@Serializable(with = BancontactPaymentRequest.Serializer::class)
@KeepGeneratedSerializer
class BancontactPaymentRequest
private constructor(
    /** The full name representation like Mr J Smith. */
    @SerialName("name") @get:JvmName("name") val name: String,
    /**
     * The [two-character ISO 3166-1 code](/api/rest/reference/country-codes/) that identifies the
     * country or region. Note: The country code for Great Britain is GB and not UK as used in the
     * top-level domain names for that country. Use the `C2` country code for China worldwide for
     * comparable uncontrolled price (CUP) method, bank card, and cross-border transactions.
     */
    @SerialName("country_code") @get:JvmName("countryCode") val countryCode: String,
    /** Customizes the payer experience during the approval process for the payment. */
    @SerialName("experience_context")
    @get:JvmName("experienceContext")
    val experienceContext: ExperienceContext? = null,
) : JsonSerializable {

    interface NameStage {
        fun name(name: String): CountryCodeStage
    }

    interface CountryCodeStage {
        fun countryCode(countryCode: String): FinalStage
    }

    interface FinalStage {
        fun name(name: String): FinalStage

        fun countryCode(countryCode: String): FinalStage

        fun experienceContext(experienceContext: ExperienceContext?): FinalStage

        fun build(): BancontactPaymentRequest
    }

    private class Builder : NameStage, CountryCodeStage, FinalStage {
        private var name: String? = null
        private var countryCode: String? = null
        private var experienceContext: ExperienceContext? = null

        constructor()

        constructor(from: BancontactPaymentRequest) {
            name = from.name
            countryCode = from.countryCode
            experienceContext = from.experienceContext
        }

        override fun name(name: String): Builder = apply { this.name = name }

        override fun countryCode(countryCode: String): Builder = apply {
            this.countryCode = countryCode
        }

        override fun experienceContext(experienceContext: ExperienceContext?): Builder = apply {
            this.experienceContext = experienceContext
        }

        override fun build(): BancontactPaymentRequest =
            BancontactPaymentRequest(
                name = checkNotNull(name) { "name is required" },
                countryCode = checkNotNull(countryCode) { "countryCode is required" },
                experienceContext = experienceContext,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is BancontactPaymentRequest &&
                name == other.name &&
                countryCode == other.countryCode &&
                experienceContext == other.experienceContext)

    override fun hashCode(): Int = Objects.hash(name, countryCode, experienceContext)

    override fun toString(): String =
        "BancontactPaymentRequest{name=$name, countryCode=$countryCode, experienceContext=$experienceContext}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<BancontactPaymentRequest>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): NameStage = Builder()
    }
}
