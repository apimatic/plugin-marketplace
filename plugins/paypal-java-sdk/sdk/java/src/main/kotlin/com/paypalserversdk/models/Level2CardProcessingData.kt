package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * The level 2 card processing data collections. If your merchant account has been configured for
 * Level 2 processing this field will be passed to the processor on your behalf. Please contact your
 * PayPal Technical Account Manager to define level 2 data for your business.
 */
@Serializable(with = Level2CardProcessingData.Serializer::class)
@KeepGeneratedSerializer
class Level2CardProcessingData
private constructor(
    /**
     * Use this field to pass a purchase identification value of up to 127 ASCII characters. The
     * length of this field will be adjusted to meet network specifications (25chars for Visa and
     * Mastercard, 17chars for Amex), and the original invoice ID will still be displayed in your
     * existing reports.
     */
    @SerialName("invoice_id") @get:JvmName("invoiceId") val invoiceId: String? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("tax_total") @get:JvmName("taxTotal") val taxTotal: Money? = null,
) : JsonSerializable {

    interface FinalStage {
        fun invoiceId(invoiceId: String?): FinalStage

        fun taxTotal(taxTotal: Money?): FinalStage

        fun build(): Level2CardProcessingData
    }

    private class Builder : FinalStage {
        private var invoiceId: String? = null
        private var taxTotal: Money? = null

        constructor()

        constructor(from: Level2CardProcessingData) {
            invoiceId = from.invoiceId
            taxTotal = from.taxTotal
        }

        override fun invoiceId(invoiceId: String?): Builder = apply { this.invoiceId = invoiceId }

        override fun taxTotal(taxTotal: Money?): Builder = apply { this.taxTotal = taxTotal }

        override fun build(): Level2CardProcessingData =
            Level2CardProcessingData(invoiceId = invoiceId, taxTotal = taxTotal)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is Level2CardProcessingData &&
                invoiceId == other.invoiceId &&
                taxTotal == other.taxTotal)

    override fun hashCode(): Int = Objects.hash(invoiceId, taxTotal)

    override fun toString(): String =
        "Level2CardProcessingData{invoiceId=$invoiceId, taxTotal=$taxTotal}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<Level2CardProcessingData>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
