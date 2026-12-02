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
@Serializable(with = Name.Serializer::class)
@KeepGeneratedSerializer
class Name
private constructor(
    /** When the party is a person, the party's given, or first, name. */
    @SerialName("given_name") @get:JvmName("givenName") val givenName: String? = null,
    /**
     * When the party is a person, the party's surname or family name. Also known as the last name.
     * Required when the party is a person. Use also to store multiple surnames including the
     * matronymic, or mother's, surname.
     */
    @SerialName("surname") @get:JvmName("surname") val surname: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun givenName(givenName: String?): FinalStage

        fun surname(surname: String?): FinalStage

        fun build(): Name
    }

    private class Builder : FinalStage {
        private var givenName: String? = null
        private var surname: String? = null

        constructor()

        constructor(from: Name) {
            givenName = from.givenName
            surname = from.surname
        }

        override fun givenName(givenName: String?): Builder = apply { this.givenName = givenName }

        override fun surname(surname: String?): Builder = apply { this.surname = surname }

        override fun build(): Name = Name(givenName = givenName, surname = surname)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is Name && givenName == other.givenName && surname == other.surname)

    override fun hashCode(): Int = Objects.hash(givenName, surname)

    override fun toString(): String = "Name{givenName=$givenName, surname=$surname}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<Name>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
