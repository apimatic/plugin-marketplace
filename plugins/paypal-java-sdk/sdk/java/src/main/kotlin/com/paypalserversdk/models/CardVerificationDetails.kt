package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.CardBrand
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** Card Verification details including the authorization details and 3D SECURE details. */
@Serializable(with = CardVerificationDetails.Serializer::class)
@KeepGeneratedSerializer
class CardVerificationDetails
private constructor(
    /**
     * DEPRECATED. This field is DEPRECATED. Please find the network transaction id data in the 'id'
     * field under the 'network_transaction_reference' object instead of the 'verification' object.
     */
    @SerialName("network_transaction_id")
    @get:JvmName("networkTransactionId")
    val networkTransactionId: String? = null,
    /**
     * DEPRECATED. This field is DEPRECATED. Please find the date data in the 'date' field under the
     * 'network_transaction_reference' object instead of the 'verification' object.
     */
    @SerialName("date") @get:JvmName("date") val date: String? = null,
    /**
     * DEPRECATED. This field is DEPRECATED. Please find the network data in the 'network' field
     * under the 'network_transaction_reference' object instead of the 'verification' object.
     */
    @SerialName("network") @get:JvmName("network") val network: CardBrand? = null,
    /**
     * DEPRECATED. This field is DEPRECATED. Please find the time data in the 'time' field under the
     * 'network_transaction_reference' object instead of the 'verification' object.
     */
    @SerialName("time") @get:JvmName("time") val time: String? = null,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("amount") @get:JvmName("amount") val amount: Money? = null,
    /**
     * The processor response information for payment requests, such as direct credit card
     * transactions.
     */
    @SerialName("processor_response")
    @get:JvmName("processorResponse")
    val processorResponse: CardVerificationProcessorResponse? = null,
    /**
     * DEPRECATED. This field is DEPRECATED. Please find the 3D secure authentication data in the
     * 'three_d_secure' object under the 'authentication_result' object instead of the
     * 'verification' object.
     */
    @SerialName("three_d_secure")
    @get:JvmName("threeDSecure")
    val threeDSecure: JsonElement? = null,
) : JsonSerializable {

    interface FinalStage {
        fun networkTransactionId(networkTransactionId: String?): FinalStage

        fun date(date: String?): FinalStage

        fun network(network: CardBrand?): FinalStage

        fun time(time: String?): FinalStage

        fun amount(amount: Money?): FinalStage

        fun processorResponse(processorResponse: CardVerificationProcessorResponse?): FinalStage

        fun threeDSecure(threeDSecure: JsonElement?): FinalStage

        fun build(): CardVerificationDetails
    }

    private class Builder : FinalStage {
        private var networkTransactionId: String? = null
        private var date: String? = null
        private var network: CardBrand? = null
        private var time: String? = null
        private var amount: Money? = null
        private var processorResponse: CardVerificationProcessorResponse? = null
        private var threeDSecure: JsonElement? = null

        constructor()

        constructor(from: CardVerificationDetails) {
            networkTransactionId = from.networkTransactionId
            date = from.date
            network = from.network
            time = from.time
            amount = from.amount
            processorResponse = from.processorResponse
            threeDSecure = from.threeDSecure
        }

        override fun networkTransactionId(networkTransactionId: String?): Builder = apply {
            this.networkTransactionId = networkTransactionId
        }

        override fun date(date: String?): Builder = apply { this.date = date }

        override fun network(network: CardBrand?): Builder = apply { this.network = network }

        override fun time(time: String?): Builder = apply { this.time = time }

        override fun amount(amount: Money?): Builder = apply { this.amount = amount }

        override fun processorResponse(
            processorResponse: CardVerificationProcessorResponse?
        ): Builder = apply { this.processorResponse = processorResponse }

        override fun threeDSecure(threeDSecure: JsonElement?): Builder = apply {
            this.threeDSecure = threeDSecure
        }

        override fun build(): CardVerificationDetails =
            CardVerificationDetails(
                networkTransactionId = networkTransactionId,
                date = date,
                network = network,
                time = time,
                amount = amount,
                processorResponse = processorResponse,
                threeDSecure = threeDSecure,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CardVerificationDetails &&
                networkTransactionId == other.networkTransactionId &&
                date == other.date &&
                network == other.network &&
                time == other.time &&
                amount == other.amount &&
                processorResponse == other.processorResponse &&
                threeDSecure == other.threeDSecure)

    override fun hashCode(): Int =
        Objects.hash(
            networkTransactionId,
            date,
            network,
            time,
            amount,
            processorResponse,
            threeDSecure,
        )

    override fun toString(): String =
        "CardVerificationDetails{networkTransactionId=$networkTransactionId, date=$date, network=$network, time=$time, amount=$amount, processorResponse=$processorResponse, threeDSecure=$threeDSecure}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<CardVerificationDetails>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
