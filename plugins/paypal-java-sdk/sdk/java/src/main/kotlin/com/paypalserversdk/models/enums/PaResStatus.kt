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
 * Transactions status result identifier. The outcome of the issuer's authentication. Open: a value
 * this SDK was not generated with reads as an instance whose `known()` is `Known._UNKNOWN` and
 * whose `value` keeps the wire text, and writes back unchanged.
 */
@Serializable(with = PaResStatus.Serializer::class)
class PaResStatus private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /** Successful authentication. */
        Y,
        /** Failed authentication / account not verified / transaction denied. */
        N,
        /** Unable to complete authentication. */
        U,
        /** Successful attempts transaction. */
        A,
        /** Challenge required for authentication. */
        C,
        /** Authentication rejected (merchant must not submit for authorization). */
        R,
        /** Challenge required; decoupled authentication confirmed. */
        D,
        /** Informational only; 3DS requestor challenge preference acknowledged. */
        I,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<PaResStatus>(KNOWN, { raw -> PaResStatus(raw, Known._UNKNOWN) })

    companion object {
        /** Successful authentication. */
        @JvmField val Y: PaResStatus = PaResStatus("Y", Known.Y)

        /** Failed authentication / account not verified / transaction denied. */
        @JvmField val N: PaResStatus = PaResStatus("N", Known.N)

        /** Unable to complete authentication. */
        @JvmField val U: PaResStatus = PaResStatus("U", Known.U)

        /** Successful attempts transaction. */
        @JvmField val A: PaResStatus = PaResStatus("A", Known.A)

        /** Challenge required for authentication. */
        @JvmField val C: PaResStatus = PaResStatus("C", Known.C)

        /** Authentication rejected (merchant must not submit for authorization). */
        @JvmField val R: PaResStatus = PaResStatus("R", Known.R)

        /** Challenge required; decoupled authentication confirmed. */
        @JvmField val D: PaResStatus = PaResStatus("D", Known.D)

        /** Informational only; 3DS requestor challenge preference acknowledged. */
        @JvmField val I: PaResStatus = PaResStatus("I", Known.I)

        private val KNOWN: Map<String, PaResStatus> =
            listOf(Y, N, U, A, C, R, D, I).associateByTo(LinkedHashMap()) { constant ->
                constant.value
            }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<PaResStatus> = Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<PaResStatus> = Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
