package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** A Resource representing a request to vault a Bank used for ACH Debit. */
@Serializable(with = BankRequest.Serializer::class)
@KeepGeneratedSerializer
class BankRequest
private constructor(
    /** A Resource representing a request to vault a ACH Debit. */
    @SerialName("ach_debit") @get:JvmName("achDebit") val achDebit: JsonElement? = null,
    /** An API resource denoting a request to securely store a SEPA Debit. */
    @SerialName("sepa_debit") @get:JvmName("sepaDebit") val sepaDebit: SepaDebitRequest? = null,
) : JsonSerializable {

    interface FinalStage {
        fun achDebit(achDebit: JsonElement?): FinalStage

        fun sepaDebit(sepaDebit: SepaDebitRequest?): FinalStage

        fun build(): BankRequest
    }

    private class Builder : FinalStage {
        private var achDebit: JsonElement? = null
        private var sepaDebit: SepaDebitRequest? = null

        constructor()

        constructor(from: BankRequest) {
            achDebit = from.achDebit
            sepaDebit = from.sepaDebit
        }

        override fun achDebit(achDebit: JsonElement?): Builder = apply { this.achDebit = achDebit }

        override fun sepaDebit(sepaDebit: SepaDebitRequest?): Builder = apply {
            this.sepaDebit = sepaDebit
        }

        override fun build(): BankRequest = BankRequest(achDebit = achDebit, sepaDebit = sepaDebit)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is BankRequest && achDebit == other.achDebit && sepaDebit == other.sepaDebit)

    override fun hashCode(): Int = Objects.hash(achDebit, sepaDebit)

    override fun toString(): String = "BankRequest{achDebit=$achDebit, sepaDebit=$sepaDebit}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<BankRequest>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
