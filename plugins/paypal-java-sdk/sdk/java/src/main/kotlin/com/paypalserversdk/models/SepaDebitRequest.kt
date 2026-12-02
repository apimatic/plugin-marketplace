package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** An API resource denoting a request to securely store a SEPA Debit. */
@Serializable(with = SepaDebitRequest.Serializer::class)
@KeepGeneratedSerializer
class SepaDebitRequest
private constructor(
    /** Customizes the payer experience during the approval process for the SEPA Debit payment. */
    @SerialName("experience_context")
    @get:JvmName("experienceContext")
    val experienceContext: SepaDebitExperienceContext? = null
) : JsonSerializable {

    interface FinalStage {
        fun experienceContext(experienceContext: SepaDebitExperienceContext?): FinalStage

        fun build(): SepaDebitRequest
    }

    private class Builder : FinalStage {
        private var experienceContext: SepaDebitExperienceContext? = null

        constructor()

        constructor(from: SepaDebitRequest) {
            experienceContext = from.experienceContext
        }

        override fun experienceContext(experienceContext: SepaDebitExperienceContext?): Builder =
            apply {
                this.experienceContext = experienceContext
            }

        override fun build(): SepaDebitRequest =
            SepaDebitRequest(experienceContext = experienceContext)
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is SepaDebitRequest && experienceContext == other.experienceContext)

    override fun hashCode(): Int = Objects.hash(experienceContext)

    override fun toString(): String = "SepaDebitRequest{experienceContext=$experienceContext}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<SepaDebitRequest>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
