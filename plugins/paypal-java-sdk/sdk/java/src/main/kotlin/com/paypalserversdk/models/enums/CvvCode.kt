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
 * The card verification value code for for Visa, Discover, Mastercard, or American Express. Open: a
 * value this SDK was not generated with reads as an instance whose `known()` is `Known._UNKNOWN`
 * and whose `value` keeps the wire text, and writes back unchanged.
 */
@Serializable(with = CvvCode.Serializer::class)
class CvvCode private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /**
         * For Visa, Mastercard, Discover, or American Express, error - unrecognized or unknown
         * response.
         */
        E,
        /** For Visa, Mastercard, Discover, or American Express, invalid or null. */
        I,
        /** For Visa, Mastercard, Discover, or American Express, the CVV2/CSC matches. */
        M,
        /** For Visa, Mastercard, Discover, or American Express, the CVV2/CSC does not match. */
        N,
        /** For Visa, Mastercard, Discover, or American Express, it was not processed. */
        P,
        /** For Visa, Mastercard, Discover, or American Express, the service is not supported. */
        S,
        /**
         * For Visa, Mastercard, Discover, or American Express, unknown - the issuer is not
         * certified.
         */
        U,
        /**
         * For Visa, Mastercard, Discover, or American Express, no response. For Maestro, the
         * service is not available.
         */
        X,
        /** For Visa, Mastercard, Discover, or American Express, error. */
        ALL_OTHERS,
        /** For Maestro, the CVV2 matched. */
        _0,
        /** For Maestro, the CVV2 did not match. */
        _1,
        /** For Maestro, the merchant has not implemented CVV2 code handling. */
        _2,
        /** For Maestro, the merchant has indicated that CVV2 is not present on card. */
        _3,
        /** For Maestro, the service is not available. */
        _4,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<CvvCode>(KNOWN, { raw -> CvvCode(raw, Known._UNKNOWN) })

    companion object {
        /**
         * For Visa, Mastercard, Discover, or American Express, error - unrecognized or unknown
         * response.
         */
        @JvmField val E: CvvCode = CvvCode("E", Known.E)

        /** For Visa, Mastercard, Discover, or American Express, invalid or null. */
        @JvmField val I: CvvCode = CvvCode("I", Known.I)

        /** For Visa, Mastercard, Discover, or American Express, the CVV2/CSC matches. */
        @JvmField val M: CvvCode = CvvCode("M", Known.M)

        /** For Visa, Mastercard, Discover, or American Express, the CVV2/CSC does not match. */
        @JvmField val N: CvvCode = CvvCode("N", Known.N)

        /** For Visa, Mastercard, Discover, or American Express, it was not processed. */
        @JvmField val P: CvvCode = CvvCode("P", Known.P)

        /** For Visa, Mastercard, Discover, or American Express, the service is not supported. */
        @JvmField val S: CvvCode = CvvCode("S", Known.S)

        /**
         * For Visa, Mastercard, Discover, or American Express, unknown - the issuer is not
         * certified.
         */
        @JvmField val U: CvvCode = CvvCode("U", Known.U)

        /**
         * For Visa, Mastercard, Discover, or American Express, no response. For Maestro, the
         * service is not available.
         */
        @JvmField val X: CvvCode = CvvCode("X", Known.X)

        /** For Visa, Mastercard, Discover, or American Express, error. */
        @JvmField val ALL_OTHERS: CvvCode = CvvCode("All others", Known.ALL_OTHERS)

        /** For Maestro, the CVV2 matched. */
        @JvmField val _0: CvvCode = CvvCode("0", Known._0)

        /** For Maestro, the CVV2 did not match. */
        @JvmField val _1: CvvCode = CvvCode("1", Known._1)

        /** For Maestro, the merchant has not implemented CVV2 code handling. */
        @JvmField val _2: CvvCode = CvvCode("2", Known._2)

        /** For Maestro, the merchant has indicated that CVV2 is not present on card. */
        @JvmField val _3: CvvCode = CvvCode("3", Known._3)

        /** For Maestro, the service is not available. */
        @JvmField val _4: CvvCode = CvvCode("4", Known._4)

        private val KNOWN: Map<String, CvvCode> =
            listOf(E, I, M, N, P, S, U, X, ALL_OTHERS, _0, _1, _2, _3, _4).associateByTo(
                LinkedHashMap()
            ) { constant ->
                constant.value
            }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<CvvCode> = Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<CvvCode> = Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
