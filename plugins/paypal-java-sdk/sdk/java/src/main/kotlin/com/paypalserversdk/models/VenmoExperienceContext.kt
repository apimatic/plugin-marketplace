package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.VaultInstructionAction
import com.paypalserversdk.models.enums.VaultUserAction
import com.paypalserversdk.models.enums.VenmoExperienceContextShippingPreference
import java.util.Objects
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** A resource representing an experience context of vault a venmo account. */
@Serializable(with = VenmoExperienceContext.Serializer::class)
@KeepGeneratedSerializer
class VenmoExperienceContext
private constructor(
    /**
     * The label that overrides the business name in the PayPal account on the PayPal site. The
     * pattern is defined by an external party and supports Unicode.
     */
    @SerialName("brand_name") @get:JvmName("brandName") val brandName: String? = null,
    /** The shipping preference. This only applies to PayPal payment source. */
    @SerialName("shipping_preference")
    @EncodeDefault
    @get:JvmName("shippingPreference")
    val shippingPreference: VenmoExperienceContextShippingPreference =
        VenmoExperienceContextShippingPreference.GET_FROM_FILE,
    /**
     * DEPRECATED. Vault Instruction on action to be performed after a successful payer approval.
     */
    @SerialName("vault_instruction")
    @get:JvmName("vaultInstruction")
    val vaultInstruction: VaultInstructionAction? = null,
    /** User Action on action to be performed after a successful payer approval. */
    @SerialName("user_action")
    @EncodeDefault
    @get:JvmName("userAction")
    val userAction: VaultUserAction = VaultUserAction.CONTINUE,
) : JsonSerializable {

    interface FinalStage {
        fun brandName(brandName: String?): FinalStage

        fun shippingPreference(
            shippingPreference: VenmoExperienceContextShippingPreference
        ): FinalStage

        fun vaultInstruction(vaultInstruction: VaultInstructionAction?): FinalStage

        fun userAction(userAction: VaultUserAction): FinalStage

        fun build(): VenmoExperienceContext
    }

    private class Builder : FinalStage {
        private var brandName: String? = null
        private var shippingPreference: VenmoExperienceContextShippingPreference =
            VenmoExperienceContextShippingPreference.GET_FROM_FILE
        private var vaultInstruction: VaultInstructionAction? = null
        private var userAction: VaultUserAction = VaultUserAction.CONTINUE

        constructor()

        constructor(from: VenmoExperienceContext) {
            brandName = from.brandName
            shippingPreference = from.shippingPreference
            vaultInstruction = from.vaultInstruction
            userAction = from.userAction
        }

        override fun brandName(brandName: String?): Builder = apply { this.brandName = brandName }

        override fun shippingPreference(
            shippingPreference: VenmoExperienceContextShippingPreference
        ): Builder = apply { this.shippingPreference = shippingPreference }

        override fun vaultInstruction(vaultInstruction: VaultInstructionAction?): Builder = apply {
            this.vaultInstruction = vaultInstruction
        }

        override fun userAction(userAction: VaultUserAction): Builder = apply {
            this.userAction = userAction
        }

        override fun build(): VenmoExperienceContext =
            VenmoExperienceContext(
                brandName = brandName,
                shippingPreference = shippingPreference,
                vaultInstruction = vaultInstruction,
                userAction = userAction,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is VenmoExperienceContext &&
                brandName == other.brandName &&
                shippingPreference == other.shippingPreference &&
                vaultInstruction == other.vaultInstruction &&
                userAction == other.userAction)

    override fun hashCode(): Int =
        Objects.hash(brandName, shippingPreference, vaultInstruction, userAction)

    override fun toString(): String =
        "VenmoExperienceContext{brandName=$brandName, shippingPreference=$shippingPreference, vaultInstruction=$vaultInstruction, userAction=$userAction}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<VenmoExperienceContext>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
