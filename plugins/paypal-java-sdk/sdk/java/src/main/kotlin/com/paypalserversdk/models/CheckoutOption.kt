package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** A checkout option as a name-and-value pair. */
@Serializable(with = CheckoutOption.Serializer::class)
@KeepGeneratedSerializer
class CheckoutOption
private constructor(
    /** The checkout option name, such as `color` or `texture`. */
    @SerialName("checkout_option_name")
    @get:JvmName("checkoutOptionName")
    val checkoutOptionName: String? = null,
    /**
     * The checkout option value. For example, the checkout option `color` might be `blue` or `red`
     * while the checkout option `texture` might be `smooth` or `rippled`.
     */
    @SerialName("checkout_option_value")
    @get:JvmName("checkoutOptionValue")
    val checkoutOptionValue: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun checkoutOptionName(checkoutOptionName: String?): FinalStage

        fun checkoutOptionValue(checkoutOptionValue: String?): FinalStage

        fun build(): CheckoutOption
    }

    private class Builder : FinalStage {
        private var checkoutOptionName: String? = null
        private var checkoutOptionValue: String? = null

        constructor()

        constructor(from: CheckoutOption) {
            checkoutOptionName = from.checkoutOptionName
            checkoutOptionValue = from.checkoutOptionValue
        }

        override fun checkoutOptionName(checkoutOptionName: String?): Builder = apply {
            this.checkoutOptionName = checkoutOptionName
        }

        override fun checkoutOptionValue(checkoutOptionValue: String?): Builder = apply {
            this.checkoutOptionValue = checkoutOptionValue
        }

        override fun build(): CheckoutOption =
            CheckoutOption(
                checkoutOptionName = checkoutOptionName,
                checkoutOptionValue = checkoutOptionValue,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CheckoutOption &&
                checkoutOptionName == other.checkoutOptionName &&
                checkoutOptionValue == other.checkoutOptionValue)

    override fun hashCode(): Int = Objects.hash(checkoutOptionName, checkoutOptionValue)

    override fun toString(): String =
        "CheckoutOption{checkoutOptionName=$checkoutOptionName, checkoutOptionValue=$checkoutOptionValue}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<CheckoutOption>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
