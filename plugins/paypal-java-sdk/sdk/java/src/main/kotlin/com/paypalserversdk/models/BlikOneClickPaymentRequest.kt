package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Information used to pay using BLIK one-click flow. */
@Serializable(with = BlikOneClickPaymentRequest.Serializer::class)
@KeepGeneratedSerializer
class BlikOneClickPaymentRequest
private constructor(
    /** The 6-digit code used to authenticate a consumer within BLIK. */
    @SerialName("auth_code") @get:JvmName("authCode") val authCode: String? = null,
    /**
     * The merchant generated, unique reference serving as a primary identifier for accounts
     * connected between Blik and a merchant.
     */
    @SerialName("consumer_reference")
    @get:JvmName("consumerReference")
    val consumerReference: String,
    /**
     * A bank defined identifier used as a display name to allow the payer to differentiate between
     * multiple registered bank accounts.
     */
    @SerialName("alias_label") @get:JvmName("aliasLabel") val aliasLabel: String? = null,
    /**
     * A Blik-defined identifier for a specific Blik-enabled bank account that is associated with a
     * given merchant. Used only in conjunction with a Consumer Reference.
     */
    @SerialName("alias_key") @get:JvmName("aliasKey") val aliasKey: String? = null,
) : JsonSerializable {

    interface ConsumerReferenceStage {
        fun consumerReference(consumerReference: String): FinalStage
    }

    interface FinalStage {
        fun authCode(authCode: String?): FinalStage

        fun consumerReference(consumerReference: String): FinalStage

        fun aliasLabel(aliasLabel: String?): FinalStage

        fun aliasKey(aliasKey: String?): FinalStage

        fun build(): BlikOneClickPaymentRequest
    }

    private class Builder : ConsumerReferenceStage, FinalStage {
        private var authCode: String? = null
        private var consumerReference: String? = null
        private var aliasLabel: String? = null
        private var aliasKey: String? = null

        constructor()

        constructor(from: BlikOneClickPaymentRequest) {
            authCode = from.authCode
            consumerReference = from.consumerReference
            aliasLabel = from.aliasLabel
            aliasKey = from.aliasKey
        }

        override fun authCode(authCode: String?): Builder = apply { this.authCode = authCode }

        override fun consumerReference(consumerReference: String): Builder = apply {
            this.consumerReference = consumerReference
        }

        override fun aliasLabel(aliasLabel: String?): Builder = apply {
            this.aliasLabel = aliasLabel
        }

        override fun aliasKey(aliasKey: String?): Builder = apply { this.aliasKey = aliasKey }

        override fun build(): BlikOneClickPaymentRequest =
            BlikOneClickPaymentRequest(
                authCode = authCode,
                consumerReference =
                    checkNotNull(consumerReference) { "consumerReference is required" },
                aliasLabel = aliasLabel,
                aliasKey = aliasKey,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is BlikOneClickPaymentRequest &&
                authCode == other.authCode &&
                consumerReference == other.consumerReference &&
                aliasLabel == other.aliasLabel &&
                aliasKey == other.aliasKey)

    override fun hashCode(): Int = Objects.hash(authCode, consumerReference, aliasLabel, aliasKey)

    override fun toString(): String =
        "BlikOneClickPaymentRequest{authCode=$authCode, consumerReference=$consumerReference, aliasLabel=$aliasLabel, aliasKey=$aliasKey}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<BlikOneClickPaymentRequest>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): ConsumerReferenceStage = Builder()
    }
}
