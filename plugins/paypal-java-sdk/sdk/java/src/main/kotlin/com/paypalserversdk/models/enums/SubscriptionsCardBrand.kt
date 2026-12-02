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
 * The card network or brand. Applies to credit, debit, gift, and payment cards. Open: a value this
 * SDK was not generated with reads as an instance whose `known()` is `Known._UNKNOWN` and whose
 * `value` keeps the wire text, and writes back unchanged.
 */
@Serializable(with = SubscriptionsCardBrand.Serializer::class)
class SubscriptionsCardBrand private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /** Visa card. */
        VISA,
        /** Mastercard card. */
        MASTERCARD,
        /** Discover card. */
        DISCOVER,
        /** American Express card. */
        AMEX,
        /** Solo debit card. */
        SOLO,
        /** Japan Credit Bureau card. */
        JCB,
        /** Military Star card. */
        STAR,
        /** Delta Airlines card. */
        DELTA,
        /** Switch credit card. */
        SWITCH,
        /** Maestro credit card. */
        MAESTRO,
        /** Carte Bancaire (CB) credit card. */
        CB_NATIONALE,
        /** Configoga credit card. */
        CONFIGOGA,
        /** Confidis credit card. */
        CONFIDIS,
        /** Visa Electron credit card. */
        ELECTRON,
        /** Cetelem credit card. */
        CETELEM,
        /** China union pay credit card. */
        CHINA_UNION_PAY,
        /**
         * The Diners Club International banking and payment services capability network owned by
         * Discover Financial Services (DFS), one of the most recognized brands in US financial
         * services.
         */
        DINERS,
        /** The Brazilian Elo card payment network. */
        ELO,
        /** The Hiper - Ingenico ePayment network. */
        HIPER,
        /** The Brazilian Hipercard payment network that's widely accepted in the retail market. */
        HIPERCARD,
        /** The RuPay payment network. */
        RUPAY,
        /** The GE Credit Union 3Point card payment network. */
        GE,
        /** The Synchrony Financial (SYF) payment network. */
        SYNCHRONY,
        /** The Electronic Fund Transfer At Point of Sale(EFTPOS) Debit card payment network. */
        EFTPOS,
        /** UNKNOWN payment network. */
        UNKNOWN,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<SubscriptionsCardBrand>(
            KNOWN,
            { raw -> SubscriptionsCardBrand(raw, Known._UNKNOWN) },
        )

    companion object {
        /** Visa card. */
        @JvmField val VISA: SubscriptionsCardBrand = SubscriptionsCardBrand("VISA", Known.VISA)

        /** Mastercard card. */
        @JvmField
        val MASTERCARD: SubscriptionsCardBrand =
            SubscriptionsCardBrand("MASTERCARD", Known.MASTERCARD)

        /** Discover card. */
        @JvmField
        val DISCOVER: SubscriptionsCardBrand = SubscriptionsCardBrand("DISCOVER", Known.DISCOVER)

        /** American Express card. */
        @JvmField val AMEX: SubscriptionsCardBrand = SubscriptionsCardBrand("AMEX", Known.AMEX)

        /** Solo debit card. */
        @JvmField val SOLO: SubscriptionsCardBrand = SubscriptionsCardBrand("SOLO", Known.SOLO)

        /** Japan Credit Bureau card. */
        @JvmField val JCB: SubscriptionsCardBrand = SubscriptionsCardBrand("JCB", Known.JCB)

        /** Military Star card. */
        @JvmField val STAR: SubscriptionsCardBrand = SubscriptionsCardBrand("STAR", Known.STAR)

        /** Delta Airlines card. */
        @JvmField val DELTA: SubscriptionsCardBrand = SubscriptionsCardBrand("DELTA", Known.DELTA)

        /** Switch credit card. */
        @JvmField
        val SWITCH: SubscriptionsCardBrand = SubscriptionsCardBrand("SWITCH", Known.SWITCH)

        /** Maestro credit card. */
        @JvmField
        val MAESTRO: SubscriptionsCardBrand = SubscriptionsCardBrand("MAESTRO", Known.MAESTRO)

        /** Carte Bancaire (CB) credit card. */
        @JvmField
        val CB_NATIONALE: SubscriptionsCardBrand =
            SubscriptionsCardBrand("CB_NATIONALE", Known.CB_NATIONALE)

        /** Configoga credit card. */
        @JvmField
        val CONFIGOGA: SubscriptionsCardBrand = SubscriptionsCardBrand("CONFIGOGA", Known.CONFIGOGA)

        /** Confidis credit card. */
        @JvmField
        val CONFIDIS: SubscriptionsCardBrand = SubscriptionsCardBrand("CONFIDIS", Known.CONFIDIS)

        /** Visa Electron credit card. */
        @JvmField
        val ELECTRON: SubscriptionsCardBrand = SubscriptionsCardBrand("ELECTRON", Known.ELECTRON)

        /** Cetelem credit card. */
        @JvmField
        val CETELEM: SubscriptionsCardBrand = SubscriptionsCardBrand("CETELEM", Known.CETELEM)

        /** China union pay credit card. */
        @JvmField
        val CHINA_UNION_PAY: SubscriptionsCardBrand =
            SubscriptionsCardBrand("CHINA_UNION_PAY", Known.CHINA_UNION_PAY)

        /**
         * The Diners Club International banking and payment services capability network owned by
         * Discover Financial Services (DFS), one of the most recognized brands in US financial
         * services.
         */
        @JvmField
        val DINERS: SubscriptionsCardBrand = SubscriptionsCardBrand("DINERS", Known.DINERS)

        /** The Brazilian Elo card payment network. */
        @JvmField val ELO: SubscriptionsCardBrand = SubscriptionsCardBrand("ELO", Known.ELO)

        /** The Hiper - Ingenico ePayment network. */
        @JvmField val HIPER: SubscriptionsCardBrand = SubscriptionsCardBrand("HIPER", Known.HIPER)

        /** The Brazilian Hipercard payment network that's widely accepted in the retail market. */
        @JvmField
        val HIPERCARD: SubscriptionsCardBrand = SubscriptionsCardBrand("HIPERCARD", Known.HIPERCARD)

        /** The RuPay payment network. */
        @JvmField val RUPAY: SubscriptionsCardBrand = SubscriptionsCardBrand("RUPAY", Known.RUPAY)

        /** The GE Credit Union 3Point card payment network. */
        @JvmField val GE: SubscriptionsCardBrand = SubscriptionsCardBrand("GE", Known.GE)

        /** The Synchrony Financial (SYF) payment network. */
        @JvmField
        val SYNCHRONY: SubscriptionsCardBrand = SubscriptionsCardBrand("SYNCHRONY", Known.SYNCHRONY)

        /** The Electronic Fund Transfer At Point of Sale(EFTPOS) Debit card payment network. */
        @JvmField
        val EFTPOS: SubscriptionsCardBrand = SubscriptionsCardBrand("EFTPOS", Known.EFTPOS)

        /** UNKNOWN payment network. */
        @JvmField
        val UNKNOWN: SubscriptionsCardBrand = SubscriptionsCardBrand("UNKNOWN", Known.UNKNOWN)

        private val KNOWN: Map<String, SubscriptionsCardBrand> =
            listOf(
                    VISA,
                    MASTERCARD,
                    DISCOVER,
                    AMEX,
                    SOLO,
                    JCB,
                    STAR,
                    DELTA,
                    SWITCH,
                    MAESTRO,
                    CB_NATIONALE,
                    CONFIGOGA,
                    CONFIDIS,
                    ELECTRON,
                    CETELEM,
                    CHINA_UNION_PAY,
                    DINERS,
                    ELO,
                    HIPER,
                    HIPERCARD,
                    RUPAY,
                    GE,
                    SYNCHRONY,
                    EFTPOS,
                    UNKNOWN,
                )
                .associateByTo(LinkedHashMap()) { constant -> constant.value }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<SubscriptionsCardBrand> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<SubscriptionsCardBrand> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
