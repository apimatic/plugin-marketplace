package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Information needed to pay using giropay. */
@Serializable(with = GiropayPaymentObject.Serializer::class)
@KeepGeneratedSerializer
class GiropayPaymentObject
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
) : JsonSerializable {

    interface FinalStage {
        fun name(name: String?): FinalStage

        fun countryCode(countryCode: String?): FinalStage

        fun bic(bic: String?): FinalStage

        fun build(): GiropayPaymentObject
    }

    private class Builder : FinalStage {
        private var name: String? = null
        private var countryCode: String? = null
        private var bic: String? = null

        constructor()

        constructor(from: GiropayPaymentObject) {
            name = from.name
            countryCode = from.countryCode
            bic = from.bic
        }

        override fun name(name: String?): Builder = apply { this.name = name }

        override fun countryCode(countryCode: String?): Builder = apply {
            this.countryCode = countryCode
        }

        override fun bic(bic: String?): Builder = apply { this.bic = bic }

        override fun build(): GiropayPaymentObject =
            GiropayPaymentObject(name = name, countryCode = countryCode, bic = bic)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is GiropayPaymentObject &&
                name == other.name &&
                countryCode == other.countryCode &&
                bic == other.bic)

    override fun hashCode(): Int = Objects.hash(name, countryCode, bic)

    override fun toString(): String =
        "GiropayPaymentObject{name=$name, countryCode=$countryCode, bic=$bic}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<GiropayPaymentObject>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
