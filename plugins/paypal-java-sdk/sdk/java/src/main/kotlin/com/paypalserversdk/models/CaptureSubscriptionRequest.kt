package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The charge amount from the subscriber. */
@Serializable(with = CaptureSubscriptionRequest.Serializer::class)
@KeepGeneratedSerializer
class CaptureSubscriptionRequest
private constructor(
    /** The reason or note for the subscription charge. */
    @SerialName("note") @get:JvmName("note") val note: String,
    /** The currency and amount for a financial transaction, such as a balance or payment due. */
    @SerialName("amount") @get:JvmName("amount") val amount: Money,
) : JsonSerializable {

    /** The type of capture. */
    @SerialName("capture_type")
    @EncodeDefault
    @get:JvmName("captureType")
    val captureType: String = "OUTSTANDING_BALANCE"

    interface NoteStage {
        fun note(note: String): AmountStage
    }

    interface AmountStage {
        fun amount(amount: Money): FinalStage
    }

    interface FinalStage {
        fun note(note: String): FinalStage

        fun amount(amount: Money): FinalStage

        fun build(): CaptureSubscriptionRequest
    }

    private class Builder : NoteStage, AmountStage, FinalStage {
        private var note: String? = null
        private var amount: Money? = null

        constructor()

        constructor(from: CaptureSubscriptionRequest) {
            note = from.note
            amount = from.amount
        }

        override fun note(note: String): Builder = apply { this.note = note }

        override fun amount(amount: Money): Builder = apply { this.amount = amount }

        override fun build(): CaptureSubscriptionRequest =
            CaptureSubscriptionRequest(
                note = checkNotNull(note) { "note is required" },
                amount = checkNotNull(amount) { "amount is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CaptureSubscriptionRequest && note == other.note && amount == other.amount)

    override fun hashCode(): Int = Objects.hash(note, amount)

    override fun toString(): String =
        "CaptureSubscriptionRequest{note=$note, captureType=$captureType, amount=$amount}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<CaptureSubscriptionRequest>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): NoteStage = Builder()
    }
}
