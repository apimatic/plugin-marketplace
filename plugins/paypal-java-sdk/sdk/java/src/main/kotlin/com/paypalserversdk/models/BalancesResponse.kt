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

/** The balances response information. */
@Serializable(with = BalancesResponse.Serializer::class)
@KeepGeneratedSerializer
class BalancesResponse
private constructor(
    /** An array of balance detail objects. */
    @SerialName("balances") @get:JvmName("balances") val balances: List<BalanceInformation>? = null,
    /**
     * The PayPal payer ID, which is a masked version of the PayPal account number intended for use
     * with third parties. The account number is reversibly encrypted and a proprietary variant of
     * Base32 is used to encode the result.
     */
    @SerialName("account_id") @get:JvmName("accountId") val accountId: String? = null,
    /**
     * The date and time, in
     * [Internet date and time format](https://tools.ietf.org/html/rfc3339#section-5.6). Seconds are
     * required while fractional seconds are optional. Note: The regular expression provides
     * guidance but does not reject all invalid dates.
     */
    @SerialName("as_of_time") @get:JvmName("asOfTime") val asOfTime: String? = null,
    /**
     * The date and time, in
     * [Internet date and time format](https://tools.ietf.org/html/rfc3339#section-5.6). Seconds are
     * required while fractional seconds are optional. Note: The regular expression provides
     * guidance but does not reject all invalid dates.
     */
    @SerialName("last_refresh_time")
    @get:JvmName("lastRefreshTime")
    val lastRefreshTime: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun balances(balances: List<BalanceInformation>?): FinalStage

        fun accountId(accountId: String?): FinalStage

        fun asOfTime(asOfTime: String?): FinalStage

        fun lastRefreshTime(lastRefreshTime: String?): FinalStage

        fun build(): BalancesResponse
    }

    private class Builder : FinalStage {
        private var balances: List<BalanceInformation>? = null
        private var accountId: String? = null
        private var asOfTime: String? = null
        private var lastRefreshTime: String? = null

        constructor()

        constructor(from: BalancesResponse) {
            balances = from.balances
            accountId = from.accountId
            asOfTime = from.asOfTime
            lastRefreshTime = from.lastRefreshTime
        }

        override fun balances(balances: List<BalanceInformation>?): Builder = apply {
            this.balances = balances
        }

        override fun accountId(accountId: String?): Builder = apply { this.accountId = accountId }

        override fun asOfTime(asOfTime: String?): Builder = apply { this.asOfTime = asOfTime }

        override fun lastRefreshTime(lastRefreshTime: String?): Builder = apply {
            this.lastRefreshTime = lastRefreshTime
        }

        override fun build(): BalancesResponse =
            BalancesResponse(
                balances =
                    balances?.let { items -> Collections.unmodifiableList(ArrayList(items)) },
                accountId = accountId,
                asOfTime = asOfTime,
                lastRefreshTime = lastRefreshTime,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is BalancesResponse &&
                balances == other.balances &&
                accountId == other.accountId &&
                asOfTime == other.asOfTime &&
                lastRefreshTime == other.lastRefreshTime)

    override fun hashCode(): Int = Objects.hash(balances, accountId, asOfTime, lastRefreshTime)

    override fun toString(): String =
        "BalancesResponse{balances=$balances, accountId=$accountId, asOfTime=$asOfTime, lastRefreshTime=$lastRefreshTime}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    /**
     * Decoding goes through the builder, so a model read from the wire carries the same
     * unmodifiable snapshots.
     */
    internal object Serializer :
        DelegatingSerializer<BalancesResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
