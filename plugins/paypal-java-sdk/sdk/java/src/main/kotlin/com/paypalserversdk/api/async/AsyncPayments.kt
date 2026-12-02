package com.paypalserversdk.api.async

import com.paypalserversdk.AuthSchemes
import com.paypalserversdk.Server
import com.paypalserversdk.core.RawClient
import com.paypalserversdk.core.http.HttpMethod
import com.paypalserversdk.core.models.ApiResult
import com.paypalserversdk.core.models.HeaderParam
import com.paypalserversdk.core.models.TemplateParam
import com.paypalserversdk.core.request.EmptyBody
import com.paypalserversdk.core.request.JsonRequest
import com.paypalserversdk.core.response.JsonResponse
import com.paypalserversdk.errors.CaptureAuthorizedPaymentError
import com.paypalserversdk.errors.GetAuthorizedPaymentError
import com.paypalserversdk.errors.GetCapturedPaymentError
import com.paypalserversdk.errors.GetRefundError
import com.paypalserversdk.errors.ReauthorizePaymentError
import com.paypalserversdk.errors.RefundCapturedPaymentError
import com.paypalserversdk.errors.VoidPaymentError
import com.paypalserversdk.models.CapturedPayment
import com.paypalserversdk.models.PaymentAuthorization
import com.paypalserversdk.models.Refund
import com.paypalserversdk.requests.CaptureAuthorizedPaymentRequest
import com.paypalserversdk.requests.GetAuthorizedPaymentRequest
import com.paypalserversdk.requests.GetCapturedPaymentRequest
import com.paypalserversdk.requests.GetRefundRequest
import com.paypalserversdk.requests.ReauthorizePaymentRequest
import com.paypalserversdk.requests.RefundCapturedPaymentRequest
import com.paypalserversdk.requests.VoidPaymentRequest
import java.util.concurrent.CompletableFuture

/**
 * Use the `/payments` resource to authorize, capture, void authorizations, and retrieve captures.
 */
class AsyncPayments
internal constructor(
    private val rawClient: RawClient,
    private val server: Server,
    private val auth: AuthSchemes,
) {

    /**
     * Capture authorized payment
     *
     * Captures an authorized payment, by ID.
     */
    fun captureAuthorizedPayment(
        request: CaptureAuthorizedPaymentRequest
    ): CompletableFuture<CapturedPayment> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/v2/payments/authorizations/{authorization_id}/capture"),
            templateParams = listOf(TemplateParam("authorization_id", request.authorizationId)),
            queryParams = emptyList(),
            headerParams =
                listOf(
                    HeaderParam("PayPal-Mock-Response", request.payPalMockResponse),
                    HeaderParam("PayPal-Request-Id", request.payPalRequestId),
                    HeaderParam("Prefer", request.prefer),
                    HeaderParam("PayPal-Auth-Assertion", request.payPalAuthAssertion),
                ),
            method = HttpMethod.POST,
            requestType = request.body?.let { JsonRequest.of(it) } ?: EmptyBody,
            responseType = JsonResponse.of<CapturedPayment>(),
            errorType = CaptureAuthorizedPaymentError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Capture authorized payment
     *
     * Captures an authorized payment, by ID.
     */
    fun captureAuthorizedPaymentAsResult(
        request: CaptureAuthorizedPaymentRequest
    ): CompletableFuture<ApiResult<CapturedPayment, CaptureAuthorizedPaymentError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/v2/payments/authorizations/{authorization_id}/capture"),
            templateParams = listOf(TemplateParam("authorization_id", request.authorizationId)),
            queryParams = emptyList(),
            headerParams =
                listOf(
                    HeaderParam("PayPal-Mock-Response", request.payPalMockResponse),
                    HeaderParam("PayPal-Request-Id", request.payPalRequestId),
                    HeaderParam("Prefer", request.prefer),
                    HeaderParam("PayPal-Auth-Assertion", request.payPalAuthAssertion),
                ),
            method = HttpMethod.POST,
            requestType = request.body?.let { JsonRequest.of(it) } ?: EmptyBody,
            responseType = JsonResponse.of<CapturedPayment>(),
            errorType = CaptureAuthorizedPaymentError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Show details for authorized payment
     *
     * Shows details for an authorized payment, by ID.
     */
    fun getAuthorizedPayment(
        request: GetAuthorizedPaymentRequest
    ): CompletableFuture<PaymentAuthorization> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/v2/payments/authorizations/{authorization_id}"),
            templateParams = listOf(TemplateParam("authorization_id", request.authorizationId)),
            queryParams = emptyList(),
            headerParams =
                listOf(
                    HeaderParam("PayPal-Mock-Response", request.payPalMockResponse),
                    HeaderParam("PayPal-Auth-Assertion", request.payPalAuthAssertion),
                ),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<PaymentAuthorization>(),
            errorType = GetAuthorizedPaymentError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Show details for authorized payment
     *
     * Shows details for an authorized payment, by ID.
     */
    fun getAuthorizedPaymentAsResult(
        request: GetAuthorizedPaymentRequest
    ): CompletableFuture<ApiResult<PaymentAuthorization, GetAuthorizedPaymentError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/v2/payments/authorizations/{authorization_id}"),
            templateParams = listOf(TemplateParam("authorization_id", request.authorizationId)),
            queryParams = emptyList(),
            headerParams =
                listOf(
                    HeaderParam("PayPal-Mock-Response", request.payPalMockResponse),
                    HeaderParam("PayPal-Auth-Assertion", request.payPalAuthAssertion),
                ),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<PaymentAuthorization>(),
            errorType = GetAuthorizedPaymentError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Show captured payment details
     *
     * Shows details for a captured payment, by ID.
     */
    fun getCapturedPayment(request: GetCapturedPaymentRequest): CompletableFuture<CapturedPayment> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/v2/payments/captures/{capture_id}"),
            templateParams = listOf(TemplateParam("capture_id", request.captureId)),
            queryParams = emptyList(),
            headerParams = listOf(HeaderParam("PayPal-Mock-Response", request.payPalMockResponse)),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<CapturedPayment>(),
            errorType = GetCapturedPaymentError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Show captured payment details
     *
     * Shows details for a captured payment, by ID.
     */
    fun getCapturedPaymentAsResult(
        request: GetCapturedPaymentRequest
    ): CompletableFuture<ApiResult<CapturedPayment, GetCapturedPaymentError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/v2/payments/captures/{capture_id}"),
            templateParams = listOf(TemplateParam("capture_id", request.captureId)),
            queryParams = emptyList(),
            headerParams = listOf(HeaderParam("PayPal-Mock-Response", request.payPalMockResponse)),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<CapturedPayment>(),
            errorType = GetCapturedPaymentError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Show refund details
     *
     * Shows details for a refund, by ID.
     */
    fun getRefund(request: GetRefundRequest): CompletableFuture<Refund> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/v2/payments/refunds/{refund_id}"),
            templateParams = listOf(TemplateParam("refund_id", request.refundId)),
            queryParams = emptyList(),
            headerParams =
                listOf(
                    HeaderParam("PayPal-Mock-Response", request.payPalMockResponse),
                    HeaderParam("PayPal-Auth-Assertion", request.payPalAuthAssertion),
                ),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<Refund>(),
            errorType = GetRefundError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Show refund details
     *
     * Shows details for a refund, by ID.
     */
    fun getRefundAsResult(
        request: GetRefundRequest
    ): CompletableFuture<ApiResult<Refund, GetRefundError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/v2/payments/refunds/{refund_id}"),
            templateParams = listOf(TemplateParam("refund_id", request.refundId)),
            queryParams = emptyList(),
            headerParams =
                listOf(
                    HeaderParam("PayPal-Mock-Response", request.payPalMockResponse),
                    HeaderParam("PayPal-Auth-Assertion", request.payPalAuthAssertion),
                ),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<Refund>(),
            errorType = GetRefundError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Reauthorize authorized payment
     *
     * Reauthorizes an authorized PayPal account payment, by ID. To ensure that funds are still
     * available, reauthorize a payment after its initial three-day honor period expires. Within the
     * 29-day authorization period, you can issue multiple re-authorizations after the honor period
     * expires. If 30 days have transpired since the date of the original authorization, you must
     * create an authorized payment instead of reauthorizing the original authorized payment. A
     * reauthorized payment itself has a new honor period of three days. You can reauthorize an
     * authorized payment from 4 to 29 days after the 3-day honor period. The allowed amount depends
     * on context and geography, for example in US it is up to 115% of the original authorized
     * amount, not to exceed an increase of $75 USD. Supports only the `amount` request parameter.
     */
    fun reauthorizePayment(
        request: ReauthorizePaymentRequest
    ): CompletableFuture<PaymentAuthorization> =
        rawClient.executeAsync(
            urlTemplate =
                server.default_("/v2/payments/authorizations/{authorization_id}/reauthorize"),
            templateParams = listOf(TemplateParam("authorization_id", request.authorizationId)),
            queryParams = emptyList(),
            headerParams =
                listOf(
                    HeaderParam("PayPal-Request-Id", request.payPalRequestId),
                    HeaderParam("Prefer", request.prefer),
                    HeaderParam("PayPal-Auth-Assertion", request.payPalAuthAssertion),
                ),
            method = HttpMethod.POST,
            requestType = request.body?.let { JsonRequest.of(it) } ?: EmptyBody,
            responseType = JsonResponse.of<PaymentAuthorization>(),
            errorType = ReauthorizePaymentError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Reauthorize authorized payment
     *
     * Reauthorizes an authorized PayPal account payment, by ID. To ensure that funds are still
     * available, reauthorize a payment after its initial three-day honor period expires. Within the
     * 29-day authorization period, you can issue multiple re-authorizations after the honor period
     * expires. If 30 days have transpired since the date of the original authorization, you must
     * create an authorized payment instead of reauthorizing the original authorized payment. A
     * reauthorized payment itself has a new honor period of three days. You can reauthorize an
     * authorized payment from 4 to 29 days after the 3-day honor period. The allowed amount depends
     * on context and geography, for example in US it is up to 115% of the original authorized
     * amount, not to exceed an increase of $75 USD. Supports only the `amount` request parameter.
     */
    fun reauthorizePaymentAsResult(
        request: ReauthorizePaymentRequest
    ): CompletableFuture<ApiResult<PaymentAuthorization, ReauthorizePaymentError>> =
        rawClient.executeResultAsync(
            urlTemplate =
                server.default_("/v2/payments/authorizations/{authorization_id}/reauthorize"),
            templateParams = listOf(TemplateParam("authorization_id", request.authorizationId)),
            queryParams = emptyList(),
            headerParams =
                listOf(
                    HeaderParam("PayPal-Request-Id", request.payPalRequestId),
                    HeaderParam("Prefer", request.prefer),
                    HeaderParam("PayPal-Auth-Assertion", request.payPalAuthAssertion),
                ),
            method = HttpMethod.POST,
            requestType = request.body?.let { JsonRequest.of(it) } ?: EmptyBody,
            responseType = JsonResponse.of<PaymentAuthorization>(),
            errorType = ReauthorizePaymentError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Refund captured payment
     *
     * Refunds a captured payment, by ID. For a full refund, include an empty payload in the JSON
     * request body. For a partial refund, include an amount object in the JSON request body.
     */
    fun refundCapturedPayment(request: RefundCapturedPaymentRequest): CompletableFuture<Refund> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/v2/payments/captures/{capture_id}/refund"),
            templateParams = listOf(TemplateParam("capture_id", request.captureId)),
            queryParams = emptyList(),
            headerParams =
                listOf(
                    HeaderParam("PayPal-Mock-Response", request.payPalMockResponse),
                    HeaderParam("PayPal-Request-Id", request.payPalRequestId),
                    HeaderParam("Prefer", request.prefer),
                    HeaderParam("PayPal-Auth-Assertion", request.payPalAuthAssertion),
                ),
            method = HttpMethod.POST,
            requestType = request.body?.let { JsonRequest.of(it) } ?: EmptyBody,
            responseType = JsonResponse.of<Refund>(),
            errorType = RefundCapturedPaymentError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Refund captured payment
     *
     * Refunds a captured payment, by ID. For a full refund, include an empty payload in the JSON
     * request body. For a partial refund, include an amount object in the JSON request body.
     */
    fun refundCapturedPaymentAsResult(
        request: RefundCapturedPaymentRequest
    ): CompletableFuture<ApiResult<Refund, RefundCapturedPaymentError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/v2/payments/captures/{capture_id}/refund"),
            templateParams = listOf(TemplateParam("capture_id", request.captureId)),
            queryParams = emptyList(),
            headerParams =
                listOf(
                    HeaderParam("PayPal-Mock-Response", request.payPalMockResponse),
                    HeaderParam("PayPal-Request-Id", request.payPalRequestId),
                    HeaderParam("Prefer", request.prefer),
                    HeaderParam("PayPal-Auth-Assertion", request.payPalAuthAssertion),
                ),
            method = HttpMethod.POST,
            requestType = request.body?.let { JsonRequest.of(it) } ?: EmptyBody,
            responseType = JsonResponse.of<Refund>(),
            errorType = RefundCapturedPaymentError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Void authorized payment
     *
     * Voids, or cancels, an authorized payment, by ID. You cannot void an authorized payment that
     * has been fully captured.
     */
    fun voidPayment(request: VoidPaymentRequest): CompletableFuture<PaymentAuthorization> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/v2/payments/authorizations/{authorization_id}/void"),
            templateParams = listOf(TemplateParam("authorization_id", request.authorizationId)),
            queryParams = emptyList(),
            headerParams =
                listOf(
                    HeaderParam("PayPal-Mock-Response", request.payPalMockResponse),
                    HeaderParam("PayPal-Auth-Assertion", request.payPalAuthAssertion),
                    HeaderParam("PayPal-Request-Id", request.payPalRequestId),
                    HeaderParam("Prefer", request.prefer),
                ),
            method = HttpMethod.POST,
            requestType = EmptyBody,
            responseType = JsonResponse.of<PaymentAuthorization>(),
            errorType = VoidPaymentError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Void authorized payment
     *
     * Voids, or cancels, an authorized payment, by ID. You cannot void an authorized payment that
     * has been fully captured.
     */
    fun voidPaymentAsResult(
        request: VoidPaymentRequest
    ): CompletableFuture<ApiResult<PaymentAuthorization, VoidPaymentError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/v2/payments/authorizations/{authorization_id}/void"),
            templateParams = listOf(TemplateParam("authorization_id", request.authorizationId)),
            queryParams = emptyList(),
            headerParams =
                listOf(
                    HeaderParam("PayPal-Mock-Response", request.payPalMockResponse),
                    HeaderParam("PayPal-Auth-Assertion", request.payPalAuthAssertion),
                    HeaderParam("PayPal-Request-Id", request.payPalRequestId),
                    HeaderParam("Prefer", request.prefer),
                ),
            method = HttpMethod.POST,
            requestType = EmptyBody,
            responseType = JsonResponse.of<PaymentAuthorization>(),
            errorType = VoidPaymentError.errorType,
            auth = auth.oauth2,
        )
}
