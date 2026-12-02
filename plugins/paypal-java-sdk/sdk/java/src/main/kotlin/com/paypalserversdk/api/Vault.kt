package com.paypalserversdk.api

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
import com.paypalserversdk.errors.CreatePaymentTokenError
import com.paypalserversdk.errors.CreateSetupTokenError
import com.paypalserversdk.errors.DeletePaymentTokenError
import com.paypalserversdk.errors.GetPaymentTokenError
import com.paypalserversdk.errors.GetSetupTokenError
import com.paypalserversdk.errors.ListCustomerPaymentTokensError
import com.paypalserversdk.models.CustomerVaultPaymentTokensResponse
import com.paypalserversdk.models.PaymentTokenResponse
import com.paypalserversdk.models.SetupTokenResponse
import com.paypalserversdk.requests.CreatePaymentTokenRequest
import com.paypalserversdk.requests.CreateSetupTokenRequest
import com.paypalserversdk.requests.DeletePaymentTokenRequest
import com.paypalserversdk.requests.GetPaymentTokenRequest
import com.paypalserversdk.requests.GetSetupTokenRequest
import com.paypalserversdk.requests.ListCustomerPaymentTokensRequest

/** Use the `/vault` resource to create, retrieve, and delete payment and setup tokens. */
class Vault
internal constructor(
    private val rawClient: RawClient,
    private val server: Server,
    private val auth: AuthSchemes,
) {

    /**
     * Create payment token for a given payment source
     *
     * Creates a Payment Token from the given payment source and adds it to the Vault of the
     * associated customer.
     */
    fun createPaymentToken(request: CreatePaymentTokenRequest): PaymentTokenResponse =
        rawClient.execute(
            urlTemplate = server.default_("/v3/vault/payment-tokens"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = listOf(HeaderParam("PayPal-Request-Id", request.payPalRequestId)),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<PaymentTokenResponse>(),
            errorType = CreatePaymentTokenError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Create payment token for a given payment source
     *
     * Creates a Payment Token from the given payment source and adds it to the Vault of the
     * associated customer.
     */
    fun createPaymentTokenAsResult(
        request: CreatePaymentTokenRequest
    ): ApiResult<PaymentTokenResponse, CreatePaymentTokenError> =
        rawClient.executeResult(
            urlTemplate = server.default_("/v3/vault/payment-tokens"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = listOf(HeaderParam("PayPal-Request-Id", request.payPalRequestId)),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<PaymentTokenResponse>(),
            errorType = CreatePaymentTokenError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Create a setup token
     *
     * Creates a Setup Token from the given payment source and adds it to the Vault of the
     * associated customer.
     */
    fun createSetupToken(request: CreateSetupTokenRequest): SetupTokenResponse =
        rawClient.execute(
            urlTemplate = server.default_("/v3/vault/setup-tokens"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = listOf(HeaderParam("PayPal-Request-Id", request.payPalRequestId)),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<SetupTokenResponse>(),
            errorType = CreateSetupTokenError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Create a setup token
     *
     * Creates a Setup Token from the given payment source and adds it to the Vault of the
     * associated customer.
     */
    fun createSetupTokenAsResult(
        request: CreateSetupTokenRequest
    ): ApiResult<SetupTokenResponse, CreateSetupTokenError> =
        rawClient.executeResult(
            urlTemplate = server.default_("/v3/vault/setup-tokens"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams = listOf(HeaderParam("PayPal-Request-Id", request.payPalRequestId)),
            method = HttpMethod.POST,
            requestType = JsonRequest.of(request.body),
            responseType = JsonResponse.of<SetupTokenResponse>(),
            errorType = CreateSetupTokenError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Delete payment token
     *
     * Delete the payment token associated with the payment token id.
     */
    fun deletePaymentToken(request: DeletePaymentTokenRequest) {
        rawClient.execute(
            urlTemplate = server.default_("/v3/vault/payment-tokens/{id}"),
            templateParams = listOf(TemplateParam("id", request.id)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.DELETE,
            requestType = EmptyBody,
            responseType = VoidResponse,
            errorType = DeletePaymentTokenError.errorType,
            auth = auth.oauth2,
        )
    }

    /**
     * Delete payment token
     *
     * Delete the payment token associated with the payment token id.
     */
    fun deletePaymentTokenAsResult(
        request: DeletePaymentTokenRequest
    ): ApiResult<Void?, DeletePaymentTokenError> =
        rawClient.executeResult(
            urlTemplate = server.default_("/v3/vault/payment-tokens/{id}"),
            templateParams = listOf(TemplateParam("id", request.id)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.DELETE,
            requestType = EmptyBody,
            responseType = VoidResponse,
            errorType = DeletePaymentTokenError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Retrieve a payment token
     *
     * Returns a readable representation of vaulted payment source associated with the payment token
     * id.
     */
    fun getPaymentToken(request: GetPaymentTokenRequest): PaymentTokenResponse =
        rawClient.execute(
            urlTemplate = server.default_("/v3/vault/payment-tokens/{id}"),
            templateParams = listOf(TemplateParam("id", request.id)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<PaymentTokenResponse>(),
            errorType = GetPaymentTokenError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Retrieve a payment token
     *
     * Returns a readable representation of vaulted payment source associated with the payment token
     * id.
     */
    fun getPaymentTokenAsResult(
        request: GetPaymentTokenRequest
    ): ApiResult<PaymentTokenResponse, GetPaymentTokenError> =
        rawClient.executeResult(
            urlTemplate = server.default_("/v3/vault/payment-tokens/{id}"),
            templateParams = listOf(TemplateParam("id", request.id)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<PaymentTokenResponse>(),
            errorType = GetPaymentTokenError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Retrieve a setup token
     *
     * Returns a readable representation of temporarily vaulted payment source associated with the
     * setup token id.
     */
    fun getSetupToken(request: GetSetupTokenRequest): SetupTokenResponse =
        rawClient.execute(
            urlTemplate = server.default_("/v3/vault/setup-tokens/{id}"),
            templateParams = listOf(TemplateParam("id", request.id)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<SetupTokenResponse>(),
            errorType = GetSetupTokenError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Retrieve a setup token
     *
     * Returns a readable representation of temporarily vaulted payment source associated with the
     * setup token id.
     */
    fun getSetupTokenAsResult(
        request: GetSetupTokenRequest
    ): ApiResult<SetupTokenResponse, GetSetupTokenError> =
        rawClient.executeResult(
            urlTemplate = server.default_("/v3/vault/setup-tokens/{id}"),
            templateParams = listOf(TemplateParam("id", request.id)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<SetupTokenResponse>(),
            errorType = GetSetupTokenError.errorType,
            auth = auth.oauth2,
        )

    /**
     * List all payment tokens
     *
     * Returns all payment tokens for a customer.
     */
    fun listCustomerPaymentTokens(
        request: ListCustomerPaymentTokensRequest
    ): CustomerVaultPaymentTokensResponse =
        rawClient.execute(
            urlTemplate = server.default_("/v3/vault/payment-tokens"),
            templateParams = emptyList(),
            queryParams =
                listOf(
                    Param("customer_id", request.customerId),
                    Param("page_size", request.pageSize),
                    Param("page", request.page),
                    Param("total_required", request.totalRequired),
                ),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<CustomerVaultPaymentTokensResponse>(),
            errorType = ListCustomerPaymentTokensError.errorType,
            auth = auth.oauth2,
        )

    /**
     * List all payment tokens
     *
     * Returns all payment tokens for a customer.
     */
    fun listCustomerPaymentTokensAsResult(
        request: ListCustomerPaymentTokensRequest
    ): ApiResult<CustomerVaultPaymentTokensResponse, ListCustomerPaymentTokensError> =
        rawClient.executeResult(
            urlTemplate = server.default_("/v3/vault/payment-tokens"),
            templateParams = emptyList(),
            queryParams =
                listOf(
                    Param("customer_id", request.customerId),
                    Param("page_size", request.pageSize),
                    Param("page", request.page),
                    Param("total_required", request.totalRequired),
                ),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<CustomerVaultPaymentTokensResponse>(),
            errorType = ListCustomerPaymentTokensError.errorType,
            auth = auth.oauth2,
        )
}
