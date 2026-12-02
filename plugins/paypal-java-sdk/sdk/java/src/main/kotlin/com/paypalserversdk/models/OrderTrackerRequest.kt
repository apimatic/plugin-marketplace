package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.ShipmentCarrier
import java.util.Collections
import java.util.Objects
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The tracking details of an order. */
@Serializable(with = OrderTrackerRequest.Serializer::class)
@KeepGeneratedSerializer
class OrderTrackerRequest
private constructor(
    /** The tracking number for the shipment. This property supports Unicode. */
    @SerialName("tracking_number")
    @get:JvmName("trackingNumber")
    val trackingNumber: String? = null,
    /**
     * The carrier for the shipment. Some carriers have a global version as well as local
     * subsidiaries. The subsidiaries are repeated over many countries and might also have an entry
     * in the global list. Choose the carrier for your country. If the carrier is not available for
     * your country, choose the global version of the carrier. If your carrier name is not in the
     * list, set `carrier` to `OTHER` and set carrier name in `carrier_name_other`. For allowed
     * values, see Carriers.
     */
    @SerialName("carrier") @get:JvmName("carrier") val carrier: ShipmentCarrier? = null,
    /**
     * The name of the carrier for the shipment. Provide this value only if the carrier parameter is
     * OTHER. This property supports Unicode.
     */
    @SerialName("carrier_name_other")
    @get:JvmName("carrierNameOther")
    val carrierNameOther: String? = null,
    /** The PayPal capture ID. */
    @SerialName("capture_id") @get:JvmName("captureId") val captureId: String,
    /**
     * If true, PayPal will send an email notification to the payer of the PayPal transaction. The
     * email contains the tracking details provided through the Orders tracking API request.
     * Independent of any value passed for `notify_payer`, the payer may receive tracking
     * notifications within the PayPal app, based on the user's notification preferences.
     */
    @SerialName("notify_payer")
    @EncodeDefault
    @get:JvmName("notifyPayer")
    val notifyPayer: Boolean = false,
    /** An array of details of items in the shipment. */
    @SerialName("items") @get:JvmName("items") val items: List<OrderTrackerItem>? = null,
) : JsonSerializable {

    interface CaptureIdStage {
        fun captureId(captureId: String): FinalStage
    }

    interface FinalStage {
        fun trackingNumber(trackingNumber: String?): FinalStage

        fun carrier(carrier: ShipmentCarrier?): FinalStage

        fun carrierNameOther(carrierNameOther: String?): FinalStage

        fun captureId(captureId: String): FinalStage

        fun notifyPayer(notifyPayer: Boolean): FinalStage

        fun items(items: List<OrderTrackerItem>?): FinalStage

        fun build(): OrderTrackerRequest
    }

    private class Builder : CaptureIdStage, FinalStage {
        private var trackingNumber: String? = null
        private var carrier: ShipmentCarrier? = null
        private var carrierNameOther: String? = null
        private var captureId: String? = null
        private var notifyPayer: Boolean = false
        private var items: List<OrderTrackerItem>? = null

        constructor()

        constructor(from: OrderTrackerRequest) {
            trackingNumber = from.trackingNumber
            carrier = from.carrier
            carrierNameOther = from.carrierNameOther
            captureId = from.captureId
            notifyPayer = from.notifyPayer
            items = from.items
        }

        override fun trackingNumber(trackingNumber: String?): Builder = apply {
            this.trackingNumber = trackingNumber
        }

        override fun carrier(carrier: ShipmentCarrier?): Builder = apply { this.carrier = carrier }

        override fun carrierNameOther(carrierNameOther: String?): Builder = apply {
            this.carrierNameOther = carrierNameOther
        }

        override fun captureId(captureId: String): Builder = apply { this.captureId = captureId }

        override fun notifyPayer(notifyPayer: Boolean): Builder = apply {
            this.notifyPayer = notifyPayer
        }

        override fun items(items: List<OrderTrackerItem>?): Builder = apply { this.items = items }

        override fun build(): OrderTrackerRequest =
            OrderTrackerRequest(
                trackingNumber = trackingNumber,
                carrier = carrier,
                carrierNameOther = carrierNameOther,
                captureId = checkNotNull(captureId) { "captureId is required" },
                notifyPayer = notifyPayer,
                items = items?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is OrderTrackerRequest &&
                trackingNumber == other.trackingNumber &&
                carrier == other.carrier &&
                carrierNameOther == other.carrierNameOther &&
                captureId == other.captureId &&
                notifyPayer == other.notifyPayer &&
                items == other.items)

    override fun hashCode(): Int =
        Objects.hash(trackingNumber, carrier, carrierNameOther, captureId, notifyPayer, items)

    override fun toString(): String =
        "OrderTrackerRequest{trackingNumber=$trackingNumber, carrier=$carrier, carrierNameOther=$carrierNameOther, captureId=$captureId, notifyPayer=$notifyPayer, items=$items}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<OrderTrackerRequest>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): CaptureIdStage = Builder()
    }
}
