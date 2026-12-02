package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.PhoneTypeOrders
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The phone information. */
@Serializable(with = PhoneWithTypeOrders.Serializer::class)
@KeepGeneratedSerializer
class PhoneWithTypeOrders
private constructor(
    /** The phone type. */
    @SerialName("phone_type") @get:JvmName("phoneType") val phoneType: PhoneTypeOrders? = null,
    /**
     * The phone number in its canonical international
     * [E.164 numbering plan format](https://www.itu.int/rec/T-REC-E.164/en).
     */
    @SerialName("phone_number") @get:JvmName("phoneNumber") val phoneNumber: PhoneNumberOrders,
) : JsonSerializable {

    interface PhoneNumberStage {
        fun phoneNumber(phoneNumber: PhoneNumberOrders): FinalStage
    }

    interface FinalStage {
        fun phoneType(phoneType: PhoneTypeOrders?): FinalStage

        fun phoneNumber(phoneNumber: PhoneNumberOrders): FinalStage

        fun build(): PhoneWithTypeOrders
    }

    private class Builder : PhoneNumberStage, FinalStage {
        private var phoneType: PhoneTypeOrders? = null
        private var phoneNumber: PhoneNumberOrders? = null

        constructor()

        constructor(from: PhoneWithTypeOrders) {
            phoneType = from.phoneType
            phoneNumber = from.phoneNumber
        }

        override fun phoneType(phoneType: PhoneTypeOrders?): Builder = apply {
            this.phoneType = phoneType
        }

        override fun phoneNumber(phoneNumber: PhoneNumberOrders): Builder = apply {
            this.phoneNumber = phoneNumber
        }

        override fun build(): PhoneWithTypeOrders =
            PhoneWithTypeOrders(
                phoneType = phoneType,
                phoneNumber = checkNotNull(phoneNumber) { "phoneNumber is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is PhoneWithTypeOrders &&
                phoneType == other.phoneType &&
                phoneNumber == other.phoneNumber)

    override fun hashCode(): Int = Objects.hash(phoneType, phoneNumber)

    override fun toString(): String =
        "PhoneWithTypeOrders{phoneType=$phoneType, phoneNumber=$phoneNumber}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<PhoneWithTypeOrders>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): PhoneNumberStage = Builder()
    }
}
