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
@Serializable(with = PhoneNumberWithCountryCodeOrders.Serializer::class)
@KeepGeneratedSerializer
class PhoneNumberWithCountryCodeOrders
private constructor(
    /**
     * The country calling code (CC), in its canonical international
     * [E.164 numbering plan format](https://www.itu.int/rec/T-REC-E.164/en). The combined length of
     * the CC and the national number must not be greater than 15 digits. The national number
     * consists of a national destination code (NDC) and subscriber number (SN).
     */
    @SerialName("country_code") @get:JvmName("countryCode") val countryCode: String,
    /**
     * The national number, in its canonical international
     * [E.164 numbering plan format](https://www.itu.int/rec/T-REC-E.164/en). The combined length of
     * the country calling code (CC) and the national number must not be greater than 15 digits. The
     * national number consists of a national destination code (NDC) and subscriber number (SN).
     */
    @SerialName("national_number") @get:JvmName("nationalNumber") val nationalNumber: String,
) : JsonSerializable {

    interface CountryCodeStage {
        fun countryCode(countryCode: String): NationalNumberStage
    }

    interface NationalNumberStage {
        fun nationalNumber(nationalNumber: String): FinalStage
    }

    interface FinalStage {
        fun countryCode(countryCode: String): FinalStage

        fun nationalNumber(nationalNumber: String): FinalStage

        fun build(): PhoneNumberWithCountryCodeOrders
    }

    private class Builder : CountryCodeStage, NationalNumberStage, FinalStage {
        private var countryCode: String? = null
        private var nationalNumber: String? = null

        constructor()

        constructor(from: PhoneNumberWithCountryCodeOrders) {
            countryCode = from.countryCode
            nationalNumber = from.nationalNumber
        }

        override fun countryCode(countryCode: String): Builder = apply {
            this.countryCode = countryCode
        }

        override fun nationalNumber(nationalNumber: String): Builder = apply {
            this.nationalNumber = nationalNumber
        }

        override fun build(): PhoneNumberWithCountryCodeOrders =
            PhoneNumberWithCountryCodeOrders(
                countryCode = checkNotNull(countryCode) { "countryCode is required" },
                nationalNumber = checkNotNull(nationalNumber) { "nationalNumber is required" },
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is PhoneNumberWithCountryCodeOrders &&
                countryCode == other.countryCode &&
                nationalNumber == other.nationalNumber)

    override fun hashCode(): Int = Objects.hash(countryCode, nationalNumber)

    override fun toString(): String =
        "PhoneNumberWithCountryCodeOrders{countryCode=$countryCode, nationalNumber=$nationalNumber}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<PhoneNumberWithCountryCodeOrders>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): CountryCodeStage = Builder()
    }
}
