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
 * The reason why the authorized status is `PENDING`. Open: a value this SDK was not generated with
 * reads as an instance whose `known()` is `Known._UNKNOWN` and whose `value` keeps the wire text,
 * and writes back unchanged.
 */
@Serializable(with = AuthorizationIncompleteReason.Serializer::class)
class AuthorizationIncompleteReason
private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /** Authorization is pending manual review. */
        PENDING_REVIEW,
        /** Risk Filter set by the payee failed for the transaction. */
        DECLINED_BY_RISK_FRAUD_FILTERS,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<AuthorizationIncompleteReason>(
            KNOWN,
            { raw -> AuthorizationIncompleteReason(raw, Known._UNKNOWN) },
        )

    companion object {
        /** Authorization is pending manual review. */
        @JvmField
        val PENDING_REVIEW: AuthorizationIncompleteReason =
            AuthorizationIncompleteReason("PENDING_REVIEW", Known.PENDING_REVIEW)

        /** Risk Filter set by the payee failed for the transaction. */
        @JvmField
        val DECLINED_BY_RISK_FRAUD_FILTERS: AuthorizationIncompleteReason =
            AuthorizationIncompleteReason(
                "DECLINED_BY_RISK_FRAUD_FILTERS",
                Known.DECLINED_BY_RISK_FRAUD_FILTERS,
            )

        private val KNOWN: Map<String, AuthorizationIncompleteReason> =
            listOf(PENDING_REVIEW, DECLINED_BY_RISK_FRAUD_FILTERS).associateByTo(LinkedHashMap()) {
                constant ->
                constant.value
            }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<AuthorizationIncompleteReason> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<AuthorizationIncompleteReason> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
