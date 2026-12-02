package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.TaxIdType
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * The tax ID of the customer. The customer is also known as the payer. Both `tax_id` and
 * `tax_id_type` are required.
 */
@Serializable(with = TaxInfo.Serializer::class)
@KeepGeneratedSerializer
class TaxInfo
private constructor(
    /** The customer's tax ID value. */
    @SerialName("tax_id") @get:JvmName("taxId") val taxId: String,
    /** The customer's tax ID type. */
    @SerialName("tax_id_type") @get:JvmName("taxIdType") val taxIdType: TaxIdType,
) : JsonSerializable {

    interface TaxIdStage {
        fun taxId(taxId: String): TaxIdTypeStage
    }

    interface TaxIdTypeStage {
        fun taxIdType(taxIdType: TaxIdType): FinalStage
    }

    interface FinalStage {
        fun taxId(taxId: String): FinalStage

        fun taxIdType(taxIdType: TaxIdType): FinalStage

        fun build(): TaxInfo
    }

    private class Builder : TaxIdStage, TaxIdTypeStage, FinalStage {
        private var taxId: String? = null
        private var taxIdType: TaxIdType? = null

        constructor()

        constructor(from: TaxInfo) {
            taxId = from.taxId
            taxIdType = from.taxIdType
        }

        override fun taxId(taxId: String): Builder = apply { this.taxId = taxId }

        override fun taxIdType(taxIdType: TaxIdType): Builder = apply { this.taxIdType = taxIdType }

        override fun build(): TaxInfo =
            TaxInfo(
                taxId = checkNotNull(taxId) { "taxId is required" },
                taxIdType = checkNotNull(taxIdType) { "taxIdType is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is TaxInfo && taxId == other.taxId && taxIdType == other.taxIdType)

    override fun hashCode(): Int = Objects.hash(taxId, taxIdType)

    override fun toString(): String = "TaxInfo{taxId=$taxId, taxIdType=$taxIdType}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<TaxInfo>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): TaxIdStage = Builder()
    }
}
