package com.paypalserversdk.models.enums

import com.paypalserversdk.core.enums.StringEnum
import com.paypalserversdk.core.enums.StringEnumSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Collections
import java.util.Optional
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * NACHA (the regulatory body governing the ACH network) requires that API callers (merchants,
 * partners) obtain the consumer’s explicit authorization before initiating a transaction. To stay
 * compliant, you’ll need to make sure that you retain a compliant authorization for each
 * transaction that you originate to the ACH Network using this API. ACH transactions are
 * categorized (using SEC codes) by how you capture authorization from the Receiver (the person
 * whose bank account is being debited or credited). PayPal supports the following SEC codes. Open:
 * a value this SDK was not generated with reads as an instance whose `known()` is `Known._UNKNOWN`
 * and whose `value` keeps the wire text, and writes back unchanged.
 */
@Serializable(with = StandardEntryClassCode.Serializer::class)
class StandardEntryClassCode private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /**
         * The API caller (merchant/partner) accepts authorization and payment information from a
         * consumer over the telephone.
         */
        TEL,
        /**
         * The API caller (merchant/partner) accepts Debit transactions from a consumer on their
         * website.
         */
        WEB,
        /**
         * Cash concentration and disbursement for corporate debit transaction. Used to disburse or
         * consolidate funds. Entries are usually Optional high-dollar, low-volume, and
         * time-critical. (e.g. intra-company transfers or invoice payments to suppliers).
         */
        CCD,
        /**
         * Prearranged payment and deposit entries. Used for debit payments authorized by a consumer
         * account holder, and usually initiated by a company. These are usually recurring debits
         * (such as insurance premiums).
         */
        PPD,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<StandardEntryClassCode>(
            KNOWN,
            { raw -> StandardEntryClassCode(raw, Known._UNKNOWN) },
        )

    companion object {
        /**
         * The API caller (merchant/partner) accepts authorization and payment information from a
         * consumer over the telephone.
         */
        @JvmField val TEL: StandardEntryClassCode = StandardEntryClassCode("TEL", Known.TEL)

        /**
         * The API caller (merchant/partner) accepts Debit transactions from a consumer on their
         * website.
         */
        @JvmField val WEB: StandardEntryClassCode = StandardEntryClassCode("WEB", Known.WEB)

        /**
         * Cash concentration and disbursement for corporate debit transaction. Used to disburse or
         * consolidate funds. Entries are usually Optional high-dollar, low-volume, and
         * time-critical. (e.g. intra-company transfers or invoice payments to suppliers).
         */
        @JvmField val CCD: StandardEntryClassCode = StandardEntryClassCode("CCD", Known.CCD)

        /**
         * Prearranged payment and deposit entries. Used for debit payments authorized by a consumer
         * account holder, and usually initiated by a company. These are usually recurring debits
         * (such as insurance premiums).
         */
        @JvmField val PPD: StandardEntryClassCode = StandardEntryClassCode("PPD", Known.PPD)

        private val KNOWN: Map<String, StandardEntryClassCode> =
            listOf(TEL, WEB, CCD, PPD).associateByTo(LinkedHashMap()) { constant -> constant.value }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<StandardEntryClassCode> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<StandardEntryClassCode> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
