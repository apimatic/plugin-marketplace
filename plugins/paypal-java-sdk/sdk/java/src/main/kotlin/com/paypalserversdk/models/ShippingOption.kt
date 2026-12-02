package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.ShippingType
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The options that the payee or merchant offers to the payer to ship or pick up their items. */
@Serializable(with = ShippingOption.Serializer::class)
@KeepGeneratedSerializer
class ShippingOption
private constructor(
    /** A unique ID that identifies a payer-selected shipping option. */
    @SerialName("id") @get:JvmName("id") val id: String,
    /**
     * A description that the payer sees, which helps them choose an appropriate shipping option.
     * For example, `Free Shipping`, `USPS Priority Shipping`, `Expédition prioritaire USPS`, or
     * `USPS yōuxiān fā huò`. Localize this description to the payer's locale.
     */
    @SerialName("label") @get:JvmName("label") val label: String,
    /** A classification for the method of purchase fulfillment. */
    @SerialName("type") @get:JvmName("type") val type: ShippingType? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("amount") @get:JvmName("amount") val amount: Money? = null,
    /**
     * If the API request sets `selected = true`, it represents the shipping option that the payee
     * or merchant expects to be pre-selected for the payer when they first view the
     * `shipping.options` in the PayPal Checkout experience. As part of the response if a
     * `shipping.option` contains `selected=true`, it represents the shipping option that the payer
     * selected during the course of checkout with PayPal. Only one `shipping.option` can be set to
     * `selected=true`.
     */
    @SerialName("selected") @get:JvmName("selected") val selected: Boolean,
) : JsonSerializable {

    interface IdStage {
        fun id(id: String): LabelStage
    }

    interface LabelStage {
        fun label(label: String): SelectedStage
    }

    interface SelectedStage {
        fun selected(selected: Boolean): FinalStage
    }

    interface FinalStage {
        fun id(id: String): FinalStage

        fun label(label: String): FinalStage

        fun type(type: ShippingType?): FinalStage

        fun amount(amount: Money?): FinalStage

        fun selected(selected: Boolean): FinalStage

        fun build(): ShippingOption
    }

    private class Builder : IdStage, LabelStage, SelectedStage, FinalStage {
        private var id: String? = null
        private var label: String? = null
        private var type: ShippingType? = null
        private var amount: Money? = null
        private var selected: Boolean? = null

        constructor()

        constructor(from: ShippingOption) {
            id = from.id
            label = from.label
            type = from.type
            amount = from.amount
            selected = from.selected
        }

        override fun id(id: String): Builder = apply { this.id = id }

        override fun label(label: String): Builder = apply { this.label = label }

        override fun type(type: ShippingType?): Builder = apply { this.type = type }

        override fun amount(amount: Money?): Builder = apply { this.amount = amount }

        override fun selected(selected: Boolean): Builder = apply { this.selected = selected }

        override fun build(): ShippingOption =
            ShippingOption(
                id = checkNotNull(id) { "id is required" },
                label = checkNotNull(label) { "label is required" },
                type = type,
                amount = amount,
                selected = checkNotNull(selected) { "selected is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ShippingOption &&
                id == other.id &&
                label == other.label &&
                type == other.type &&
                amount == other.amount &&
                selected == other.selected)

    override fun hashCode(): Int = Objects.hash(id, label, type, amount, selected)

    override fun toString(): String =
        "ShippingOption{id=$id, label=$label, type=$type, amount=$amount, selected=$selected}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ShippingOption>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
