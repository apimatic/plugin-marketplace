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
 * Processor response code for the non-PayPal payment processor errors. Open: a value this SDK was
 * not generated with reads as an instance whose `known()` is `Known._UNKNOWN` and whose `value`
 * keeps the wire text, and writes back unchanged.
 */
@Serializable(with = ProcessorResponseCode.Serializer::class)
class ProcessorResponseCode private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /** APPROVED. */
        _0000,
        /** CVV2_FAILURE_POSSIBLE_RETRY_WITH_CVV. */
        _00_N7,
        /** REFERRAL. */
        _0100,
        /** ACCOUNT_NOT_FOUND. */
        _0390,
        /** DO_NOT_HONOR. */
        _0500,
        /** UNAUTHORIZED_TRANSACTION. */
        _0580,
        /** BAD_RESPONSE_REVERSAL_REQUIRED. */
        _0800,
        /** CRYPTOGRAPHIC_FAILURE. */
        _0880,
        /** UNACCEPTABLE_PIN. */
        _0890,
        /** SYSTEM_MALFUNCTION. */
        _0960,
        /** CANCELLED_PAYMENT. */
        _0_R00,
        /** PARTIAL_AUTHORIZATION. */
        _1000,
        /** ISSUER_REJECTED. */
        _10_BR,
        /** INVALID_DATA_FORMAT. */
        _1300,
        /** INVALID_AMOUNT. */
        _1310,
        /** INVALID_TRANSACTION_CARD_ISSUER_ACQUIRER. */
        _1312,
        /** INVALID_CAPTURE_DATE. */
        _1317,
        /** INVALID_CURRENCY_CODE. */
        _1320,
        /** INVALID_ACCOUNT. */
        _1330,
        /** INVALID_ACCOUNT_RECURRING. */
        _1335,
        /** INVALID_TERMINAL. */
        _1340,
        /** INVALID_MERCHANT. */
        _1350,
        /** RESTRICTED_OR_INACTIVE_ACCOUNT. */
        _1352,
        /** BAD_PROCESSING_CODE. */
        _1360,
        /** INVALID_MCC. */
        _1370,
        /** INVALID_EXPIRATION. */
        _1380,
        /** INVALID_CARD_VERIFICATION_VALUE. */
        _1382,
        /** INVALID_LIFE_CYCLE_OF_TRANSACTION. */
        _1384,
        /** INVALID_ORDER. */
        _1390,
        /** TRANSACTION_CANNOT_BE_COMPLETED. */
        _1393,
        /** GENERIC_DECLINE. */
        _5100,
        /** CVV2_FAILURE. */
        _5110,
        /** INSUFFICIENT_FUNDS. */
        _5120,
        /** INVALID_PIN. */
        _5130,
        /** DECLINED_PIN_TRY_EXCEEDED. */
        _5135,
        /** CARD_CLOSED. */
        _5140,
        /** PICKUP_CARD_SPECIAL_CONDITIONS. Try using another card. Do not retry the same card. */
        _5150,
        /** UNAUTHORIZED_USER. */
        _5160,
        /** AVS_FAILURE. */
        _5170,
        /** INVALID_OR_RESTRICTED_CARD. Try using another card. Do not retry the same card. */
        _5180,
        /** SOFT_AVS. */
        _5190,
        /** DUPLICATE_TRANSACTION. */
        _5200,
        /** INVALID_TRANSACTION. */
        _5210,
        /** EXPIRED_CARD. */
        _5400,
        /** INCORRECT_PIN_REENTER. */
        _5500,
        /** DECLINED_SCA_REQUIRED. */
        _5650,
        /** TRANSACTION_NOT_PERMITTED. Outside of scope of accepted business. */
        _5700,
        /** TX_ATTEMPTS_EXCEED_LIMIT. */
        _5710,
        /** REVERSAL_REJECTED. */
        _5800,
        /** INVALID_ISSUE. */
        _5900,
        /** ISSUER_NOT_AVAILABLE_NOT_RETRIABLE. */
        _5910,
        /** ISSUER_NOT_AVAILABLE_RETRIABLE. */
        _5920,
        /** CARD_NOT_ACTIVATED. */
        _5930,
        /** DECLINED_DUE_TO_UPDATED_ACCOUNT. External decline as an updated card has been issued. */
        _5950,
        /** ACCOUNT_NOT_ON_FILE. */
        _6300,
        /** APPROVED_NON_CAPTURE. */
        _7600,
        /** ERROR_3DS. */
        _7700,
        /** AUTHENTICATION_FAILED. */
        _7710,
        /** BIN_ERROR. */
        _7800,
        /** PIN_ERROR. */
        _7900,
        /** PROCESSOR_SYSTEM_ERROR. */
        _8000,
        /** HOST_KEY_ERROR. */
        _8010,
        /** CONFIGURATION_ERROR. */
        _8020,
        /** UNSUPPORTED_OPERATION. */
        _8030,
        /** FATAL_COMMUNICATION_ERROR. */
        _8100,
        /** RETRIABLE_COMMUNICATION_ERROR. */
        _8110,
        /** SYSTEM_UNAVAILABLE. */
        _8220,
        /** DECLINED_PLEASE_RETRY. Retry. */
        _9100,
        /** SUSPECTED_FRAUD. Try using another card. Do not retry the same card. */
        _9500,
        /** SECURITY_VIOLATION. */
        _9510,
        /** LOST_OR_STOLEN. Try using another card. Do not retry the same card. */
        _9520,
        /**
         * HOLD_CALL_CENTER. The merchant must call the number on the back of the card. POS
         * scenario.
         */
        _9530,
        /** REFUSED_CARD. */
        _9540,
        /** UNRECOGNIZED_RESPONSE_CODE. */
        _9600,
        /** CONTINGENCIES_NOT_RESOLVED. */
        PCNR,
        /** CVV_FAILURE. */
        PCVV,
        /** ACCOUNT_CLOSED. A previously open account is now closed */
        PP06,
        /** REATTEMPT_NOT_PERMITTED. */
        PPRN,
        /** BILLING_ADDRESS. */
        PPAD,
        /** ACCOUNT_BLOCKED_BY_ISSUER. */
        PPAB,
        /** AMEX_DISABLED. */
        PPAE,
        /** ADULT_GAMING_UNSUPPORTED. */
        PPAG,
        /** AMOUNT_INCOMPATIBLE. */
        PPAI,
        /** AUTH_RESULT. */
        PPAR,
        /** MCC_CODE. */
        PPAU,
        /** ARC_AVS. */
        PPAV,
        /** AMOUNT_EXCEEDED. */
        PPAX,
        /** BAD_GAMING. */
        PPBG,
        /** ARC_CVV. */
        PPC2,
        /** CE_REGISTRATION_INCOMPLETE. */
        PPCE,
        /** COUNTRY. */
        PPCO,
        /** CREDIT_ERROR. */
        PPCR,
        /** CARD_TYPE_UNSUPPORTED. */
        PPCT,
        /** CURRENCY_USED_INVALID. */
        PPCU,
        /** SECURE_ERROR_3DS. */
        PPD3,
        /** DCC_UNSUPPORTED. */
        PPDC,
        /** DINERS_REJECT. */
        PPDI,
        /** AUTH_MESSAGE. */
        PPDV,
        /** DECLINE_THRESHOLD_BREACH. */
        PPDT,
        /** EXPIRED_FUNDING_INSTRUMENT. */
        PPEF,
        /** EXCEEDS_FREQUENCY_LIMIT. */
        PPEL,
        /** INTERNAL_SYSTEM_ERROR. */
        PPER,
        /** EXPIRY_DATE. */
        PPEX,
        /** FUNDING_SOURCE_ALREADY_EXISTS. */
        PPFE,
        /** INVALID_FUNDING_INSTRUMENT. */
        PPFI,
        /** RESTRICTED_FUNDING_INSTRUMENT. */
        PPFR,
        /** FIELD_VALIDATION_FAILED. */
        PPFV,
        /** GAMING_REFUND_ERROR. */
        PPGR,
        /** H1_ERROR. */
        PPH1,
        /** IDEMPOTENCY_FAILURE. */
        PPIF,
        /** INVALID_INPUT_FAILURE. */
        PPII,
        /** ID_MISMATCH. */
        PPIM,
        /** INVALID_TRACE_ID. */
        PPIT,
        /** LATE_REVERSAL. */
        PPLR,
        /** LARGE_STATUS_CODE. */
        PPLS,
        /** MISSING_BUSINESS_RULE_OR_DATA. */
        PPMB,
        /** BLOCKED_Mastercard. */
        PPMC,
        /** DEPRECATED The PPMD value has been deprecated. */
        PPMD,
        /** NOT_SUPPORTED_NRC. */
        PPNC,
        /** EXCEEDS_NETWORK_FREQUENCY_LIMIT. */
        PPNL,
        /** NO_MID_FOUND. */
        PPNM,
        /** NETWORK_ERROR. */
        PPNT,
        /** NO_PHONE_FOR_DCC_TRANSACTION. */
        PPPH,
        /** INVALID_PRODUCT. */
        PPPI,
        /** INVALID_PAYMENT_METHOD. */
        PPPM,
        /** QUASI_CASH_UNSUPPORTED. */
        PPQC,
        /** UNSUPPORT_REFUND_ON_PENDING_BC. */
        PPRE,
        /** INVALID_PARENT_TRANSACTION_STATUS. */
        PPRF,
        /** MERCHANT_NOT_REGISTERED. */
        PPRR,
        /** BANKAUTH_ROW_MISMATCH. */
        PPS0,
        /** BANKAUTH_ROW_SETTLED. */
        PPS1,
        /** BANKAUTH_ROW_VOIDED. */
        PPS2,
        /** BANKAUTH_EXPIRED. */
        PPS3,
        /** CURRENCY_MISMATCH. */
        PPS4,
        /** CREDITCARD_MISMATCH. */
        PPS5,
        /** AMOUNT_MISMATCH. */
        PPS6,
        /** ARC_SCORE. */
        PPSC,
        /** STATUS_DESCRIPTION. */
        PPSD,
        /** AMEX_DENIED. */
        PPSE,
        /** VERIFICATION_TOKEN_EXPIRED. */
        PPTE,
        /** INVALID_TRACE_REFERENCE. */
        PPTF,
        /** INVALID_TRANSACTION_ID. */
        PPTI,
        /** VERIFICATION_TOKEN_REVOKED. */
        PPTR,
        /** TRANSACTION_TYPE_UNSUPPORTED. */
        PPTT,
        /** INVALID_VERIFICATION_TOKEN. */
        PPTV,
        /** USER_NOT_AUTHORIZED. */
        PPUA,
        /** CURRENCY_CODE_UNSUPPORTED. */
        PPUC,
        /** UNSUPPORT_ENTITY. */
        PPUE,
        /** UNSUPPORT_INSTALLMENT. */
        PPUI,
        /** UNSUPPORT_POS_FLAG. */
        PPUP,
        /** UNSUPPORTED_REVERSAL. */
        PPUR,
        /** VALIDATE_CURRENCY. */
        PPVC,
        /** VALIDATION_ERROR. */
        PPVE,
        /** VIRTUAL_TERMINAL_UNSUPPORTED. */
        PPVT,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<ProcessorResponseCode>(
            KNOWN,
            { raw -> ProcessorResponseCode(raw, Known._UNKNOWN) },
        )

    companion object {
        /** APPROVED. */
        @JvmField val _0000: ProcessorResponseCode = ProcessorResponseCode("0000", Known._0000)

        /** CVV2_FAILURE_POSSIBLE_RETRY_WITH_CVV. */
        @JvmField val _00_N7: ProcessorResponseCode = ProcessorResponseCode("00N7", Known._00_N7)

        /** REFERRAL. */
        @JvmField val _0100: ProcessorResponseCode = ProcessorResponseCode("0100", Known._0100)

        /** ACCOUNT_NOT_FOUND. */
        @JvmField val _0390: ProcessorResponseCode = ProcessorResponseCode("0390", Known._0390)

        /** DO_NOT_HONOR. */
        @JvmField val _0500: ProcessorResponseCode = ProcessorResponseCode("0500", Known._0500)

        /** UNAUTHORIZED_TRANSACTION. */
        @JvmField val _0580: ProcessorResponseCode = ProcessorResponseCode("0580", Known._0580)

        /** BAD_RESPONSE_REVERSAL_REQUIRED. */
        @JvmField val _0800: ProcessorResponseCode = ProcessorResponseCode("0800", Known._0800)

        /** CRYPTOGRAPHIC_FAILURE. */
        @JvmField val _0880: ProcessorResponseCode = ProcessorResponseCode("0880", Known._0880)

        /** UNACCEPTABLE_PIN. */
        @JvmField val _0890: ProcessorResponseCode = ProcessorResponseCode("0890", Known._0890)

        /** SYSTEM_MALFUNCTION. */
        @JvmField val _0960: ProcessorResponseCode = ProcessorResponseCode("0960", Known._0960)

        /** CANCELLED_PAYMENT. */
        @JvmField val _0_R00: ProcessorResponseCode = ProcessorResponseCode("0R00", Known._0_R00)

        /** PARTIAL_AUTHORIZATION. */
        @JvmField val _1000: ProcessorResponseCode = ProcessorResponseCode("1000", Known._1000)

        /** ISSUER_REJECTED. */
        @JvmField val _10_BR: ProcessorResponseCode = ProcessorResponseCode("10BR", Known._10_BR)

        /** INVALID_DATA_FORMAT. */
        @JvmField val _1300: ProcessorResponseCode = ProcessorResponseCode("1300", Known._1300)

        /** INVALID_AMOUNT. */
        @JvmField val _1310: ProcessorResponseCode = ProcessorResponseCode("1310", Known._1310)

        /** INVALID_TRANSACTION_CARD_ISSUER_ACQUIRER. */
        @JvmField val _1312: ProcessorResponseCode = ProcessorResponseCode("1312", Known._1312)

        /** INVALID_CAPTURE_DATE. */
        @JvmField val _1317: ProcessorResponseCode = ProcessorResponseCode("1317", Known._1317)

        /** INVALID_CURRENCY_CODE. */
        @JvmField val _1320: ProcessorResponseCode = ProcessorResponseCode("1320", Known._1320)

        /** INVALID_ACCOUNT. */
        @JvmField val _1330: ProcessorResponseCode = ProcessorResponseCode("1330", Known._1330)

        /** INVALID_ACCOUNT_RECURRING. */
        @JvmField val _1335: ProcessorResponseCode = ProcessorResponseCode("1335", Known._1335)

        /** INVALID_TERMINAL. */
        @JvmField val _1340: ProcessorResponseCode = ProcessorResponseCode("1340", Known._1340)

        /** INVALID_MERCHANT. */
        @JvmField val _1350: ProcessorResponseCode = ProcessorResponseCode("1350", Known._1350)

        /** RESTRICTED_OR_INACTIVE_ACCOUNT. */
        @JvmField val _1352: ProcessorResponseCode = ProcessorResponseCode("1352", Known._1352)

        /** BAD_PROCESSING_CODE. */
        @JvmField val _1360: ProcessorResponseCode = ProcessorResponseCode("1360", Known._1360)

        /** INVALID_MCC. */
        @JvmField val _1370: ProcessorResponseCode = ProcessorResponseCode("1370", Known._1370)

        /** INVALID_EXPIRATION. */
        @JvmField val _1380: ProcessorResponseCode = ProcessorResponseCode("1380", Known._1380)

        /** INVALID_CARD_VERIFICATION_VALUE. */
        @JvmField val _1382: ProcessorResponseCode = ProcessorResponseCode("1382", Known._1382)

        /** INVALID_LIFE_CYCLE_OF_TRANSACTION. */
        @JvmField val _1384: ProcessorResponseCode = ProcessorResponseCode("1384", Known._1384)

        /** INVALID_ORDER. */
        @JvmField val _1390: ProcessorResponseCode = ProcessorResponseCode("1390", Known._1390)

        /** TRANSACTION_CANNOT_BE_COMPLETED. */
        @JvmField val _1393: ProcessorResponseCode = ProcessorResponseCode("1393", Known._1393)

        /** GENERIC_DECLINE. */
        @JvmField val _5100: ProcessorResponseCode = ProcessorResponseCode("5100", Known._5100)

        /** CVV2_FAILURE. */
        @JvmField val _5110: ProcessorResponseCode = ProcessorResponseCode("5110", Known._5110)

        /** INSUFFICIENT_FUNDS. */
        @JvmField val _5120: ProcessorResponseCode = ProcessorResponseCode("5120", Known._5120)

        /** INVALID_PIN. */
        @JvmField val _5130: ProcessorResponseCode = ProcessorResponseCode("5130", Known._5130)

        /** DECLINED_PIN_TRY_EXCEEDED. */
        @JvmField val _5135: ProcessorResponseCode = ProcessorResponseCode("5135", Known._5135)

        /** CARD_CLOSED. */
        @JvmField val _5140: ProcessorResponseCode = ProcessorResponseCode("5140", Known._5140)

        /** PICKUP_CARD_SPECIAL_CONDITIONS. Try using another card. Do not retry the same card. */
        @JvmField val _5150: ProcessorResponseCode = ProcessorResponseCode("5150", Known._5150)

        /** UNAUTHORIZED_USER. */
        @JvmField val _5160: ProcessorResponseCode = ProcessorResponseCode("5160", Known._5160)

        /** AVS_FAILURE. */
        @JvmField val _5170: ProcessorResponseCode = ProcessorResponseCode("5170", Known._5170)

        /** INVALID_OR_RESTRICTED_CARD. Try using another card. Do not retry the same card. */
        @JvmField val _5180: ProcessorResponseCode = ProcessorResponseCode("5180", Known._5180)

        /** SOFT_AVS. */
        @JvmField val _5190: ProcessorResponseCode = ProcessorResponseCode("5190", Known._5190)

        /** DUPLICATE_TRANSACTION. */
        @JvmField val _5200: ProcessorResponseCode = ProcessorResponseCode("5200", Known._5200)

        /** INVALID_TRANSACTION. */
        @JvmField val _5210: ProcessorResponseCode = ProcessorResponseCode("5210", Known._5210)

        /** EXPIRED_CARD. */
        @JvmField val _5400: ProcessorResponseCode = ProcessorResponseCode("5400", Known._5400)

        /** INCORRECT_PIN_REENTER. */
        @JvmField val _5500: ProcessorResponseCode = ProcessorResponseCode("5500", Known._5500)

        /** DECLINED_SCA_REQUIRED. */
        @JvmField val _5650: ProcessorResponseCode = ProcessorResponseCode("5650", Known._5650)

        /** TRANSACTION_NOT_PERMITTED. Outside of scope of accepted business. */
        @JvmField val _5700: ProcessorResponseCode = ProcessorResponseCode("5700", Known._5700)

        /** TX_ATTEMPTS_EXCEED_LIMIT. */
        @JvmField val _5710: ProcessorResponseCode = ProcessorResponseCode("5710", Known._5710)

        /** REVERSAL_REJECTED. */
        @JvmField val _5800: ProcessorResponseCode = ProcessorResponseCode("5800", Known._5800)

        /** INVALID_ISSUE. */
        @JvmField val _5900: ProcessorResponseCode = ProcessorResponseCode("5900", Known._5900)

        /** ISSUER_NOT_AVAILABLE_NOT_RETRIABLE. */
        @JvmField val _5910: ProcessorResponseCode = ProcessorResponseCode("5910", Known._5910)

        /** ISSUER_NOT_AVAILABLE_RETRIABLE. */
        @JvmField val _5920: ProcessorResponseCode = ProcessorResponseCode("5920", Known._5920)

        /** CARD_NOT_ACTIVATED. */
        @JvmField val _5930: ProcessorResponseCode = ProcessorResponseCode("5930", Known._5930)

        /** DECLINED_DUE_TO_UPDATED_ACCOUNT. External decline as an updated card has been issued. */
        @JvmField val _5950: ProcessorResponseCode = ProcessorResponseCode("5950", Known._5950)

        /** ACCOUNT_NOT_ON_FILE. */
        @JvmField val _6300: ProcessorResponseCode = ProcessorResponseCode("6300", Known._6300)

        /** APPROVED_NON_CAPTURE. */
        @JvmField val _7600: ProcessorResponseCode = ProcessorResponseCode("7600", Known._7600)

        /** ERROR_3DS. */
        @JvmField val _7700: ProcessorResponseCode = ProcessorResponseCode("7700", Known._7700)

        /** AUTHENTICATION_FAILED. */
        @JvmField val _7710: ProcessorResponseCode = ProcessorResponseCode("7710", Known._7710)

        /** BIN_ERROR. */
        @JvmField val _7800: ProcessorResponseCode = ProcessorResponseCode("7800", Known._7800)

        /** PIN_ERROR. */
        @JvmField val _7900: ProcessorResponseCode = ProcessorResponseCode("7900", Known._7900)

        /** PROCESSOR_SYSTEM_ERROR. */
        @JvmField val _8000: ProcessorResponseCode = ProcessorResponseCode("8000", Known._8000)

        /** HOST_KEY_ERROR. */
        @JvmField val _8010: ProcessorResponseCode = ProcessorResponseCode("8010", Known._8010)

        /** CONFIGURATION_ERROR. */
        @JvmField val _8020: ProcessorResponseCode = ProcessorResponseCode("8020", Known._8020)

        /** UNSUPPORTED_OPERATION. */
        @JvmField val _8030: ProcessorResponseCode = ProcessorResponseCode("8030", Known._8030)

        /** FATAL_COMMUNICATION_ERROR. */
        @JvmField val _8100: ProcessorResponseCode = ProcessorResponseCode("8100", Known._8100)

        /** RETRIABLE_COMMUNICATION_ERROR. */
        @JvmField val _8110: ProcessorResponseCode = ProcessorResponseCode("8110", Known._8110)

        /** SYSTEM_UNAVAILABLE. */
        @JvmField val _8220: ProcessorResponseCode = ProcessorResponseCode("8220", Known._8220)

        /** DECLINED_PLEASE_RETRY. Retry. */
        @JvmField val _9100: ProcessorResponseCode = ProcessorResponseCode("9100", Known._9100)

        /** SUSPECTED_FRAUD. Try using another card. Do not retry the same card. */
        @JvmField val _9500: ProcessorResponseCode = ProcessorResponseCode("9500", Known._9500)

        /** SECURITY_VIOLATION. */
        @JvmField val _9510: ProcessorResponseCode = ProcessorResponseCode("9510", Known._9510)

        /** LOST_OR_STOLEN. Try using another card. Do not retry the same card. */
        @JvmField val _9520: ProcessorResponseCode = ProcessorResponseCode("9520", Known._9520)

        /**
         * HOLD_CALL_CENTER. The merchant must call the number on the back of the card. POS
         * scenario.
         */
        @JvmField val _9530: ProcessorResponseCode = ProcessorResponseCode("9530", Known._9530)

        /** REFUSED_CARD. */
        @JvmField val _9540: ProcessorResponseCode = ProcessorResponseCode("9540", Known._9540)

        /** UNRECOGNIZED_RESPONSE_CODE. */
        @JvmField val _9600: ProcessorResponseCode = ProcessorResponseCode("9600", Known._9600)

        /** CONTINGENCIES_NOT_RESOLVED. */
        @JvmField val PCNR: ProcessorResponseCode = ProcessorResponseCode("PCNR", Known.PCNR)

        /** CVV_FAILURE. */
        @JvmField val PCVV: ProcessorResponseCode = ProcessorResponseCode("PCVV", Known.PCVV)

        /** ACCOUNT_CLOSED. A previously open account is now closed */
        @JvmField val PP06: ProcessorResponseCode = ProcessorResponseCode("PP06", Known.PP06)

        /** REATTEMPT_NOT_PERMITTED. */
        @JvmField val PPRN: ProcessorResponseCode = ProcessorResponseCode("PPRN", Known.PPRN)

        /** BILLING_ADDRESS. */
        @JvmField val PPAD: ProcessorResponseCode = ProcessorResponseCode("PPAD", Known.PPAD)

        /** ACCOUNT_BLOCKED_BY_ISSUER. */
        @JvmField val PPAB: ProcessorResponseCode = ProcessorResponseCode("PPAB", Known.PPAB)

        /** AMEX_DISABLED. */
        @JvmField val PPAE: ProcessorResponseCode = ProcessorResponseCode("PPAE", Known.PPAE)

        /** ADULT_GAMING_UNSUPPORTED. */
        @JvmField val PPAG: ProcessorResponseCode = ProcessorResponseCode("PPAG", Known.PPAG)

        /** AMOUNT_INCOMPATIBLE. */
        @JvmField val PPAI: ProcessorResponseCode = ProcessorResponseCode("PPAI", Known.PPAI)

        /** AUTH_RESULT. */
        @JvmField val PPAR: ProcessorResponseCode = ProcessorResponseCode("PPAR", Known.PPAR)

        /** MCC_CODE. */
        @JvmField val PPAU: ProcessorResponseCode = ProcessorResponseCode("PPAU", Known.PPAU)

        /** ARC_AVS. */
        @JvmField val PPAV: ProcessorResponseCode = ProcessorResponseCode("PPAV", Known.PPAV)

        /** AMOUNT_EXCEEDED. */
        @JvmField val PPAX: ProcessorResponseCode = ProcessorResponseCode("PPAX", Known.PPAX)

        /** BAD_GAMING. */
        @JvmField val PPBG: ProcessorResponseCode = ProcessorResponseCode("PPBG", Known.PPBG)

        /** ARC_CVV. */
        @JvmField val PPC2: ProcessorResponseCode = ProcessorResponseCode("PPC2", Known.PPC2)

        /** CE_REGISTRATION_INCOMPLETE. */
        @JvmField val PPCE: ProcessorResponseCode = ProcessorResponseCode("PPCE", Known.PPCE)

        /** COUNTRY. */
        @JvmField val PPCO: ProcessorResponseCode = ProcessorResponseCode("PPCO", Known.PPCO)

        /** CREDIT_ERROR. */
        @JvmField val PPCR: ProcessorResponseCode = ProcessorResponseCode("PPCR", Known.PPCR)

        /** CARD_TYPE_UNSUPPORTED. */
        @JvmField val PPCT: ProcessorResponseCode = ProcessorResponseCode("PPCT", Known.PPCT)

        /** CURRENCY_USED_INVALID. */
        @JvmField val PPCU: ProcessorResponseCode = ProcessorResponseCode("PPCU", Known.PPCU)

        /** SECURE_ERROR_3DS. */
        @JvmField val PPD3: ProcessorResponseCode = ProcessorResponseCode("PPD3", Known.PPD3)

        /** DCC_UNSUPPORTED. */
        @JvmField val PPDC: ProcessorResponseCode = ProcessorResponseCode("PPDC", Known.PPDC)

        /** DINERS_REJECT. */
        @JvmField val PPDI: ProcessorResponseCode = ProcessorResponseCode("PPDI", Known.PPDI)

        /** AUTH_MESSAGE. */
        @JvmField val PPDV: ProcessorResponseCode = ProcessorResponseCode("PPDV", Known.PPDV)

        /** DECLINE_THRESHOLD_BREACH. */
        @JvmField val PPDT: ProcessorResponseCode = ProcessorResponseCode("PPDT", Known.PPDT)

        /** EXPIRED_FUNDING_INSTRUMENT. */
        @JvmField val PPEF: ProcessorResponseCode = ProcessorResponseCode("PPEF", Known.PPEF)

        /** EXCEEDS_FREQUENCY_LIMIT. */
        @JvmField val PPEL: ProcessorResponseCode = ProcessorResponseCode("PPEL", Known.PPEL)

        /** INTERNAL_SYSTEM_ERROR. */
        @JvmField val PPER: ProcessorResponseCode = ProcessorResponseCode("PPER", Known.PPER)

        /** EXPIRY_DATE. */
        @JvmField val PPEX: ProcessorResponseCode = ProcessorResponseCode("PPEX", Known.PPEX)

        /** FUNDING_SOURCE_ALREADY_EXISTS. */
        @JvmField val PPFE: ProcessorResponseCode = ProcessorResponseCode("PPFE", Known.PPFE)

        /** INVALID_FUNDING_INSTRUMENT. */
        @JvmField val PPFI: ProcessorResponseCode = ProcessorResponseCode("PPFI", Known.PPFI)

        /** RESTRICTED_FUNDING_INSTRUMENT. */
        @JvmField val PPFR: ProcessorResponseCode = ProcessorResponseCode("PPFR", Known.PPFR)

        /** FIELD_VALIDATION_FAILED. */
        @JvmField val PPFV: ProcessorResponseCode = ProcessorResponseCode("PPFV", Known.PPFV)

        /** GAMING_REFUND_ERROR. */
        @JvmField val PPGR: ProcessorResponseCode = ProcessorResponseCode("PPGR", Known.PPGR)

        /** H1_ERROR. */
        @JvmField val PPH1: ProcessorResponseCode = ProcessorResponseCode("PPH1", Known.PPH1)

        /** IDEMPOTENCY_FAILURE. */
        @JvmField val PPIF: ProcessorResponseCode = ProcessorResponseCode("PPIF", Known.PPIF)

        /** INVALID_INPUT_FAILURE. */
        @JvmField val PPII: ProcessorResponseCode = ProcessorResponseCode("PPII", Known.PPII)

        /** ID_MISMATCH. */
        @JvmField val PPIM: ProcessorResponseCode = ProcessorResponseCode("PPIM", Known.PPIM)

        /** INVALID_TRACE_ID. */
        @JvmField val PPIT: ProcessorResponseCode = ProcessorResponseCode("PPIT", Known.PPIT)

        /** LATE_REVERSAL. */
        @JvmField val PPLR: ProcessorResponseCode = ProcessorResponseCode("PPLR", Known.PPLR)

        /** LARGE_STATUS_CODE. */
        @JvmField val PPLS: ProcessorResponseCode = ProcessorResponseCode("PPLS", Known.PPLS)

        /** MISSING_BUSINESS_RULE_OR_DATA. */
        @JvmField val PPMB: ProcessorResponseCode = ProcessorResponseCode("PPMB", Known.PPMB)

        /** BLOCKED_Mastercard. */
        @JvmField val PPMC: ProcessorResponseCode = ProcessorResponseCode("PPMC", Known.PPMC)

        /** DEPRECATED The PPMD value has been deprecated. */
        @JvmField val PPMD: ProcessorResponseCode = ProcessorResponseCode("PPMD", Known.PPMD)

        /** NOT_SUPPORTED_NRC. */
        @JvmField val PPNC: ProcessorResponseCode = ProcessorResponseCode("PPNC", Known.PPNC)

        /** EXCEEDS_NETWORK_FREQUENCY_LIMIT. */
        @JvmField val PPNL: ProcessorResponseCode = ProcessorResponseCode("PPNL", Known.PPNL)

        /** NO_MID_FOUND. */
        @JvmField val PPNM: ProcessorResponseCode = ProcessorResponseCode("PPNM", Known.PPNM)

        /** NETWORK_ERROR. */
        @JvmField val PPNT: ProcessorResponseCode = ProcessorResponseCode("PPNT", Known.PPNT)

        /** NO_PHONE_FOR_DCC_TRANSACTION. */
        @JvmField val PPPH: ProcessorResponseCode = ProcessorResponseCode("PPPH", Known.PPPH)

        /** INVALID_PRODUCT. */
        @JvmField val PPPI: ProcessorResponseCode = ProcessorResponseCode("PPPI", Known.PPPI)

        /** INVALID_PAYMENT_METHOD. */
        @JvmField val PPPM: ProcessorResponseCode = ProcessorResponseCode("PPPM", Known.PPPM)

        /** QUASI_CASH_UNSUPPORTED. */
        @JvmField val PPQC: ProcessorResponseCode = ProcessorResponseCode("PPQC", Known.PPQC)

        /** UNSUPPORT_REFUND_ON_PENDING_BC. */
        @JvmField val PPRE: ProcessorResponseCode = ProcessorResponseCode("PPRE", Known.PPRE)

        /** INVALID_PARENT_TRANSACTION_STATUS. */
        @JvmField val PPRF: ProcessorResponseCode = ProcessorResponseCode("PPRF", Known.PPRF)

        /** MERCHANT_NOT_REGISTERED. */
        @JvmField val PPRR: ProcessorResponseCode = ProcessorResponseCode("PPRR", Known.PPRR)

        /** BANKAUTH_ROW_MISMATCH. */
        @JvmField val PPS0: ProcessorResponseCode = ProcessorResponseCode("PPS0", Known.PPS0)

        /** BANKAUTH_ROW_SETTLED. */
        @JvmField val PPS1: ProcessorResponseCode = ProcessorResponseCode("PPS1", Known.PPS1)

        /** BANKAUTH_ROW_VOIDED. */
        @JvmField val PPS2: ProcessorResponseCode = ProcessorResponseCode("PPS2", Known.PPS2)

        /** BANKAUTH_EXPIRED. */
        @JvmField val PPS3: ProcessorResponseCode = ProcessorResponseCode("PPS3", Known.PPS3)

        /** CURRENCY_MISMATCH. */
        @JvmField val PPS4: ProcessorResponseCode = ProcessorResponseCode("PPS4", Known.PPS4)

        /** CREDITCARD_MISMATCH. */
        @JvmField val PPS5: ProcessorResponseCode = ProcessorResponseCode("PPS5", Known.PPS5)

        /** AMOUNT_MISMATCH. */
        @JvmField val PPS6: ProcessorResponseCode = ProcessorResponseCode("PPS6", Known.PPS6)

        /** ARC_SCORE. */
        @JvmField val PPSC: ProcessorResponseCode = ProcessorResponseCode("PPSC", Known.PPSC)

        /** STATUS_DESCRIPTION. */
        @JvmField val PPSD: ProcessorResponseCode = ProcessorResponseCode("PPSD", Known.PPSD)

        /** AMEX_DENIED. */
        @JvmField val PPSE: ProcessorResponseCode = ProcessorResponseCode("PPSE", Known.PPSE)

        /** VERIFICATION_TOKEN_EXPIRED. */
        @JvmField val PPTE: ProcessorResponseCode = ProcessorResponseCode("PPTE", Known.PPTE)

        /** INVALID_TRACE_REFERENCE. */
        @JvmField val PPTF: ProcessorResponseCode = ProcessorResponseCode("PPTF", Known.PPTF)

        /** INVALID_TRANSACTION_ID. */
        @JvmField val PPTI: ProcessorResponseCode = ProcessorResponseCode("PPTI", Known.PPTI)

        /** VERIFICATION_TOKEN_REVOKED. */
        @JvmField val PPTR: ProcessorResponseCode = ProcessorResponseCode("PPTR", Known.PPTR)

        /** TRANSACTION_TYPE_UNSUPPORTED. */
        @JvmField val PPTT: ProcessorResponseCode = ProcessorResponseCode("PPTT", Known.PPTT)

        /** INVALID_VERIFICATION_TOKEN. */
        @JvmField val PPTV: ProcessorResponseCode = ProcessorResponseCode("PPTV", Known.PPTV)

        /** USER_NOT_AUTHORIZED. */
        @JvmField val PPUA: ProcessorResponseCode = ProcessorResponseCode("PPUA", Known.PPUA)

        /** CURRENCY_CODE_UNSUPPORTED. */
        @JvmField val PPUC: ProcessorResponseCode = ProcessorResponseCode("PPUC", Known.PPUC)

        /** UNSUPPORT_ENTITY. */
        @JvmField val PPUE: ProcessorResponseCode = ProcessorResponseCode("PPUE", Known.PPUE)

        /** UNSUPPORT_INSTALLMENT. */
        @JvmField val PPUI: ProcessorResponseCode = ProcessorResponseCode("PPUI", Known.PPUI)

        /** UNSUPPORT_POS_FLAG. */
        @JvmField val PPUP: ProcessorResponseCode = ProcessorResponseCode("PPUP", Known.PPUP)

        /** UNSUPPORTED_REVERSAL. */
        @JvmField val PPUR: ProcessorResponseCode = ProcessorResponseCode("PPUR", Known.PPUR)

        /** VALIDATE_CURRENCY. */
        @JvmField val PPVC: ProcessorResponseCode = ProcessorResponseCode("PPVC", Known.PPVC)

        /** VALIDATION_ERROR. */
        @JvmField val PPVE: ProcessorResponseCode = ProcessorResponseCode("PPVE", Known.PPVE)

        /** VIRTUAL_TERMINAL_UNSUPPORTED. */
        @JvmField val PPVT: ProcessorResponseCode = ProcessorResponseCode("PPVT", Known.PPVT)

        private val KNOWN: Map<String, ProcessorResponseCode> =
            listOf(
                    _0000,
                    _00_N7,
                    _0100,
                    _0390,
                    _0500,
                    _0580,
                    _0800,
                    _0880,
                    _0890,
                    _0960,
                    _0_R00,
                    _1000,
                    _10_BR,
                    _1300,
                    _1310,
                    _1312,
                    _1317,
                    _1320,
                    _1330,
                    _1335,
                    _1340,
                    _1350,
                    _1352,
                    _1360,
                    _1370,
                    _1380,
                    _1382,
                    _1384,
                    _1390,
                    _1393,
                    _5100,
                    _5110,
                    _5120,
                    _5130,
                    _5135,
                    _5140,
                    _5150,
                    _5160,
                    _5170,
                    _5180,
                    _5190,
                    _5200,
                    _5210,
                    _5400,
                    _5500,
                    _5650,
                    _5700,
                    _5710,
                    _5800,
                    _5900,
                    _5910,
                    _5920,
                    _5930,
                    _5950,
                    _6300,
                    _7600,
                    _7700,
                    _7710,
                    _7800,
                    _7900,
                    _8000,
                    _8010,
                    _8020,
                    _8030,
                    _8100,
                    _8110,
                    _8220,
                    _9100,
                    _9500,
                    _9510,
                    _9520,
                    _9530,
                    _9540,
                    _9600,
                    PCNR,
                    PCVV,
                    PP06,
                    PPRN,
                    PPAD,
                    PPAB,
                    PPAE,
                    PPAG,
                    PPAI,
                    PPAR,
                    PPAU,
                    PPAV,
                    PPAX,
                    PPBG,
                    PPC2,
                    PPCE,
                    PPCO,
                    PPCR,
                    PPCT,
                    PPCU,
                    PPD3,
                    PPDC,
                    PPDI,
                    PPDV,
                    PPDT,
                    PPEF,
                    PPEL,
                    PPER,
                    PPEX,
                    PPFE,
                    PPFI,
                    PPFR,
                    PPFV,
                    PPGR,
                    PPH1,
                    PPIF,
                    PPII,
                    PPIM,
                    PPIT,
                    PPLR,
                    PPLS,
                    PPMB,
                    PPMC,
                    PPMD,
                    PPNC,
                    PPNL,
                    PPNM,
                    PPNT,
                    PPPH,
                    PPPI,
                    PPPM,
                    PPQC,
                    PPRE,
                    PPRF,
                    PPRR,
                    PPS0,
                    PPS1,
                    PPS2,
                    PPS3,
                    PPS4,
                    PPS5,
                    PPS6,
                    PPSC,
                    PPSD,
                    PPSE,
                    PPTE,
                    PPTF,
                    PPTI,
                    PPTR,
                    PPTT,
                    PPTV,
                    PPUA,
                    PPUC,
                    PPUE,
                    PPUI,
                    PPUP,
                    PPUR,
                    PPVC,
                    PPVE,
                    PPVT,
                )
                .associateByTo(LinkedHashMap()) { constant -> constant.value }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<ProcessorResponseCode> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<ProcessorResponseCode> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
