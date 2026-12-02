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
 * The order status. Open: a value this SDK was not generated with reads as an instance whose
 * `known()` is `Known._UNKNOWN` and whose `value` keeps the wire text, and writes back unchanged.
 */
@Serializable(with = OrderStatus.Serializer::class)
class OrderStatus private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /** The order was created with the specified context. */
        CREATED,
        /**
         * The order was saved and persisted. The order status continues to be in progress until a
         * capture is made with final_capture = true for all purchase units within the order.
         */
        SAVED,
        /**
         * The customer approved the payment through the PayPal wallet or another form of guest or
         * unbranded payment. For example, a card, bank account, or so on.
         */
        APPROVED,
        /** All purchase units in the order are voided. */
        VOIDED,
        /**
         * The intent of the order was completed and a `payments` resource was created. Important:
         * Check the payment status in `purchase_units[].payments.captures[].status` before
         * fulfilling the order. A completed order can indicate a payment was authorized, an
         * authorized payment was captured, or a payment was declined.
         */
        COMPLETED,
        /**
         * The order requires an action from the payer (e.g. 3DS authentication). Redirect the payer
         * to the "rel":"payer-action" HATEOAS link returned as part of the response prior to
         * authorizing or capturing the order. Some payment sources may not return a payer-action
         * HATEOAS link (eg. MB WAY). For these payment sources the payer-action is managed by the
         * scheme itself (eg. through SMS, email, in-app notification, etc).
         */
        PAYER_ACTION_REQUIRED,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<OrderStatus>(KNOWN, { raw -> OrderStatus(raw, Known._UNKNOWN) })

    companion object {
        /** The order was created with the specified context. */
        @JvmField val CREATED: OrderStatus = OrderStatus("CREATED", Known.CREATED)

        /**
         * The order was saved and persisted. The order status continues to be in progress until a
         * capture is made with final_capture = true for all purchase units within the order.
         */
        @JvmField val SAVED: OrderStatus = OrderStatus("SAVED", Known.SAVED)

        /**
         * The customer approved the payment through the PayPal wallet or another form of guest or
         * unbranded payment. For example, a card, bank account, or so on.
         */
        @JvmField val APPROVED: OrderStatus = OrderStatus("APPROVED", Known.APPROVED)

        /** All purchase units in the order are voided. */
        @JvmField val VOIDED: OrderStatus = OrderStatus("VOIDED", Known.VOIDED)

        /**
         * The intent of the order was completed and a `payments` resource was created. Important:
         * Check the payment status in `purchase_units[].payments.captures[].status` before
         * fulfilling the order. A completed order can indicate a payment was authorized, an
         * authorized payment was captured, or a payment was declined.
         */
        @JvmField val COMPLETED: OrderStatus = OrderStatus("COMPLETED", Known.COMPLETED)

        /**
         * The order requires an action from the payer (e.g. 3DS authentication). Redirect the payer
         * to the "rel":"payer-action" HATEOAS link returned as part of the response prior to
         * authorizing or capturing the order. Some payment sources may not return a payer-action
         * HATEOAS link (eg. MB WAY). For these payment sources the payer-action is managed by the
         * scheme itself (eg. through SMS, email, in-app notification, etc).
         */
        @JvmField
        val PAYER_ACTION_REQUIRED: OrderStatus =
            OrderStatus("PAYER_ACTION_REQUIRED", Known.PAYER_ACTION_REQUIRED)

        private val KNOWN: Map<String, OrderStatus> =
            listOf(CREATED, SAVED, APPROVED, VOIDED, COMPLETED, PAYER_ACTION_REQUIRED)
                .associateByTo(LinkedHashMap()) { constant -> constant.value }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<OrderStatus> = Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<OrderStatus> = Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
