package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Information used to pay using BLIK. */
@Serializable(with = BlikPaymentObject.Serializer::class)
@KeepGeneratedSerializer
class BlikPaymentObject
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
    /** Information used to pay using BLIK one-click flow. */
    @SerialName("one_click")
    @get:JvmName("oneClick")
    val oneClick: BlikOneClickPaymentObject? = null,
) : JsonSerializable {

    interface FinalStage {
        fun name(name: String?): FinalStage

        fun countryCode(countryCode: String?): FinalStage

        fun email(email: String?): FinalStage

        fun oneClick(oneClick: BlikOneClickPaymentObject?): FinalStage

        fun build(): BlikPaymentObject
    }

    private class Builder : FinalStage {
        private var name: String? = null
        private var countryCode: String? = null
        private var email: String? = null
        private var oneClick: BlikOneClickPaymentObject? = null

        constructor()

        constructor(from: BlikPaymentObject) {
            name = from.name
            countryCode = from.countryCode
            email = from.email
            oneClick = from.oneClick
        }

        override fun name(name: String?): Builder = apply { this.name = name }

        override fun countryCode(countryCode: String?): Builder = apply {
            this.countryCode = countryCode
        }

        override fun email(email: String?): Builder = apply { this.email = email }

        override fun oneClick(oneClick: BlikOneClickPaymentObject?): Builder = apply {
            this.oneClick = oneClick
        }

        override fun build(): BlikPaymentObject =
            BlikPaymentObject(
                name = name,
                countryCode = countryCode,
                email = email,
                oneClick = oneClick,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is BlikPaymentObject &&
                name == other.name &&
                countryCode == other.countryCode &&
                email == other.email &&
                oneClick == other.oneClick)

    override fun hashCode(): Int = Objects.hash(name, countryCode, email, oneClick)

    override fun toString(): String =
        "BlikPaymentObject{name=$name, countryCode=$countryCode, email=$email, oneClick=$oneClick}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<BlikPaymentObject>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
