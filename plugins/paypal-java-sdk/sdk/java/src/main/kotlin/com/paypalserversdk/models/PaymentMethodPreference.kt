package com.paypalserversdk.models

import com.paypalserversdk.core.json.DelegatingSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import com.paypalserversdk.models.enums.PayeePaymentMethodPreference
import com.paypalserversdk.models.enums.StandardEntryClassCode
import java.util.Objects
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/** The customer and merchant payment preferences. */
@Serializable(with = PaymentMethodPreference.Serializer::class)
@KeepGeneratedSerializer
class PaymentMethodPreference
private constructor(
    /** The merchant-preferred payment methods. */
    @SerialName("payee_preferred")
    @EncodeDefault
    @get:JvmName("payeePreferred")
    val payeePreferred: PayeePaymentMethodPreference = PayeePaymentMethodPreference.UNRESTRICTED,
    /**
     * NACHA (the regulatory body governing the ACH network) requires that API callers (merchants,
     * partners) obtain the consumer’s explicit authorization before initiating a transaction. To
     * stay compliant, you’ll need to make sure that you retain a compliant authorization for each
     * transaction that you originate to the ACH Network using this API. ACH transactions are
     * categorized (using SEC codes) by how you capture authorization from the Receiver (the person
     * whose bank account is being debited or credited). PayPal supports the following SEC codes.
     */
    @SerialName("standard_entry_class_code")
    @EncodeDefault
    @get:JvmName("standardEntryClassCode")
    val standardEntryClassCode: StandardEntryClassCode = StandardEntryClassCode.WEB,
) : JsonSerializable {

    interface FinalStage {
        fun payeePreferred(payeePreferred: PayeePaymentMethodPreference): FinalStage

        fun standardEntryClassCode(standardEntryClassCode: StandardEntryClassCode): FinalStage

        fun build(): PaymentMethodPreference
    }

    private class Builder : FinalStage {
        private var payeePreferred: PayeePaymentMethodPreference =
            PayeePaymentMethodPreference.UNRESTRICTED
        private var standardEntryClassCode: StandardEntryClassCode = StandardEntryClassCode.WEB

        constructor()

        constructor(from: PaymentMethodPreference) {
            payeePreferred = from.payeePreferred
            standardEntryClassCode = from.standardEntryClassCode
        }

        override fun payeePreferred(payeePreferred: PayeePaymentMethodPreference): Builder = apply {
            this.payeePreferred = payeePreferred
        }

        override fun standardEntryClassCode(
            standardEntryClassCode: StandardEntryClassCode
        ): Builder = apply { this.standardEntryClassCode = standardEntryClassCode }

        override fun build(): PaymentMethodPreference =
            PaymentMethodPreference(
                payeePreferred = payeePreferred,
                standardEntryClassCode = standardEntryClassCode,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is PaymentMethodPreference &&
                payeePreferred == other.payeePreferred &&
                standardEntryClassCode == other.standardEntryClassCode)

    override fun hashCode(): Int = Objects.hash(payeePreferred, standardEntryClassCode)

    override fun toString(): String =
        "PaymentMethodPreference{payeePreferred=$payeePreferred, standardEntryClassCode=$standardEntryClassCode}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<PaymentMethodPreference>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
