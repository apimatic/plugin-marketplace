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
 * The phone number in its canonical international
 * [E.164 numbering plan format](https://www.itu.int/rec/T-REC-E.164/en).
 */
@Serializable(with = PhoneNumberOrders.Serializer::class)
@KeepGeneratedSerializer
class PhoneNumberOrders
private constructor(
    /**
     * The national number, in its canonical international
     * [E.164 numbering plan format](https://www.itu.int/rec/T-REC-E.164/en). The combined length of
     * the country calling code (CC) and the national number must not be greater than 15 digits. The
     * national number consists of a national destination code (NDC) and subscriber number (SN).
     */
    @SerialName("national_number") @get:JvmName("nationalNumber") val nationalNumber: String
) : JsonSerializable {

    interface NationalNumberStage {
        fun nationalNumber(nationalNumber: String): FinalStage
    }

    interface FinalStage {
        fun nationalNumber(nationalNumber: String): FinalStage

        fun build(): PhoneNumberOrders
    }

    private class Builder : NationalNumberStage, FinalStage {
        private var nationalNumber: String? = null

        constructor()

        constructor(from: PhoneNumberOrders) {
            nationalNumber = from.nationalNumber
        }

        override fun nationalNumber(nationalNumber: String): Builder = apply {
            this.nationalNumber = nationalNumber
        }

        override fun build(): PhoneNumberOrders =
            PhoneNumberOrders(
                nationalNumber = checkNotNull(nationalNumber) { "nationalNumber is required" }
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other || (other is PhoneNumberOrders && nationalNumber == other.nationalNumber)

    override fun hashCode(): Int = Objects.hash(nationalNumber)

    override fun toString(): String = "PhoneNumberOrders{nationalNumber=$nationalNumber}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<PhoneNumberOrders>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): NationalNumberStage = Builder()
    }
}
