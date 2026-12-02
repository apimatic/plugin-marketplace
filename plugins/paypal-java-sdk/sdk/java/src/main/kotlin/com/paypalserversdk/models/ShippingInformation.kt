package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Objects
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The shipping information. */
@Serializable(with = ShippingInformation.Serializer::class)
@KeepGeneratedSerializer
class ShippingInformation
private constructor(
    /** The recipient's name. */
    @SerialName("name") @get:JvmName("name") val name: String? = null,
    /** The shipping method that is associated with this order. */
    @SerialName("method") @get:JvmName("method") val method: String? = null,
    /**
     * A simple postal address with coarse-grained fields. Do not use for an international address.
     * Use for backward compatibility only. Does not contain phone.
     */
    @SerialName("address")
    @get:JvmName("address")
    val address: SimplePostalAddressCoarseGrained? = null,
    /**
     * A simple postal address with coarse-grained fields. Do not use for an international address.
     * Use for backward compatibility only. Does not contain phone.
     */
    @SerialName("secondary_shipping_address")
    @get:JvmName("secondaryShippingAddress")
    val secondaryShippingAddress: SimplePostalAddressCoarseGrained? = null,
) : JsonSerializable {

    interface FinalStage {
        fun name(name: String?): FinalStage

        fun method(method: String?): FinalStage

        fun address(address: SimplePostalAddressCoarseGrained?): FinalStage

        fun secondaryShippingAddress(
            secondaryShippingAddress: SimplePostalAddressCoarseGrained?
        ): FinalStage

        fun build(): ShippingInformation
    }

    private class Builder : FinalStage {
        private var name: String? = null
        private var method: String? = null
        private var address: SimplePostalAddressCoarseGrained? = null
        private var secondaryShippingAddress: SimplePostalAddressCoarseGrained? = null

        constructor()

        constructor(from: ShippingInformation) {
            name = from.name
            method = from.method
            address = from.address
            secondaryShippingAddress = from.secondaryShippingAddress
        }

        override fun name(name: String?): Builder = apply { this.name = name }

        override fun method(method: String?): Builder = apply { this.method = method }

        override fun address(address: SimplePostalAddressCoarseGrained?): Builder = apply {
            this.address = address
        }

        override fun secondaryShippingAddress(
            secondaryShippingAddress: SimplePostalAddressCoarseGrained?
        ): Builder = apply { this.secondaryShippingAddress = secondaryShippingAddress }

        override fun build(): ShippingInformation =
            ShippingInformation(
                name = name,
                method = method,
                address = address,
                secondaryShippingAddress = secondaryShippingAddress,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ShippingInformation &&
                name == other.name &&
                method == other.method &&
                address == other.address &&
                secondaryShippingAddress == other.secondaryShippingAddress)

    override fun hashCode(): Int = Objects.hash(name, method, address, secondaryShippingAddress)

    override fun toString(): String =
        "ShippingInformation{name=$name, method=$method, address=$address, secondaryShippingAddress=$secondaryShippingAddress}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<ShippingInformation>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
