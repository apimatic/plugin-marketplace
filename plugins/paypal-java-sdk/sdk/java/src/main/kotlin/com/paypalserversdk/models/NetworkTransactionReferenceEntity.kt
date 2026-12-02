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

/** Previous network transaction reference including id and network. */
@Serializable(with = NetworkTransactionReferenceEntity.Serializer::class)
@KeepGeneratedSerializer
class NetworkTransactionReferenceEntity
private constructor(
    /**
     * Transaction reference id returned by the scheme. For Visa and Amex, this is the "Tran id"
     * field in response. For MasterCard, this is the "BankNet reference id" field in response. For
     * Discover, this is the "NRID" field in response. The pattern we expect for this field from
     * Visa/Amex/CB/Discover is numeric, Mastercard/BNPP is alphanumeric and Paysecure is
     * alphanumeric with special character -.
     */
    @SerialName("id") @get:JvmName("id") val id: String,
    /**
     * The date that the transaction was authorized by the scheme. This field may not be returned
     * for all networks. MasterCard refers to this field as "BankNet reference date.
     */
    @SerialName("date") @get:JvmName("date") val date: String? = null,
    /** The card network or brand. Applies to credit, debit, gift, and payment cards. */
    @SerialName("network") @get:JvmName("network") val network: CardBrand? = null,
    /**
     * The date and time, in
     * [Internet date and time format](https://tools.ietf.org/html/rfc3339#section-5.6). Seconds are
     * required while fractional seconds are optional. Note: The regular expression provides
     * guidance but does not reject all invalid dates.
     */
    @SerialName("time") @get:JvmName("time") val time: String? = null,
) : JsonSerializable {

    interface IdStage {
        fun id(id: String): FinalStage
    }

    interface FinalStage {
        fun id(id: String): FinalStage

        fun date(date: String?): FinalStage

        fun network(network: CardBrand?): FinalStage

        fun time(time: String?): FinalStage

        fun build(): NetworkTransactionReferenceEntity
    }

    private class Builder : IdStage, FinalStage {
        private var id: String? = null
        private var date: String? = null
        private var network: CardBrand? = null
        private var time: String? = null

        constructor()

        constructor(from: NetworkTransactionReferenceEntity) {
            id = from.id
            date = from.date
            network = from.network
            time = from.time
        }

        override fun id(id: String): Builder = apply { this.id = id }

        override fun date(date: String?): Builder = apply { this.date = date }

        override fun network(network: CardBrand?): Builder = apply { this.network = network }

        override fun time(time: String?): Builder = apply { this.time = time }

        override fun build(): NetworkTransactionReferenceEntity =
            NetworkTransactionReferenceEntity(
                id = checkNotNull(id) { "id is required" },
                date = date,
                network = network,
                time = time,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is NetworkTransactionReferenceEntity &&
                id == other.id &&
                date == other.date &&
                network == other.network &&
                time == other.time)

    override fun hashCode(): Int = Objects.hash(id, date, network, time)

    override fun toString(): String =
        "NetworkTransactionReferenceEntity{id=$id, date=$date, network=$network, time=$time}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<NetworkTransactionReferenceEntity>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): IdStage = Builder()
    }
}
