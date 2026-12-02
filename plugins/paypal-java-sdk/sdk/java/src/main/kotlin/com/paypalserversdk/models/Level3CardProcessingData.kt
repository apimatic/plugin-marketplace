package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Collections
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * The level 3 card processing data collections, If your merchant account has been configured for
 * Level 3 processing this field will be passed to the processor on your behalf. Please contact your
 * PayPal Technical Account Manager to define level 3 data for your business.
 */
@Serializable(with = Level3CardProcessingData.Serializer::class)
@KeepGeneratedSerializer
class Level3CardProcessingData
private constructor(
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("shipping_amount") @get:JvmName("shippingAmount") val shippingAmount: Money? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("duty_amount") @get:JvmName("dutyAmount") val dutyAmount: Money? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("discount_amount") @get:JvmName("discountAmount") val discountAmount: Money? = null,
    /**
     * The portable international postal address. Maps to
     * [AddressValidationMetadata](https://github.com/googlei18n/libaddressinput/wiki/AddressValidationMetadata)
     * and HTML 5.1
     * [Autofilling form controls: the autocomplete attribute](https://www.w3.org/TR/html51/sec-forms.html#autofilling-form-controls-the-autocomplete-attribute).
     */
    @SerialName("shipping_address")
    @get:JvmName("shippingAddress")
    val shippingAddress: Address? = null,
    /** Use this field to specify the postal code of the shipping location. */
    @SerialName("ships_from_postal_code")
    @get:JvmName("shipsFromPostalCode")
    val shipsFromPostalCode: String? = null,
    /**
     * A list of the items that were purchased with this payment. If your merchant account has been
     * configured for Level 3 processing this field will be passed to the processor on your behalf.
     */
    @SerialName("line_items") @get:JvmName("lineItems") val lineItems: List<LineItem>? = null,
) : JsonSerializable {

    interface FinalStage {
        fun shippingAmount(shippingAmount: Money?): FinalStage

        fun dutyAmount(dutyAmount: Money?): FinalStage

        fun discountAmount(discountAmount: Money?): FinalStage

        fun shippingAddress(shippingAddress: Address?): FinalStage

        fun shipsFromPostalCode(shipsFromPostalCode: String?): FinalStage

        fun lineItems(lineItems: List<LineItem>?): FinalStage

        fun build(): Level3CardProcessingData
    }

    private class Builder : FinalStage {
        private var shippingAmount: Money? = null
        private var dutyAmount: Money? = null
        private var discountAmount: Money? = null
        private var shippingAddress: Address? = null
        private var shipsFromPostalCode: String? = null
        private var lineItems: List<LineItem>? = null

        constructor()

        constructor(from: Level3CardProcessingData) {
            shippingAmount = from.shippingAmount
            dutyAmount = from.dutyAmount
            discountAmount = from.discountAmount
            shippingAddress = from.shippingAddress
            shipsFromPostalCode = from.shipsFromPostalCode
            lineItems = from.lineItems
        }

        override fun shippingAmount(shippingAmount: Money?): Builder = apply {
            this.shippingAmount = shippingAmount
        }

        override fun dutyAmount(dutyAmount: Money?): Builder = apply {
            this.dutyAmount = dutyAmount
        }

        override fun discountAmount(discountAmount: Money?): Builder = apply {
            this.discountAmount = discountAmount
        }

        override fun shippingAddress(shippingAddress: Address?): Builder = apply {
            this.shippingAddress = shippingAddress
        }

        override fun shipsFromPostalCode(shipsFromPostalCode: String?): Builder = apply {
            this.shipsFromPostalCode = shipsFromPostalCode
        }

        override fun lineItems(lineItems: List<LineItem>?): Builder = apply {
            this.lineItems = lineItems
        }

        override fun build(): Level3CardProcessingData =
            Level3CardProcessingData(
                shippingAmount = shippingAmount,
                dutyAmount = dutyAmount,
                discountAmount = discountAmount,
                shippingAddress = shippingAddress,
                shipsFromPostalCode = shipsFromPostalCode,
                lineItems =
                    lineItems?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is Level3CardProcessingData &&
                shippingAmount == other.shippingAmount &&
                dutyAmount == other.dutyAmount &&
                discountAmount == other.discountAmount &&
                shippingAddress == other.shippingAddress &&
                shipsFromPostalCode == other.shipsFromPostalCode &&
                lineItems == other.lineItems)

    override fun hashCode(): Int =
        Objects.hash(
            shippingAmount,
            dutyAmount,
            discountAmount,
            shippingAddress,
            shipsFromPostalCode,
            lineItems,
        )

    override fun toString(): String =
        "Level3CardProcessingData{shippingAmount=$shippingAmount, dutyAmount=$dutyAmount, discountAmount=$discountAmount, shippingAddress=$shippingAddress, shipsFromPostalCode=$shipsFromPostalCode, lineItems=$lineItems}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<Level3CardProcessingData>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
