package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The incentive details. */
@Serializable(with = IncentiveDetails.Serializer::class)
@KeepGeneratedSerializer
class IncentiveDetails
private constructor(
    /** The type of incentive, such as a special offer or coupon. */
    @SerialName("incentive_type") @get:JvmName("incentiveType") val incentiveType: String? = null,
    /** The code that identifies an incentive, such as a coupon. */
    @SerialName("incentive_code") @get:JvmName("incentiveCode") val incentiveCode: String? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("incentive_amount")
    @get:JvmName("incentiveAmount")
    val incentiveAmount: MoneyTransactionSearch? = null,
    /** The incentive program code that identifies a merchant loyalty or incentive program. */
    @SerialName("incentive_program_code")
    @get:JvmName("incentiveProgramCode")
    val incentiveProgramCode: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun incentiveType(incentiveType: String?): FinalStage

        fun incentiveCode(incentiveCode: String?): FinalStage

        fun incentiveAmount(incentiveAmount: MoneyTransactionSearch?): FinalStage

        fun incentiveProgramCode(incentiveProgramCode: String?): FinalStage

        fun build(): IncentiveDetails
    }

    private class Builder : FinalStage {
        private var incentiveType: String? = null
        private var incentiveCode: String? = null
        private var incentiveAmount: MoneyTransactionSearch? = null
        private var incentiveProgramCode: String? = null

        constructor()

        constructor(from: IncentiveDetails) {
            incentiveType = from.incentiveType
            incentiveCode = from.incentiveCode
            incentiveAmount = from.incentiveAmount
            incentiveProgramCode = from.incentiveProgramCode
        }

        override fun incentiveType(incentiveType: String?): Builder = apply {
            this.incentiveType = incentiveType
        }

        override fun incentiveCode(incentiveCode: String?): Builder = apply {
            this.incentiveCode = incentiveCode
        }

        override fun incentiveAmount(incentiveAmount: MoneyTransactionSearch?): Builder = apply {
            this.incentiveAmount = incentiveAmount
        }

        override fun incentiveProgramCode(incentiveProgramCode: String?): Builder = apply {
            this.incentiveProgramCode = incentiveProgramCode
        }

        override fun build(): IncentiveDetails =
            IncentiveDetails(
                incentiveType = incentiveType,
                incentiveCode = incentiveCode,
                incentiveAmount = incentiveAmount,
                incentiveProgramCode = incentiveProgramCode,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is IncentiveDetails &&
                incentiveType == other.incentiveType &&
                incentiveCode == other.incentiveCode &&
                incentiveAmount == other.incentiveAmount &&
                incentiveProgramCode == other.incentiveProgramCode)

    override fun hashCode(): Int =
        Objects.hash(incentiveType, incentiveCode, incentiveAmount, incentiveProgramCode)

    override fun toString(): String =
        "IncentiveDetails{incentiveType=$incentiveType, incentiveCode=$incentiveCode, incentiveAmount=$incentiveAmount, incentiveProgramCode=$incentiveProgramCode}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<IncentiveDetails>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
