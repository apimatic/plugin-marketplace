package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The name of the party. */
@Serializable(with = SubscriptionPayerName.Serializer::class)
@KeepGeneratedSerializer
class SubscriptionPayerName
private constructor(
    /** The prefix, or title, to the party's name. */
    @SerialName("prefix") @get:JvmName("prefix") val prefix: String? = null,
    /** When the party is a person, the party's given, or first, name. */
    @SerialName("given_name") @get:JvmName("givenName") val givenName: String? = null,
    /**
     * When the party is a person, the party's surname or family name. Also known as the last name.
     * Required when the party is a person. Use also to store multiple surnames including the
     * matronymic, or mother's, surname.
     */
    @SerialName("surname") @get:JvmName("surname") val surname: String? = null,
    /**
     * When the party is a person, the party's middle name. Use also to store multiple middle names
     * including the patronymic, or father's, middle name.
     */
    @SerialName("middle_name") @get:JvmName("middleName") val middleName: String? = null,
    /** The suffix for the party's name. */
    @SerialName("suffix") @get:JvmName("suffix") val suffix: String? = null,
    /** When the party is a person, the party's full name. */
    @SerialName("full_name") @get:JvmName("fullName") val fullName: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun prefix(prefix: String?): FinalStage

        fun givenName(givenName: String?): FinalStage

        fun surname(surname: String?): FinalStage

        fun middleName(middleName: String?): FinalStage

        fun suffix(suffix: String?): FinalStage

        fun fullName(fullName: String?): FinalStage

        fun build(): SubscriptionPayerName
    }

    private class Builder : FinalStage {
        private var prefix: String? = null
        private var givenName: String? = null
        private var surname: String? = null
        private var middleName: String? = null
        private var suffix: String? = null
        private var fullName: String? = null

        constructor()

        constructor(from: SubscriptionPayerName) {
            prefix = from.prefix
            givenName = from.givenName
            surname = from.surname
            middleName = from.middleName
            suffix = from.suffix
            fullName = from.fullName
        }

        override fun prefix(prefix: String?): Builder = apply { this.prefix = prefix }

        override fun givenName(givenName: String?): Builder = apply { this.givenName = givenName }

        override fun surname(surname: String?): Builder = apply { this.surname = surname }

        override fun middleName(middleName: String?): Builder = apply {
            this.middleName = middleName
        }

        override fun suffix(suffix: String?): Builder = apply { this.suffix = suffix }

        override fun fullName(fullName: String?): Builder = apply { this.fullName = fullName }

        override fun build(): SubscriptionPayerName =
            SubscriptionPayerName(
                prefix = prefix,
                givenName = givenName,
                surname = surname,
                middleName = middleName,
                suffix = suffix,
                fullName = fullName,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is SubscriptionPayerName &&
                prefix == other.prefix &&
                givenName == other.givenName &&
                surname == other.surname &&
                middleName == other.middleName &&
                suffix == other.suffix &&
                fullName == other.fullName)

    override fun hashCode(): Int =
        Objects.hash(prefix, givenName, surname, middleName, suffix, fullName)

    override fun toString(): String =
        "SubscriptionPayerName{prefix=$prefix, givenName=$givenName, surname=$surname, middleName=$middleName, suffix=$suffix, fullName=$fullName}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<SubscriptionPayerName>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
