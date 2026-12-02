package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.VenmoWalletExperienceContextShippingPreference
import com.paypalserversdk.models.enums.VenmoWalletExperienceContextUserAction
import java.util.Objects
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * Customizes the buyer experience during the approval process for payment with Venmo. Note:
 * Partners and Marketplaces might configure shipping_preference during partner account setup, which
 * overrides the request values.
 */
@Serializable(with = VenmoWalletExperienceContext.Serializer::class)
@KeepGeneratedSerializer
class VenmoWalletExperienceContext
private constructor(
    /**
     * The business name of the merchant. The pattern is defined by an external party and supports
     * Unicode.
     */
    @SerialName("brand_name") @get:JvmName("brandName") val brandName: String? = null,
    /** The location from which the shipping address is derived. */
    @SerialName("shipping_preference")
    @EncodeDefault
    @get:JvmName("shippingPreference")
    val shippingPreference: VenmoWalletExperienceContextShippingPreference =
        VenmoWalletExperienceContextShippingPreference.GET_FROM_FILE,
    /** CallBack Configuration that the merchant can provide to PayPal/Venmo. */
    @SerialName("order_update_callback_config")
    @get:JvmName("orderUpdateCallbackConfig")
    val orderUpdateCallbackConfig: CallbackConfiguration? = null,
    /** Configures a Continue or Pay Now checkout flow. */
    @SerialName("user_action")
    @EncodeDefault
    @get:JvmName("userAction")
    val userAction: VenmoWalletExperienceContextUserAction =
        VenmoWalletExperienceContextUserAction.CONTINUE,
) : JsonSerializable {

    interface FinalStage {
        fun brandName(brandName: String?): FinalStage

        fun shippingPreference(
            shippingPreference: VenmoWalletExperienceContextShippingPreference
        ): FinalStage

        fun orderUpdateCallbackConfig(orderUpdateCallbackConfig: CallbackConfiguration?): FinalStage

        fun userAction(userAction: VenmoWalletExperienceContextUserAction): FinalStage

        fun build(): VenmoWalletExperienceContext
    }

    private class Builder : FinalStage {
        private var brandName: String? = null
        private var shippingPreference: VenmoWalletExperienceContextShippingPreference =
            VenmoWalletExperienceContextShippingPreference.GET_FROM_FILE
        private var orderUpdateCallbackConfig: CallbackConfiguration? = null
        private var userAction: VenmoWalletExperienceContextUserAction =
            VenmoWalletExperienceContextUserAction.CONTINUE

        constructor()

        constructor(from: VenmoWalletExperienceContext) {
            brandName = from.brandName
            shippingPreference = from.shippingPreference
            orderUpdateCallbackConfig = from.orderUpdateCallbackConfig
            userAction = from.userAction
        }

        override fun brandName(brandName: String?): Builder = apply { this.brandName = brandName }

        override fun shippingPreference(
            shippingPreference: VenmoWalletExperienceContextShippingPreference
        ): Builder = apply { this.shippingPreference = shippingPreference }

        override fun orderUpdateCallbackConfig(
            orderUpdateCallbackConfig: CallbackConfiguration?
        ): Builder = apply { this.orderUpdateCallbackConfig = orderUpdateCallbackConfig }

        override fun userAction(userAction: VenmoWalletExperienceContextUserAction): Builder =
            apply {
                this.userAction = userAction
            }

        override fun build(): VenmoWalletExperienceContext =
            VenmoWalletExperienceContext(
                brandName = brandName,
                shippingPreference = shippingPreference,
                orderUpdateCallbackConfig = orderUpdateCallbackConfig,
                userAction = userAction,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is VenmoWalletExperienceContext &&
                brandName == other.brandName &&
                shippingPreference == other.shippingPreference &&
                orderUpdateCallbackConfig == other.orderUpdateCallbackConfig &&
                userAction == other.userAction)

    override fun hashCode(): Int =
        Objects.hash(brandName, shippingPreference, orderUpdateCallbackConfig, userAction)

    override fun toString(): String =
        "VenmoWalletExperienceContext{brandName=$brandName, shippingPreference=$shippingPreference, orderUpdateCallbackConfig=$orderUpdateCallbackConfig, userAction=$userAction}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<VenmoWalletExperienceContext>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
