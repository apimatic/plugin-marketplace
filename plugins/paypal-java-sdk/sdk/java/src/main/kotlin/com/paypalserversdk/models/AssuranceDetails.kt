package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * Information about cardholder possession validation and cardholder identification and
 * verifications (ID&V).
 */
@Serializable(with = AssuranceDetails.Serializer::class)
@KeepGeneratedSerializer
class AssuranceDetails
private constructor(
    /**
     * If true, indicates that Cardholder possession validation has been performed on returned
     * payment credential.
     */
    @SerialName("account_verified")
    @EncodeDefault
    @get:JvmName("accountVerified")
    val accountVerified: Boolean = false,
    /**
     * If true, indicates that identification and verifications (ID&V) was performed on the returned
     * payment credential.If false, the same risk-based authentication can be performed as you would
     * for card transactions. This risk-based authentication can include, but not limited to,
     * step-up with 3D Secure protocol if applicable.
     */
    @SerialName("card_holder_authenticated")
    @EncodeDefault
    @get:JvmName("cardHolderAuthenticated")
    val cardHolderAuthenticated: Boolean = false,
) : JsonSerializable {

    interface FinalStage {
        fun accountVerified(accountVerified: Boolean): FinalStage

        fun cardHolderAuthenticated(cardHolderAuthenticated: Boolean): FinalStage

        fun build(): AssuranceDetails
    }

    private class Builder : FinalStage {
        private var accountVerified: Boolean = false
        private var cardHolderAuthenticated: Boolean = false

        constructor()

        constructor(from: AssuranceDetails) {
            accountVerified = from.accountVerified
            cardHolderAuthenticated = from.cardHolderAuthenticated
        }

        override fun accountVerified(accountVerified: Boolean): Builder = apply {
            this.accountVerified = accountVerified
        }

        override fun cardHolderAuthenticated(cardHolderAuthenticated: Boolean): Builder = apply {
            this.cardHolderAuthenticated = cardHolderAuthenticated
        }

        override fun build(): AssuranceDetails =
            AssuranceDetails(
                accountVerified = accountVerified,
                cardHolderAuthenticated = cardHolderAuthenticated,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is AssuranceDetails &&
                accountVerified == other.accountVerified &&
                cardHolderAuthenticated == other.cardHolderAuthenticated)

    override fun hashCode(): Int = Objects.hash(accountVerified, cardHolderAuthenticated)

    override fun toString(): String =
        "AssuranceDetails{accountVerified=$accountVerified, cardHolderAuthenticated=$cardHolderAuthenticated}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<AssuranceDetails>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
