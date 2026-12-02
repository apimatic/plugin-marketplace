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

/** Reference values used by the card network to identify a transaction. */
@Serializable(with = NetworkTransaction.Serializer::class)
@KeepGeneratedSerializer
class NetworkTransaction
private constructor(
    /**
     * Transaction reference id returned by the scheme. For Visa and Amex, this is the "Tran id"
     * field in response. For MasterCard, this is the "BankNet reference id" field in response. For
     * Discover, this is the "NRID" field in response. The pattern we expect for this field from
     * Visa/Amex/CB/Discover is numeric, Mastercard/BNPP is alphanumeric and Paysecure is
     * alphanumeric with special character -.
     */
    @SerialName("id") @get:JvmName("id") val id: String? = null,
    /**
     * The date that the transaction was authorized by the scheme. This field may not be returned
     * for all networks. MasterCard refers to this field as "BankNet reference date". For some
     * specific networks, such as MasterCard and Discover, this date field is mandatory when the
     * `previous_network_transaction_reference_id` is passed.
     */
    @SerialName("date") @get:JvmName("date") val date: String? = null,
    /** The card network or brand. Applies to credit, debit, gift, and payment cards. */
    @SerialName("network") @get:JvmName("network") val network: CardBrand? = null,
    /**
     * Reference ID issued for the card transaction. This ID can be used to track the transaction
     * across processors, card brands and issuing banks.
     */
    @SerialName("acquirer_reference_number")
    @get:JvmName("acquirerReferenceNumber")
    val acquirerReferenceNumber: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun id(id: String?): FinalStage

        fun date(date: String?): FinalStage

        fun network(network: CardBrand?): FinalStage

        fun acquirerReferenceNumber(acquirerReferenceNumber: String?): FinalStage

        fun build(): NetworkTransaction
    }

    private class Builder : FinalStage {
        private var id: String? = null
        private var date: String? = null
        private var network: CardBrand? = null
        private var acquirerReferenceNumber: String? = null

        constructor()

        constructor(from: NetworkTransaction) {
            id = from.id
            date = from.date
            network = from.network
            acquirerReferenceNumber = from.acquirerReferenceNumber
        }

        override fun id(id: String?): Builder = apply { this.id = id }

        override fun date(date: String?): Builder = apply { this.date = date }

        override fun network(network: CardBrand?): Builder = apply { this.network = network }

        override fun acquirerReferenceNumber(acquirerReferenceNumber: String?): Builder = apply {
            this.acquirerReferenceNumber = acquirerReferenceNumber
        }

        override fun build(): NetworkTransaction =
            NetworkTransaction(
                id = id,
                date = date,
                network = network,
                acquirerReferenceNumber = acquirerReferenceNumber,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is NetworkTransaction &&
                id == other.id &&
                date == other.date &&
                network == other.network &&
                acquirerReferenceNumber == other.acquirerReferenceNumber)

    override fun hashCode(): Int = Objects.hash(id, date, network, acquirerReferenceNumber)

    override fun toString(): String =
        "NetworkTransaction{id=$id, date=$date, network=$network, acquirerReferenceNumber=$acquirerReferenceNumber}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<NetworkTransaction>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
