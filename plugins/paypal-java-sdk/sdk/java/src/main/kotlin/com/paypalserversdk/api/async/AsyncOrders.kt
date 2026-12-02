package com.paypalserversdk.api.async

import com.paypalserversdk.AuthSchemes
import com.paypalserversdk.Server
import com.paypalserversdk.core.RawClient
import com.paypalserversdk.core.http.HttpMethod
import com.paypalserversdk.core.models.ApiResult
import com.paypalserversdk.core.models.HeaderParam
import com.paypalserversdk.core.models.Param
import com.paypalserversdk.core.models.TemplateParam
import com.paypalserversdk.core.request.EmptyBody
import com.paypalserversdk.core.request.JsonRequest
import com.paypalserversdk.core.response.JsonResponse
import com.paypalserversdk.core.response.VoidResponse
import com.paypalserversdk.errors.AuthorizeOrderError
import com.paypalserversdk.errors.CaptureOrderError
import com.paypalserversdk.errors.ConfirmOrderError
import com.paypalserversdk.errors.CreateOrderError
import com.paypalserversdk.errors.CreateOrderTrackingError
import com.paypalserversdk.errors.GetOrderError
import com.paypalserversdk.errors.PatchOrderError
import com.paypalserversdk.errors.UpdateOrderTrackingError
import com.paypalserversdk.models.Order
import com.paypalserversdk.models.OrderAuthorizeResponse
import com.paypalserversdk.requests.AuthorizeOrderRequest
import com.paypalserversdk.requests.CaptureOrderRequest
import com.paypalserversdk.requests.ConfirmOrderOperationRequest
import com.paypalserversdk.requests.CreateOrderRequest
import com.paypalserversdk.requests.CreateOrderTrackingRequest
import com.paypalserversdk.requests.GetOrderRequest
import com.paypalserversdk.requests.PatchOrderRequest
import com.paypalserversdk.requests.UpdateOrderTrackingRequest
import java.util.concurrent.CompletableFuture

/** Use the `/orders` resource to create, update, retrieve, authorize, capture and track orders. */
class AsyncOrders
internal constructor(
    private val rawClient: RawClient,
    private val server: Server,
    private val auth: AuthSchemes,
) {

    /**
     * Authorize payment for order
     *
     * Authorizes payment for an order. To successfully authorize payment for an order, the buyer
     * must first approve the order or a valid payment_source must be provided in the request. A
     * buyer can approve the order upon being redirected to the rel:approve URL that was returned in
     * the HATEOAS links in the create order response. Note: For error handling and troubleshooting,
     * see Orders v2 errors.
     */
    fun authorizeOrder(request: AuthorizeOrderRequest): CompletableFuture<OrderAuthorizeResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/v2/checkout/orders/{id}/authorize"),
            templateParams = listOf(TemplateParam("id", request.id)),
            queryParams = emptyList(),
            headerParams =
                listOf(
                    HeaderParam("PayPal-Mock-Response", request.payPalMockResponse),
                    HeaderParam("PayPal-Request-Id", request.payPalRequestId),
                    HeaderParam("Prefer", request.prefer),
                    HeaderParam("PayPal-Client-Metadata-Id", request.payPalClientMetadataId),
                    HeaderParam("PayPal-Auth-Assertion", request.payPalAuthAssertion),
                ),
            method = HttpMethod.POST,
            requestType = request.body?.let { JsonRequest.of(it) } ?: EmptyBody,
            responseType = JsonResponse.of<OrderAuthorizeResponse>(),
            errorType = AuthorizeOrderError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Authorize payment for order
     *
     * Authorizes payment for an order. To successfully authorize payment for an order, the buyer
     * must first approve the order or a valid payment_source must be provided in the request. A
     * buyer can approve the order upon being redirected to the rel:approve URL that was returned in
     * the HATEOAS links in the create order response. Note: For error handling and troubleshooting,
     * see Orders v2 errors.
     */
    fun authorizeOrderAsResult(
        request: AuthorizeOrderRequest
    ): CompletableFuture<ApiResult<OrderAuthorizeResponse, AuthorizeOrderError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/v2/checkout/orders/{id}/authorize"),
            templateParams = listOf(TemplateParam("id", request.id)),
            queryParams = emptyList(),
            headerParams =
                listOf(
                    HeaderParam("PayPal-Mock-Response", request.payPalMockResponse),
                    HeaderParam("PayPal-Request-Id", request.payPalRequestId),
                    HeaderParam("Prefer", request.prefer),
                    HeaderParam("PayPal-Client-Metadata-Id", request.payPalClientMetadataId),
                    HeaderParam("PayPal-Auth-Assertion", request.payPalAuthAssertion),
                ),
            method = HttpMethod.POST,
            requestType = request.body?.let { JsonRequest.of(it) } ?: EmptyBody,
            responseType = JsonResponse.of<OrderAuthorizeResponse>(),
            errorType = AuthorizeOrderError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Capture payment for order
     *
     * Captures payment for an order. To successfully capture payment for an order, the buyer must
     * first approve the order or a valid payment_source must be provided in the request. A buyer
     * can approve the order upon being redirected to the rel:approve URL that was returned in the
     * HATEOAS links in the create order response. Note: For error handling and troubleshooting, see
     * Orders v2 errors.
     */
    fun captureOrder(request: CaptureOrderRequest): CompletableFuture<Order> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/v2/checkout/orders/{id}/capture"),
            templateParams = listOf(TemplateParam("id", request.id)),
            queryParams = emptyList(),
            headerParams =
                listOf(
                    HeaderParam("PayPal-Mock-Response", request.payPalMockResponse),
                    HeaderParam("PayPal-Request-Id", request.payPalRequestId),
                    HeaderParam("Prefer", request.prefer),
                    HeaderParam("PayPal-Client-Metadata-Id", request.payPalClientMetadataId),
                    HeaderParam("PayPal-Auth-Assertion", request.payPalAuthAssertion),
                ),
            method = HttpMethod.POST,
            requestType = request.body?.let { JsonRequest.of(it) } ?: EmptyBody,
            responseType = JsonResponse.of<Order>(),
            errorType = CaptureOrderError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Capture payment for order
     *
     * Captures payment for an order. To successfully capture payment for an order, the buyer must
     * first approve the order or a valid payment_source must be provided in the request. A buyer
     * can approve the order upon being redirected to the rel:approve URL that was returned in the
     * HATEOAS links in the create order response. Note: For error handling and troubleshooting, see
     * Orders v2 errors.
     */
    fun captureOrderAsResult(
        request: CaptureOrderRequest
    ): CompletableFuture<ApiResult<Order, CaptureOrderError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/v2/checkout/orders/{id}/capture"),
            templateParams = listOf(TemplateParam("id", request.id)),
            queryParams = emptyList(),
            headerParams =
                listOf(
                    HeaderParam("PayPal-Mock-Response", request.payPalMockResponse),
                    HeaderParam("PayPal-Request-Id", request.payPalRequestId),
                    HeaderParam("Prefer", request.prefer),
                    HeaderParam("PayPal-Client-Metadata-Id", request.payPalClientMetadataId),
                    HeaderParam("PayPal-Auth-Assertion", request.payPalAuthAssertion),
                ),
            method = HttpMethod.POST,
            requestType = request.body?.let { JsonRequest.of(it) } ?: EmptyBody,
            responseType = JsonResponse.of<Order>(),
            errorType = CaptureOrderError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Confirm the Order
     *
     * Payer confirms their intent to pay for the the Order with the given payment source.
     */
    fun confirmOrder(request: ConfirmOrderOperationRequest): CompletableFuture<Order> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/v2/checkout/orders/{id}/confirm-payment-source"),
            templateParams = listOf(TemplateParam("id", request.id)),
            queryParams = emptyList(),
            headerParams =
                listOf(
                    HeaderParam("PayPal-Client-Metadata-Id", request.payPalClientMetadataId),
                    HeaderParam("PayPal-Auth-Assertion", request.payPalAuthAssertion),
                    HeaderParam("Prefer", request.prefer),
                ),
            method = HttpMethod.POST,
            requestType = request.body?.let { JsonRequest.of(it) } ?: EmptyBody,
            responseType = JsonResponse.of<Order>(),
            errorType = ConfirmOrderError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Confirm the Order
     *
     * Payer confirms their intent to pay for the the Order with the given payment source.
     */
    fun confirmOrderAsResult(
        request: ConfirmOrderOperationRequest
    ): CompletableFuture<ApiResult<Order, ConfirmOrderError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/v2/checkout/orders/{id}/confirm-payment-source"),
            templateParams = listOf(TemplateParam("id", request.id)),
            queryParams = emptyList(),
            headerParams =
                listOf(
                    HeaderParam("PayPal-Client-Metadata-Id", request.payPalClientMetadataId),
                    HeaderParam("PayPal-Auth-Assertion", request.payPalAuthAssertion),
                    HeaderParam("Prefer", request.prefer),
                ),
            method = HttpMethod.POST,
            requestType = request.body?.let { JsonRequest.of(it) } ?: EmptyBody,
            responseType = JsonResponse.of<Order>(),
            errorType = ConfirmOrderError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Create order
     *
     * Creates an order. Merchants and partners can add Level 2 and 3 data to payments to reduce
     * risk and payment processing costs. For more information about processing payments, see
     * checkout or multiparty checkout. Note: For error handling and troubleshooting, see Orders v2
     * errors.
     */
    fun createOrder(request: CreateOrderRequest): CompletableFuture<Order> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/v2/checkout/orders"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams =
                listOf(
                    HeaderParam("PayPal-Mock-Response", request.payPalMockResponse),
                    HeaderParam("PayPal-Request-Id", request.payPalRequestId),
                    HeaderParam(
                        "PayPal-Partner-Attribution-Id",
                        request.payPalPartnerAttributionId,
                    ),
                    HeaderParam("PayPal-Client-Metadata-Id", request.payPalClientMetadataId),
                    HeaderParam("Prefer", request.prefer),
                    HeaderParam("PayPal-Auth-Assertion", request.payPalAuthAssertion),
                ),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<Order>(),
            errorType = CreateOrderError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Create order
     *
     * Creates an order. Merchants and partners can add Level 2 and 3 data to payments to reduce
     * risk and payment processing costs. For more information about processing payments, see
     * checkout or multiparty checkout. Note: For error handling and troubleshooting, see Orders v2
     * errors.
     */
    fun createOrderAsResult(
        request: CreateOrderRequest
    ): CompletableFuture<ApiResult<Order, CreateOrderError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/v2/checkout/orders"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams =
                listOf(
                    HeaderParam("PayPal-Mock-Response", request.payPalMockResponse),
                    HeaderParam("PayPal-Request-Id", request.payPalRequestId),
                    HeaderParam(
                        "PayPal-Partner-Attribution-Id",
                        request.payPalPartnerAttributionId,
                    ),
                    HeaderParam("PayPal-Client-Metadata-Id", request.payPalClientMetadataId),
                    HeaderParam("Prefer", request.prefer),
                    HeaderParam("PayPal-Auth-Assertion", request.payPalAuthAssertion),
                ),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<Order>(),
            errorType = CreateOrderError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Add tracking information for an Order.
     *
     * Adds tracking information for an Order.
     */
    fun createOrderTracking(request: CreateOrderTrackingRequest): CompletableFuture<Order> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/v2/checkout/orders/{id}/track"),
            templateParams = listOf(TemplateParam("id", request.id)),
            queryParams = emptyList(),
            headerParams =
                listOf(HeaderParam("PayPal-Auth-Assertion", request.payPalAuthAssertion)),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<Order>(),
            errorType = CreateOrderTrackingError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Add tracking information for an Order.
     *
     * Adds tracking information for an Order.
     */
    fun createOrderTrackingAsResult(
        request: CreateOrderTrackingRequest
    ): CompletableFuture<ApiResult<Order, CreateOrderTrackingError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/v2/checkout/orders/{id}/track"),
            templateParams = listOf(TemplateParam("id", request.id)),
            queryParams = emptyList(),
            headerParams =
                listOf(HeaderParam("PayPal-Auth-Assertion", request.payPalAuthAssertion)),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<Order>(),
            errorType = CreateOrderTrackingError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Show order details
     *
     * Shows details for an order, by ID. Note: For error handling and troubleshooting, see Orders
     * v2 errors.
     */
    fun getOrder(request: GetOrderRequest): CompletableFuture<Order> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/v2/checkout/orders/{id}"),
            templateParams = listOf(TemplateParam("id", request.id)),
            queryParams = listOf(Param("fields", request.fields)),
            headerParams =
                listOf(
                    HeaderParam("PayPal-Mock-Response", request.payPalMockResponse),
                    HeaderParam("PayPal-Auth-Assertion", request.payPalAuthAssertion),
                ),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<Order>(),
            errorType = GetOrderError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Show order details
     *
     * Shows details for an order, by ID. Note: For error handling and troubleshooting, see Orders
     * v2 errors.
     */
    fun getOrderAsResult(
        request: GetOrderRequest
    ): CompletableFuture<ApiResult<Order, GetOrderError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/v2/checkout/orders/{id}"),
            templateParams = listOf(TemplateParam("id", request.id)),
            queryParams = listOf(Param("fields", request.fields)),
            headerParams =
                listOf(
                    HeaderParam("PayPal-Mock-Response", request.payPalMockResponse),
                    HeaderParam("PayPal-Auth-Assertion", request.payPalAuthAssertion),
                ),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<Order>(),
            errorType = GetOrderError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Update order
     *
     * Updates an order with a `CREATED` or `APPROVED` status. You cannot update an order with the
     * `COMPLETED` status.<br/><br/>To make an update, you must provide a `reference_id`. If you
     * omit this value with an order that contains only one purchase unit, PayPal sets the value to
     * `default` which enables you to use the path:
     * <code>\"/purchase_units/@reference_id=='default'/{attribute-or-object}\"</code>. Merchants
     * and partners can add Level 2 and 3 data to payments to reduce risk and payment processing
     * costs. For more information about processing payments, see <a
     * href="https://developer.paypal.com/docs/checkout/advanced/processing/">checkout</a> or <a
     * href="https://developer.paypal.com/docs/multiparty/checkout/advanced/processing/">multiparty
     * checkout</a>.<blockquote><strong>Note:</strong> For error handling and troubleshooting, see
     * <a
     * href="https://developer.paypal.com/api/rest/reference/orders/v2/errors/#patch-order">Orders
     * v2 errors</a>.</blockquote>Patchable attributes or
     * objects:<br/><br/><table><thead><th>Attribute</th><th>Op</th><th>Notes</th></thead><tbody><tr><td><code>intent</code></td><td>replace</td><td></td></tr><tr><td><code>payer</code></td><td>replace,
     * add</td><td>Using replace op for <code>payer</code> will replace the whole <code>payer</code>
     * object with the value sent in
     * request.</td></tr><tr><td><code>purchase_units</code></td><td>replace,
     * add</td><td></td></tr><tr><td><code>purchase_units[].custom_id</code></td><td>replace, add,
     * remove</td><td></td></tr><tr><td><code>purchase_units[].description</code></td><td>replace,
     * add,
     * remove</td><td></td></tr><tr><td><code>purchase_units[].payee.email</code></td><td>replace</td><td></td></tr><tr><td><code>purchase_units[].shipping.name</code></td><td>replace,
     * add</td><td></td></tr><tr><td><code>purchase_units[].shipping.email_address</code></td><td>replace,
     * add</td><td></td></tr><tr><td><code>purchase_units[].shipping.phone_number</code></td><td>replace,
     * add</td><td></td></tr><tr><td><code>purchase_units[].shipping.options</code></td><td>replace,
     * add</td><td></td></tr><tr><td><code>purchase_units[].shipping.address</code></td><td>replace,
     * add</td><td></td></tr><tr><td><code>purchase_units[].shipping.type</code></td><td>replace,
     * add</td><td></td></tr><tr><td><code>purchase_units[].soft_descriptor</code></td><td>replace,
     * remove</td><td></td></tr><tr><td><code>purchase_units[].amount</code></td><td>replace</td><td></td></tr><tr><td><code>purchase_units[].items</code></td><td>replace,
     * add,
     * remove</td><td></td></tr><tr><td><code>purchase_units[].invoice_id</code></td><td>replace,
     * add,
     * remove</td><td></td></tr><tr><td><code>purchase_units[].payment_instruction</code></td><td>replace</td><td></td></tr><tr><td><code>purchase_units[].payment_instruction.disbursement_mode</code></td><td>replace</td><td>By
     * default, <code>disbursement_mode</code> is
     * <code>INSTANT</code>.</td></tr><tr><td><code>purchase_units[].payment_instruction.payee_receivable_fx_rate_id</code></td><td>replace,
     * add,
     * remove</td><td></td></tr><tr><td><code>purchase_units[].payment_instruction.platform_fees</code></td><td>replace,
     * add,
     * remove</td><td></td></tr><tr><td><code>purchase_units[].supplementary_data.airline</code></td><td>replace,
     * add,
     * remove</td><td></td></tr><tr><td><code>purchase_units[].supplementary_data.card</code></td><td>replace,
     * add,
     * remove</td><td></td></tr><tr><td><code>application_context.client_configuration</code></td><td>replace,
     * add</td><td></td></tr></tbody></table>
     */
    fun patchOrder(request: PatchOrderRequest): CompletableFuture<Void?> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/v2/checkout/orders/{id}"),
            templateParams = listOf(TemplateParam("id", request.id)),
            queryParams = emptyList(),
            headerParams =
                listOf(
                    HeaderParam("PayPal-Mock-Response", request.payPalMockResponse),
                    HeaderParam("PayPal-Auth-Assertion", request.payPalAuthAssertion),
                ),
            method = HttpMethod.PATCH,
            requestType = request.body?.let { JsonRequest.of(it) } ?: EmptyBody,
            responseType = VoidResponse,
            errorType = PatchOrderError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Update order
     *
     * Updates an order with a `CREATED` or `APPROVED` status. You cannot update an order with the
     * `COMPLETED` status.<br/><br/>To make an update, you must provide a `reference_id`. If you
     * omit this value with an order that contains only one purchase unit, PayPal sets the value to
     * `default` which enables you to use the path:
     * <code>\"/purchase_units/@reference_id=='default'/{attribute-or-object}\"</code>. Merchants
     * and partners can add Level 2 and 3 data to payments to reduce risk and payment processing
     * costs. For more information about processing payments, see <a
     * href="https://developer.paypal.com/docs/checkout/advanced/processing/">checkout</a> or <a
     * href="https://developer.paypal.com/docs/multiparty/checkout/advanced/processing/">multiparty
     * checkout</a>.<blockquote><strong>Note:</strong> For error handling and troubleshooting, see
     * <a
     * href="https://developer.paypal.com/api/rest/reference/orders/v2/errors/#patch-order">Orders
     * v2 errors</a>.</blockquote>Patchable attributes or
     * objects:<br/><br/><table><thead><th>Attribute</th><th>Op</th><th>Notes</th></thead><tbody><tr><td><code>intent</code></td><td>replace</td><td></td></tr><tr><td><code>payer</code></td><td>replace,
     * add</td><td>Using replace op for <code>payer</code> will replace the whole <code>payer</code>
     * object with the value sent in
     * request.</td></tr><tr><td><code>purchase_units</code></td><td>replace,
     * add</td><td></td></tr><tr><td><code>purchase_units[].custom_id</code></td><td>replace, add,
     * remove</td><td></td></tr><tr><td><code>purchase_units[].description</code></td><td>replace,
     * add,
     * remove</td><td></td></tr><tr><td><code>purchase_units[].payee.email</code></td><td>replace</td><td></td></tr><tr><td><code>purchase_units[].shipping.name</code></td><td>replace,
     * add</td><td></td></tr><tr><td><code>purchase_units[].shipping.email_address</code></td><td>replace,
     * add</td><td></td></tr><tr><td><code>purchase_units[].shipping.phone_number</code></td><td>replace,
     * add</td><td></td></tr><tr><td><code>purchase_units[].shipping.options</code></td><td>replace,
     * add</td><td></td></tr><tr><td><code>purchase_units[].shipping.address</code></td><td>replace,
     * add</td><td></td></tr><tr><td><code>purchase_units[].shipping.type</code></td><td>replace,
     * add</td><td></td></tr><tr><td><code>purchase_units[].soft_descriptor</code></td><td>replace,
     * remove</td><td></td></tr><tr><td><code>purchase_units[].amount</code></td><td>replace</td><td></td></tr><tr><td><code>purchase_units[].items</code></td><td>replace,
     * add,
     * remove</td><td></td></tr><tr><td><code>purchase_units[].invoice_id</code></td><td>replace,
     * add,
     * remove</td><td></td></tr><tr><td><code>purchase_units[].payment_instruction</code></td><td>replace</td><td></td></tr><tr><td><code>purchase_units[].payment_instruction.disbursement_mode</code></td><td>replace</td><td>By
     * default, <code>disbursement_mode</code> is
     * <code>INSTANT</code>.</td></tr><tr><td><code>purchase_units[].payment_instruction.payee_receivable_fx_rate_id</code></td><td>replace,
     * add,
     * remove</td><td></td></tr><tr><td><code>purchase_units[].payment_instruction.platform_fees</code></td><td>replace,
     * add,
     * remove</td><td></td></tr><tr><td><code>purchase_units[].supplementary_data.airline</code></td><td>replace,
     * add,
     * remove</td><td></td></tr><tr><td><code>purchase_units[].supplementary_data.card</code></td><td>replace,
     * add,
     * remove</td><td></td></tr><tr><td><code>application_context.client_configuration</code></td><td>replace,
     * add</td><td></td></tr></tbody></table>
     */
    fun patchOrderAsResult(
        request: PatchOrderRequest
    ): CompletableFuture<ApiResult<Void?, PatchOrderError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/v2/checkout/orders/{id}"),
            templateParams = listOf(TemplateParam("id", request.id)),
            queryParams = emptyList(),
            headerParams =
                listOf(
                    HeaderParam("PayPal-Mock-Response", request.payPalMockResponse),
                    HeaderParam("PayPal-Auth-Assertion", request.payPalAuthAssertion),
                ),
            method = HttpMethod.PATCH,
            requestType = request.body?.let { JsonRequest.of(it) } ?: EmptyBody,
            responseType = VoidResponse,
            errorType = PatchOrderError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Update or cancel tracking information for an order
     *
     * Updates or cancels the tracking information for a PayPal order, by ID. Updatable attributes
     * or objects: Attribute Op Notes items replace Using replace op for items will replace the
     * entire items object with the value sent in request. notify_payer replace, add status replace
     * Only patching status to CANCELLED is currently supported.
     */
    fun updateOrderTracking(request: UpdateOrderTrackingRequest): CompletableFuture<Void?> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/v2/checkout/orders/{id}/trackers/{tracker_id}"),
            templateParams =
                listOf(
                    TemplateParam("id", request.id),
                    TemplateParam("tracker_id", request.trackerId),
                ),
            queryParams = emptyList(),
            headerParams =
                listOf(HeaderParam("PayPal-Auth-Assertion", request.payPalAuthAssertion)),
            method = HttpMethod.PATCH,
            requestType = request.body?.let { JsonRequest.of(it) } ?: EmptyBody,
            responseType = VoidResponse,
            errorType = UpdateOrderTrackingError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Update or cancel tracking information for an order
     *
     * Updates or cancels the tracking information for a PayPal order, by ID. Updatable attributes
     * or objects: Attribute Op Notes items replace Using replace op for items will replace the
     * entire items object with the value sent in request. notify_payer replace, add status replace
     * Only patching status to CANCELLED is currently supported.
     */
    fun updateOrderTrackingAsResult(
        request: UpdateOrderTrackingRequest
    ): CompletableFuture<ApiResult<Void?, UpdateOrderTrackingError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/v2/checkout/orders/{id}/trackers/{tracker_id}"),
            templateParams =
                listOf(
                    TemplateParam("id", request.id),
                    TemplateParam("tracker_id", request.trackerId),
                ),
            queryParams = emptyList(),
            headerParams =
                listOf(HeaderParam("PayPal-Auth-Assertion", request.payPalAuthAssertion)),
            method = HttpMethod.PATCH,
            requestType = request.body?.let { JsonRequest.of(it) } ?: EmptyBody,
            responseType = VoidResponse,
            errorType = UpdateOrderTrackingError.errorType,
            auth = auth.oauth2,
        )
}
