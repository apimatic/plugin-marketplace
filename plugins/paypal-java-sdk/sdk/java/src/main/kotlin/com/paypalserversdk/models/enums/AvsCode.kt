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
 * The address verification code for Visa, Discover, Mastercard, or American Express transactions.
 * Open: a value this SDK was not generated with reads as an instance whose `known()` is
 * `Known._UNKNOWN` and whose `value` keeps the wire text, and writes back unchanged.
 */
@Serializable(with = AvsCode.Serializer::class)
class AvsCode private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /**
         * For Visa, Mastercard, or Discover transactions, the address matches but the zip code does
         * not match. For American Express transactions, the card holder address is correct.
         */
        A,
        /** For Visa, Mastercard, or Discover transactions, the address matches. International A. */
        B,
        /** For Visa, Mastercard, or Discover transactions, no values match. International N. */
        C,
        /**
         * For Visa, Mastercard, or Discover transactions, the address and postal code match.
         * International X.
         */
        D,
        /**
         * For Visa, Mastercard, or Discover transactions, not allowed for Internet or phone
         * transactions. For American Express card holder, the name is incorrect but the address and
         * postal code match.
         */
        E,
        /**
         * For Visa, Mastercard, or Discover transactions, the address and postal code match.
         * UK-specific X. For American Express card holder, the name is incorrect but the address
         * matches.
         */
        F,
        /**
         * For Visa, Mastercard, or Discover transactions, global is unavailable. Nothing matches.
         */
        G,
        /**
         * For Visa, Mastercard, or Discover transactions, international is unavailable. Not
         * applicable.
         */
        I,
        /**
         * For Visa, Mastercard, or Discover transactions, the address and postal code match. For
         * American Express card holder, the name, address, and postal code match.
         */
        M,
        /**
         * For Visa, Mastercard, or Discover transactions, nothing matches. For American Express
         * card holder, the address and postal code are both incorrect.
         */
        N,
        /**
         * For Visa, Mastercard, or Discover transactions, postal international Z. Postal code only.
         */
        P,
        /**
         * For Visa, Mastercard, or Discover transactions, re-try the request. For American Express,
         * the system is unavailable.
         */
        R,
        /** For Visa, Mastercard, Discover, or American Express, the service is not supported. */
        S,
        /**
         * For Visa, Mastercard, or Discover transactions, the service is unavailable. For American
         * Express, information is not available. For Maestro, the address is not checked or the
         * acquirer had no response. The service is not available.
         */
        U,
        /**
         * For Visa, Mastercard, or Discover transactions, whole ZIP code. For American Express, the
         * card holder name, address, and postal code are all incorrect.
         */
        W,
        /**
         * For Visa, Mastercard, or Discover transactions, exact match of the address and the
         * nine-digit ZIP code. For American Express, the card holder name, address, and postal code
         * are all incorrect.
         */
        X,
        /**
         * For Visa, Mastercard, or Discover transactions, the address and five-digit ZIP code
         * match. For American Express, the card holder address and postal code are both correct.
         */
        Y,
        /**
         * For Visa, Mastercard, or Discover transactions, the five-digit ZIP code matches but no
         * address. For American Express, only the card holder postal code is correct.
         */
        Z,
        /** For Maestro, no AVS response was obtained. */
        NULL,
        /** For Maestro, all address information matches. */
        _0,
        /** For Maestro, none of the address information matches. */
        _1,
        /** For Maestro, part of the address information matches. */
        _2,
        /** For Maestro, the merchant did not provide AVS information. It was not processed. */
        _3,
        /**
         * For Maestro, the address was not checked or the acquirer had no response. The service is
         * not available.
         */
        _4,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<AvsCode>(KNOWN, { raw -> AvsCode(raw, Known._UNKNOWN) })

    companion object {
        /**
         * For Visa, Mastercard, or Discover transactions, the address matches but the zip code does
         * not match. For American Express transactions, the card holder address is correct.
         */
        @JvmField val A: AvsCode = AvsCode("A", Known.A)

        /** For Visa, Mastercard, or Discover transactions, the address matches. International A. */
        @JvmField val B: AvsCode = AvsCode("B", Known.B)

        /** For Visa, Mastercard, or Discover transactions, no values match. International N. */
        @JvmField val C: AvsCode = AvsCode("C", Known.C)

        /**
         * For Visa, Mastercard, or Discover transactions, the address and postal code match.
         * International X.
         */
        @JvmField val D: AvsCode = AvsCode("D", Known.D)

        /**
         * For Visa, Mastercard, or Discover transactions, not allowed for Internet or phone
         * transactions. For American Express card holder, the name is incorrect but the address and
         * postal code match.
         */
        @JvmField val E: AvsCode = AvsCode("E", Known.E)

        /**
         * For Visa, Mastercard, or Discover transactions, the address and postal code match.
         * UK-specific X. For American Express card holder, the name is incorrect but the address
         * matches.
         */
        @JvmField val F: AvsCode = AvsCode("F", Known.F)

        /**
         * For Visa, Mastercard, or Discover transactions, global is unavailable. Nothing matches.
         */
        @JvmField val G: AvsCode = AvsCode("G", Known.G)

        /**
         * For Visa, Mastercard, or Discover transactions, international is unavailable. Not
         * applicable.
         */
        @JvmField val I: AvsCode = AvsCode("I", Known.I)

        /**
         * For Visa, Mastercard, or Discover transactions, the address and postal code match. For
         * American Express card holder, the name, address, and postal code match.
         */
        @JvmField val M: AvsCode = AvsCode("M", Known.M)

        /**
         * For Visa, Mastercard, or Discover transactions, nothing matches. For American Express
         * card holder, the address and postal code are both incorrect.
         */
        @JvmField val N: AvsCode = AvsCode("N", Known.N)

        /**
         * For Visa, Mastercard, or Discover transactions, postal international Z. Postal code only.
         */
        @JvmField val P: AvsCode = AvsCode("P", Known.P)

        /**
         * For Visa, Mastercard, or Discover transactions, re-try the request. For American Express,
         * the system is unavailable.
         */
        @JvmField val R: AvsCode = AvsCode("R", Known.R)

        /** For Visa, Mastercard, Discover, or American Express, the service is not supported. */
        @JvmField val S: AvsCode = AvsCode("S", Known.S)

        /**
         * For Visa, Mastercard, or Discover transactions, the service is unavailable. For American
         * Express, information is not available. For Maestro, the address is not checked or the
         * acquirer had no response. The service is not available.
         */
        @JvmField val U: AvsCode = AvsCode("U", Known.U)

        /**
         * For Visa, Mastercard, or Discover transactions, whole ZIP code. For American Express, the
         * card holder name, address, and postal code are all incorrect.
         */
        @JvmField val W: AvsCode = AvsCode("W", Known.W)

        /**
         * For Visa, Mastercard, or Discover transactions, exact match of the address and the
         * nine-digit ZIP code. For American Express, the card holder name, address, and postal code
         * are all incorrect.
         */
        @JvmField val X: AvsCode = AvsCode("X", Known.X)

        /**
         * For Visa, Mastercard, or Discover transactions, the address and five-digit ZIP code
         * match. For American Express, the card holder address and postal code are both correct.
         */
        @JvmField val Y: AvsCode = AvsCode("Y", Known.Y)

        /**
         * For Visa, Mastercard, or Discover transactions, the five-digit ZIP code matches but no
         * address. For American Express, only the card holder postal code is correct.
         */
        @JvmField val Z: AvsCode = AvsCode("Z", Known.Z)

        /** For Maestro, no AVS response was obtained. */
        @JvmField val NULL: AvsCode = AvsCode("Null", Known.NULL)

        /** For Maestro, all address information matches. */
        @JvmField val _0: AvsCode = AvsCode("0", Known._0)

        /** For Maestro, none of the address information matches. */
        @JvmField val _1: AvsCode = AvsCode("1", Known._1)

        /** For Maestro, part of the address information matches. */
        @JvmField val _2: AvsCode = AvsCode("2", Known._2)

        /** For Maestro, the merchant did not provide AVS information. It was not processed. */
        @JvmField val _3: AvsCode = AvsCode("3", Known._3)

        /**
         * For Maestro, the address was not checked or the acquirer had no response. The service is
         * not available.
         */
        @JvmField val _4: AvsCode = AvsCode("4", Known._4)

        private val KNOWN: Map<String, AvsCode> =
            listOf(A, B, C, D, E, F, G, I, M, N, P, R, S, U, W, X, Y, Z, NULL, _0, _1, _2, _3, _4)
                .associateByTo(LinkedHashMap()) { constant -> constant.value }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<AvsCode> = Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<AvsCode> = Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
