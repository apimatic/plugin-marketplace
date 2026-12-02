package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Information needed to pay using iDEAL. */
@Serializable(with = IDealPaymentRequest.Serializer::class)
@KeepGeneratedSerializer
class IDealPaymentRequest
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
    /**
     * The business identification code (BIC). In payments systems, a BIC is used to identify a
     * specific business, most commonly a bank.
     */
    @SerialName("bic") @get:JvmName("bic") val bic: String? = null,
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

        fun bic(bic: String?): FinalStage

        fun experienceContext(experienceContext: ExperienceContext?): FinalStage

        fun build(): IDealPaymentRequest
    }

    private class Builder : NameStage, CountryCodeStage, FinalStage {
        private var name: String? = null
        private var countryCode: String? = null
        private var bic: String? = null
        private var experienceContext: ExperienceContext? = null

        constructor()

        constructor(from: IDealPaymentRequest) {
            name = from.name
            countryCode = from.countryCode
            bic = from.bic
            experienceContext = from.experienceContext
        }

        override fun name(name: String): Builder = apply { this.name = name }

        override fun countryCode(countryCode: String): Builder = apply {
            this.countryCode = countryCode
        }

        override fun bic(bic: String?): Builder = apply { this.bic = bic }

        override fun experienceContext(experienceContext: ExperienceContext?): Builder = apply {
            this.experienceContext = experienceContext
        }

        override fun build(): IDealPaymentRequest =
            IDealPaymentRequest(
                name = checkNotNull(name) { "name is required" },
                countryCode = checkNotNull(countryCode) { "countryCode is required" },
                bic = bic,
                experienceContext = experienceContext,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is IDealPaymentRequest &&
                name == other.name &&
                countryCode == other.countryCode &&
                bic == other.bic &&
                experienceContext == other.experienceContext)

    override fun hashCode(): Int = Objects.hash(name, countryCode, bic, experienceContext)

    override fun toString(): String =
        "IDealPaymentRequest{name=$name, countryCode=$countryCode, bic=$bic, experienceContext=$experienceContext}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<IDealPaymentRequest>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): NameStage = Builder()
    }
}
