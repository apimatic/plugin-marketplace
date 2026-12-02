package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.PhoneType
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The phone information. */
@Serializable(with = PhoneWithType.Serializer::class)
@KeepGeneratedSerializer
class PhoneWithType
private constructor(
    /** The phone type. */
    @SerialName("phone_type") @get:JvmName("phoneType") val phoneType: PhoneType? = null,
    /**
     * The phone number, in its canonical international
     * [E.164 numbering plan format](https://www.itu.int/rec/T-REC-E.164/en).
     */
    @SerialName("phone_number") @get:JvmName("phoneNumber") val phoneNumber: PhoneNumber,
) : JsonSerializable {

    interface PhoneNumberStage {
        fun phoneNumber(phoneNumber: PhoneNumber): FinalStage
    }

    interface FinalStage {
        fun phoneType(phoneType: PhoneType?): FinalStage

        fun phoneNumber(phoneNumber: PhoneNumber): FinalStage

        fun build(): PhoneWithType
    }

    private class Builder : PhoneNumberStage, FinalStage {
        private var phoneType: PhoneType? = null
        private var phoneNumber: PhoneNumber? = null

        constructor()

        constructor(from: PhoneWithType) {
            phoneType = from.phoneType
            phoneNumber = from.phoneNumber
        }

        override fun phoneType(phoneType: PhoneType?): Builder = apply {
            this.phoneType = phoneType
        }

        override fun phoneNumber(phoneNumber: PhoneNumber): Builder = apply {
            this.phoneNumber = phoneNumber
        }

        override fun build(): PhoneWithType =
            PhoneWithType(
                phoneType = phoneType,
                phoneNumber = checkNotNull(phoneNumber) { "phoneNumber is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is PhoneWithType &&
                phoneType == other.phoneType &&
                phoneNumber == other.phoneNumber)

    override fun hashCode(): Int = Objects.hash(phoneType, phoneNumber)

    override fun toString(): String =
        "PhoneWithType{phoneType=$phoneType, phoneNumber=$phoneNumber}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<PhoneWithType>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): PhoneNumberStage = Builder()
    }
}
