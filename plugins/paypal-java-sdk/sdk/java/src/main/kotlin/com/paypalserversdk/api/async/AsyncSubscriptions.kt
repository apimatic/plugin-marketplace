package com.paypalserversdk.api.async

import com.paypalserversdk.AuthSchemes
import com.paypalserversdk.Server
import com.paypalserversdk.core.RawClient
import com.paypalserversdk.core.http.HttpMethod
import com.paypalserversdk.core.models.ApiResult
import com.paypalserversdk.core.models.HeaderParam
import com.paypalserversdk.core.models.Param
import com.paypalserversdk.core.models.SerializationFormat
import com.paypalserversdk.core.models.TemplateParam
import com.paypalserversdk.core.request.EmptyBody
import com.paypalserversdk.core.request.JsonRequest
import com.paypalserversdk.core.response.JsonResponse
import com.paypalserversdk.core.response.VoidResponse
import com.paypalserversdk.errors.ActivateBillingPlanError
import com.paypalserversdk.errors.ActivateSubscriptionError
import com.paypalserversdk.errors.CancelSubscriptionError
import com.paypalserversdk.errors.CaptureSubscriptionError
import com.paypalserversdk.errors.CreateBillingPlanError
import com.paypalserversdk.errors.CreateSubscriptionError
import com.paypalserversdk.errors.DeactivateBillingPlanError
import com.paypalserversdk.errors.GetBillingPlanError
import com.paypalserversdk.errors.GetSubscriptionError
import com.paypalserversdk.errors.ListBillingPlansError
import com.paypalserversdk.errors.ListSubscriptionTransactionsError
import com.paypalserversdk.errors.ListSubscriptionsError
import com.paypalserversdk.errors.PatchBillingPlanError
import com.paypalserversdk.errors.PatchSubscriptionError
import com.paypalserversdk.errors.ReviseSubscriptionError
import com.paypalserversdk.errors.SuspendSubscriptionError
import com.paypalserversdk.errors.UpdateBillingPlanPricingSchemesError
import com.paypalserversdk.models.BillingPlan
import com.paypalserversdk.models.ModifySubscriptionResponse
import com.paypalserversdk.models.PlanCollection
import com.paypalserversdk.models.Subscription
import com.paypalserversdk.models.SubscriptionCollection
import com.paypalserversdk.models.SubscriptionTransactionDetails
import com.paypalserversdk.models.TransactionsList
import com.paypalserversdk.requests.ActivateBillingPlanRequest
import com.paypalserversdk.requests.ActivateSubscriptionOperationRequest
import com.paypalserversdk.requests.CancelSubscriptionOperationRequest
import com.paypalserversdk.requests.CaptureSubscriptionOperationRequest
import com.paypalserversdk.requests.CreateBillingPlanRequest
import com.paypalserversdk.requests.CreateSubscriptionOperationRequest
import com.paypalserversdk.requests.DeactivateBillingPlanRequest
import com.paypalserversdk.requests.GetBillingPlanRequest
import com.paypalserversdk.requests.GetSubscriptionRequest
import com.paypalserversdk.requests.ListBillingPlansRequest
import com.paypalserversdk.requests.ListSubscriptionTransactionsRequest
import com.paypalserversdk.requests.ListSubscriptionsRequest
import com.paypalserversdk.requests.PatchBillingPlanRequest
import com.paypalserversdk.requests.PatchSubscriptionRequest
import com.paypalserversdk.requests.ReviseSubscriptionRequest
import com.paypalserversdk.requests.SuspendSubscriptionRequest
import com.paypalserversdk.requests.UpdateBillingPlanPricingSchemesRequest
import java.util.concurrent.CompletableFuture

/**
 * Use the `/subscriptions` resource to create, update, retrieve, and cancel subscriptions and their
 * associated plans.
 */
class AsyncSubscriptions
internal constructor(
    private val rawClient: RawClient,
    private val server: Server,
    private val auth: AuthSchemes,
) {

    /**
     * Activate plan
     *
     * Activates a plan, by ID.
     */
    fun activateBillingPlan(request: ActivateBillingPlanRequest): CompletableFuture<Void?> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/v1/billing/plans/{id}/activate"),
            templateParams = listOf(TemplateParam("id", request.id)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = EmptyBody,
            responseType = VoidResponse,
            errorType = ActivateBillingPlanError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Activate plan
     *
     * Activates a plan, by ID.
     */
    fun activateBillingPlanAsResult(
        request: ActivateBillingPlanRequest
    ): CompletableFuture<ApiResult<Void?, ActivateBillingPlanError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/v1/billing/plans/{id}/activate"),
            templateParams = listOf(TemplateParam("id", request.id)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = EmptyBody,
            responseType = VoidResponse,
            errorType = ActivateBillingPlanError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Activate subscription
     *
     * Activates the subscription.
     */
    fun activateSubscription(
        request: ActivateSubscriptionOperationRequest
    ): CompletableFuture<Void?> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/v1/billing/subscriptions/{id}/activate"),
            templateParams = listOf(TemplateParam("id", request.id)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = request.body?.let { JsonRequest.of(it) } ?: EmptyBody,
            responseType = VoidResponse,
            errorType = ActivateSubscriptionError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Activate subscription
     *
     * Activates the subscription.
     */
    fun activateSubscriptionAsResult(
        request: ActivateSubscriptionOperationRequest
    ): CompletableFuture<ApiResult<Void?, ActivateSubscriptionError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/v1/billing/subscriptions/{id}/activate"),
            templateParams = listOf(TemplateParam("id", request.id)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = request.body?.let { JsonRequest.of(it) } ?: EmptyBody,
            responseType = VoidResponse,
            errorType = ActivateSubscriptionError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Cancel subscription
     *
     * Cancels the subscription.
     */
    fun cancelSubscription(request: CancelSubscriptionOperationRequest): CompletableFuture<Void?> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/v1/billing/subscriptions/{id}/cancel"),
            templateParams = listOf(TemplateParam("id", request.id)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = request.body?.let { JsonRequest.of(it) } ?: EmptyBody,
            responseType = VoidResponse,
            errorType = CancelSubscriptionError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Cancel subscription
     *
     * Cancels the subscription.
     */
    fun cancelSubscriptionAsResult(
        request: CancelSubscriptionOperationRequest
    ): CompletableFuture<ApiResult<Void?, CancelSubscriptionError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/v1/billing/subscriptions/{id}/cancel"),
            templateParams = listOf(TemplateParam("id", request.id)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = request.body?.let { JsonRequest.of(it) } ?: EmptyBody,
            responseType = VoidResponse,
            errorType = CancelSubscriptionError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Capture authorized payment on subscription
     *
     * Captures an authorized payment from the subscriber on the subscription.
     */
    fun captureSubscription(
        request: CaptureSubscriptionOperationRequest
    ): CompletableFuture<SubscriptionTransactionDetails> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/v1/billing/subscriptions/{id}/capture"),
            templateParams = listOf(TemplateParam("id", request.id)),
            queryParams = emptyList(),
            headerParams = listOf(HeaderParam("PayPal-Request-Id", request.payPalRequestId)),
            method = HttpMethod.POST,
            requestType = request.body?.let { JsonRequest.of(it) } ?: EmptyBody,
            responseType = JsonResponse.of<SubscriptionTransactionDetails>(),
            errorType = CaptureSubscriptionError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Capture authorized payment on subscription
     *
     * Captures an authorized payment from the subscriber on the subscription.
     */
    fun captureSubscriptionAsResult(
        request: CaptureSubscriptionOperationRequest
    ): CompletableFuture<ApiResult<SubscriptionTransactionDetails, CaptureSubscriptionError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/v1/billing/subscriptions/{id}/capture"),
            templateParams = listOf(TemplateParam("id", request.id)),
            queryParams = emptyList(),
            headerParams = listOf(HeaderParam("PayPal-Request-Id", request.payPalRequestId)),
            method = HttpMethod.POST,
            requestType = request.body?.let { JsonRequest.of(it) } ?: EmptyBody,
            responseType = JsonResponse.of<SubscriptionTransactionDetails>(),
            errorType = CaptureSubscriptionError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Create plan
     *
     * Creates a plan that defines pricing and billing cycle details for subscriptions.
     */
    fun createBillingPlan(request: CreateBillingPlanRequest): CompletableFuture<BillingPlan> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/v1/billing/plans"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams =
                listOf(
                    HeaderParam("Prefer", request.prefer),
                    HeaderParam("PayPal-Request-Id", request.payPalRequestId),
                ),
            method = HttpMethod.POST,
            requestType = request.body?.let { JsonRequest.of(it) } ?: EmptyBody,
            responseType = JsonResponse.of<BillingPlan>(),
            errorType = CreateBillingPlanError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Create plan
     *
     * Creates a plan that defines pricing and billing cycle details for subscriptions.
     */
    fun createBillingPlanAsResult(
        request: CreateBillingPlanRequest
    ): CompletableFuture<ApiResult<BillingPlan, CreateBillingPlanError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/v1/billing/plans"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams =
                listOf(
                    HeaderParam("Prefer", request.prefer),
                    HeaderParam("PayPal-Request-Id", request.payPalRequestId),
                ),
            method = HttpMethod.POST,
            requestType = request.body?.let { JsonRequest.of(it) } ?: EmptyBody,
            responseType = JsonResponse.of<BillingPlan>(),
            errorType = CreateBillingPlanError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Create subscription
     *
     * Creates a subscription.
     */
    fun createSubscription(
        request: CreateSubscriptionOperationRequest
    ): CompletableFuture<Subscription> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/v1/billing/subscriptions"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams =
                listOf(
                    HeaderParam("Prefer", request.prefer),
                    HeaderParam("PayPal-Request-Id", request.payPalRequestId),
                    HeaderParam("PayPal-Client-Metadata-Id", request.payPalClientMetadataId),
                ),
            method = HttpMethod.POST,
            requestType = request.body?.let { JsonRequest.of(it) } ?: EmptyBody,
            responseType = JsonResponse.of<Subscription>(),
            errorType = CreateSubscriptionError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Create subscription
     *
     * Creates a subscription.
     */
    fun createSubscriptionAsResult(
        request: CreateSubscriptionOperationRequest
    ): CompletableFuture<ApiResult<Subscription, CreateSubscriptionError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/v1/billing/subscriptions"),
            templateParams = emptyList(),
            queryParams = emptyList(),
            headerParams =
                listOf(
                    HeaderParam("Prefer", request.prefer),
                    HeaderParam("PayPal-Request-Id", request.payPalRequestId),
                    HeaderParam("PayPal-Client-Metadata-Id", request.payPalClientMetadataId),
                ),
            method = HttpMethod.POST,
            requestType = request.body?.let { JsonRequest.of(it) } ?: EmptyBody,
            responseType = JsonResponse.of<Subscription>(),
            errorType = CreateSubscriptionError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Deactivate plan
     *
     * Deactivates a plan, by ID.
     */
    fun deactivateBillingPlan(request: DeactivateBillingPlanRequest): CompletableFuture<Void?> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/v1/billing/plans/{id}/deactivate"),
            templateParams = listOf(TemplateParam("id", request.id)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = EmptyBody,
            responseType = VoidResponse,
            errorType = DeactivateBillingPlanError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Deactivate plan
     *
     * Deactivates a plan, by ID.
     */
    fun deactivateBillingPlanAsResult(
        request: DeactivateBillingPlanRequest
    ): CompletableFuture<ApiResult<Void?, DeactivateBillingPlanError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/v1/billing/plans/{id}/deactivate"),
            templateParams = listOf(TemplateParam("id", request.id)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = EmptyBody,
            responseType = VoidResponse,
            errorType = DeactivateBillingPlanError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Show plan details
     *
     * Shows details for a plan, by ID.
     */
    fun getBillingPlan(request: GetBillingPlanRequest): CompletableFuture<BillingPlan> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/v1/billing/plans/{id}"),
            templateParams = listOf(TemplateParam("id", request.id)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<BillingPlan>(),
            errorType = GetBillingPlanError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Show plan details
     *
     * Shows details for a plan, by ID.
     */
    fun getBillingPlanAsResult(
        request: GetBillingPlanRequest
    ): CompletableFuture<ApiResult<BillingPlan, GetBillingPlanError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/v1/billing/plans/{id}"),
            templateParams = listOf(TemplateParam("id", request.id)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<BillingPlan>(),
            errorType = GetBillingPlanError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Show subscription details
     *
     * Shows details for a subscription, by ID.
     */
    fun getSubscription(request: GetSubscriptionRequest): CompletableFuture<Subscription> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/v1/billing/subscriptions/{id}"),
            templateParams = listOf(TemplateParam("id", request.id)),
            queryParams = listOf(Param("fields", request.fields)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<Subscription>(),
            errorType = GetSubscriptionError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Show subscription details
     *
     * Shows details for a subscription, by ID.
     */
    fun getSubscriptionAsResult(
        request: GetSubscriptionRequest
    ): CompletableFuture<ApiResult<Subscription, GetSubscriptionError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/v1/billing/subscriptions/{id}"),
            templateParams = listOf(TemplateParam("id", request.id)),
            queryParams = listOf(Param("fields", request.fields)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<Subscription>(),
            errorType = GetSubscriptionError.errorType,
            auth = auth.oauth2,
        )

    /**
     * List plans
     *
     * Lists billing plans.
     */
    fun listBillingPlans(request: ListBillingPlansRequest): CompletableFuture<PlanCollection> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/v1/billing/plans"),
            templateParams = emptyList(),
            queryParams =
                listOf(
                    Param("product_id", request.productId),
                    Param("page_size", request.pageSize),
                    Param("page", request.page),
                    Param("total_required", request.totalRequired),
                ),
            headerParams = listOf(HeaderParam("Prefer", request.prefer)),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<PlanCollection>(),
            errorType = ListBillingPlansError.errorType,
            auth = auth.oauth2,
        )

    /**
     * List plans
     *
     * Lists billing plans.
     */
    fun listBillingPlansAsResult(
        request: ListBillingPlansRequest
    ): CompletableFuture<ApiResult<PlanCollection, ListBillingPlansError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/v1/billing/plans"),
            templateParams = emptyList(),
            queryParams =
                listOf(
                    Param("product_id", request.productId),
                    Param("page_size", request.pageSize),
                    Param("page", request.page),
                    Param("total_required", request.totalRequired),
                ),
            headerParams = listOf(HeaderParam("Prefer", request.prefer)),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<PlanCollection>(),
            errorType = ListBillingPlansError.errorType,
            auth = auth.oauth2,
        )

    /**
     * List transactions for subscription
     *
     * Lists transactions for a subscription.
     */
    fun listSubscriptionTransactions(
        request: ListSubscriptionTransactionsRequest
    ): CompletableFuture<TransactionsList> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/v1/billing/subscriptions/{id}/transactions"),
            templateParams = listOf(TemplateParam("id", request.id)),
            queryParams =
                listOf(Param("start_time", request.startTime), Param("end_time", request.endTime)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<TransactionsList>(),
            errorType = ListSubscriptionTransactionsError.errorType,
            auth = auth.oauth2,
        )

    /**
     * List transactions for subscription
     *
     * Lists transactions for a subscription.
     */
    fun listSubscriptionTransactionsAsResult(
        request: ListSubscriptionTransactionsRequest
    ): CompletableFuture<ApiResult<TransactionsList, ListSubscriptionTransactionsError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/v1/billing/subscriptions/{id}/transactions"),
            templateParams = listOf(TemplateParam("id", request.id)),
            queryParams =
                listOf(Param("start_time", request.startTime), Param("end_time", request.endTime)),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<TransactionsList>(),
            errorType = ListSubscriptionTransactionsError.errorType,
            auth = auth.oauth2,
        )

    /**
     * List subscriptions
     *
     * List all subscriptions for merchant account.
     */
    fun listSubscriptions(
        request: ListSubscriptionsRequest
    ): CompletableFuture<SubscriptionCollection> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/v1/billing/subscriptions"),
            templateParams = emptyList(),
            queryParams =
                listOf(
                    Param("plan_ids", request.planIds),
                    Param("statuses", request.statuses),
                    Param("created_after", request.createdAfter),
                    Param("created_before", request.createdBefore),
                    Param("status_updated_before", request.statusUpdatedBefore),
                    Param("status_updated_after", request.statusUpdatedAfter),
                    Param("filter", request.filter),
                    Param("page_size", request.pageSize),
                    Param("page", request.page),
                    Param("customer_ids", request.customerIds, SerializationFormat.CSV),
                ),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<SubscriptionCollection>(),
            errorType = ListSubscriptionsError.errorType,
            auth = auth.oauth2,
        )

    /**
     * List subscriptions
     *
     * List all subscriptions for merchant account.
     */
    fun listSubscriptionsAsResult(
        request: ListSubscriptionsRequest
    ): CompletableFuture<ApiResult<SubscriptionCollection, ListSubscriptionsError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/v1/billing/subscriptions"),
            templateParams = emptyList(),
            queryParams =
                listOf(
                    Param("plan_ids", request.planIds),
                    Param("statuses", request.statuses),
                    Param("created_after", request.createdAfter),
                    Param("created_before", request.createdBefore),
                    Param("status_updated_before", request.statusUpdatedBefore),
                    Param("status_updated_after", request.statusUpdatedAfter),
                    Param("filter", request.filter),
                    Param("page_size", request.pageSize),
                    Param("page", request.page),
                    Param("customer_ids", request.customerIds, SerializationFormat.CSV),
                ),
            headerParams = emptyList(),
            method = HttpMethod.GET,
            requestType = EmptyBody,
            responseType = JsonResponse.of<SubscriptionCollection>(),
            errorType = ListSubscriptionsError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Update plan
     *
     * Updates a plan with the `CREATED` or `ACTIVE` status. For an `INACTIVE` plan, you can make
     * only status updates. You can patch these attributes and objects: Attribute or object
     * Operations description replace payment_preferences.auto_bill_outstanding replace
     * taxes.percentage replace payment_preferences.payment_failure_threshold replace
     * payment_preferences.setup_fee replace payment_preferences.setup_fee_failure_action replace
     * name replace
     */
    fun patchBillingPlan(request: PatchBillingPlanRequest): CompletableFuture<Void?> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/v1/billing/plans/{id}"),
            templateParams = listOf(TemplateParam("id", request.id)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.PATCH,
            requestType = request.body?.let { JsonRequest.of(it) } ?: EmptyBody,
            responseType = VoidResponse,
            errorType = PatchBillingPlanError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Update plan
     *
     * Updates a plan with the `CREATED` or `ACTIVE` status. For an `INACTIVE` plan, you can make
     * only status updates. You can patch these attributes and objects: Attribute or object
     * Operations description replace payment_preferences.auto_bill_outstanding replace
     * taxes.percentage replace payment_preferences.payment_failure_threshold replace
     * payment_preferences.setup_fee replace payment_preferences.setup_fee_failure_action replace
     * name replace
     */
    fun patchBillingPlanAsResult(
        request: PatchBillingPlanRequest
    ): CompletableFuture<ApiResult<Void?, PatchBillingPlanError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/v1/billing/plans/{id}"),
            templateParams = listOf(TemplateParam("id", request.id)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.PATCH,
            requestType = request.body?.let { JsonRequest.of(it) } ?: EmptyBody,
            responseType = VoidResponse,
            errorType = PatchBillingPlanError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Update subscription
     *
     * Updates a subscription which could be in ACTIVE or SUSPENDED status. You can override plan
     * level default attributes by providing customised values for plan path in the patch request.
     * You cannot update attributes that have already completed (Example - trial cycles can’t be
     * updated if completed). Once overridden, changes to plan resource will not impact
     * subscription. Any price update will not impact billing cycles within next 10 days (Applicable
     * only for subscriptions funded by PayPal account). Following are the fields eligible for
     * patch. Attribute or object Operations billing_info.outstanding_balance replace custom_id
     * add,replace plan.billing_cycles[@sequence==n]. pricing_scheme.fixed_price add,replace
     * plan.billing_cycles[@sequence==n]. pricing_scheme.tiers replace
     * plan.billing_cycles[@sequence==n]. total_cycles replace plan.payment_preferences.
     * auto_bill_outstanding replace plan.payment_preferences. payment_failure_threshold replace
     * plan.taxes.inclusive add,replace plan.taxes.percentage add,replace shipping_amount
     * add,replace start_time replace subscriber.shipping_address add,replace
     * subscriber.payment_source (for subscriptions funded by card payments) replace
     */
    fun patchSubscription(request: PatchSubscriptionRequest): CompletableFuture<Void?> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/v1/billing/subscriptions/{id}"),
            templateParams = listOf(TemplateParam("id", request.id)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.PATCH,
            requestType = request.body?.let { JsonRequest.of(it) } ?: EmptyBody,
            responseType = VoidResponse,
            errorType = PatchSubscriptionError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Update subscription
     *
     * Updates a subscription which could be in ACTIVE or SUSPENDED status. You can override plan
     * level default attributes by providing customised values for plan path in the patch request.
     * You cannot update attributes that have already completed (Example - trial cycles can’t be
     * updated if completed). Once overridden, changes to plan resource will not impact
     * subscription. Any price update will not impact billing cycles within next 10 days (Applicable
     * only for subscriptions funded by PayPal account). Following are the fields eligible for
     * patch. Attribute or object Operations billing_info.outstanding_balance replace custom_id
     * add,replace plan.billing_cycles[@sequence==n]. pricing_scheme.fixed_price add,replace
     * plan.billing_cycles[@sequence==n]. pricing_scheme.tiers replace
     * plan.billing_cycles[@sequence==n]. total_cycles replace plan.payment_preferences.
     * auto_bill_outstanding replace plan.payment_preferences. payment_failure_threshold replace
     * plan.taxes.inclusive add,replace plan.taxes.percentage add,replace shipping_amount
     * add,replace start_time replace subscriber.shipping_address add,replace
     * subscriber.payment_source (for subscriptions funded by card payments) replace
     */
    fun patchSubscriptionAsResult(
        request: PatchSubscriptionRequest
    ): CompletableFuture<ApiResult<Void?, PatchSubscriptionError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/v1/billing/subscriptions/{id}"),
            templateParams = listOf(TemplateParam("id", request.id)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.PATCH,
            requestType = request.body?.let { JsonRequest.of(it) } ?: EmptyBody,
            responseType = VoidResponse,
            errorType = PatchSubscriptionError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Revise plan or quantity of subscription
     *
     * Updates the quantity of the product or service in a subscription. You can also use this
     * method to switch the plan and update the `shipping_amount`, `shipping_address` values for the
     * subscription. This type of update requires the buyer's consent.
     */
    fun reviseSubscription(
        request: ReviseSubscriptionRequest
    ): CompletableFuture<ModifySubscriptionResponse> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/v1/billing/subscriptions/{id}/revise"),
            templateParams = listOf(TemplateParam("id", request.id)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = request.body?.let { JsonRequest.of(it) } ?: EmptyBody,
            responseType = JsonResponse.of<ModifySubscriptionResponse>(),
            errorType = ReviseSubscriptionError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Revise plan or quantity of subscription
     *
     * Updates the quantity of the product or service in a subscription. You can also use this
     * method to switch the plan and update the `shipping_amount`, `shipping_address` values for the
     * subscription. This type of update requires the buyer's consent.
     */
    fun reviseSubscriptionAsResult(
        request: ReviseSubscriptionRequest
    ): CompletableFuture<ApiResult<ModifySubscriptionResponse, ReviseSubscriptionError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/v1/billing/subscriptions/{id}/revise"),
            templateParams = listOf(TemplateParam("id", request.id)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = request.body?.let { JsonRequest.of(it) } ?: EmptyBody,
            responseType = JsonResponse.of<ModifySubscriptionResponse>(),
            errorType = ReviseSubscriptionError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Suspend subscription
     *
     * Suspends the subscription.
     */
    fun suspendSubscription(request: SuspendSubscriptionRequest): CompletableFuture<Void?> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/v1/billing/subscriptions/{id}/suspend"),
            templateParams = listOf(TemplateParam("id", request.id)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = request.body?.let { JsonRequest.of(it) } ?: EmptyBody,
            responseType = VoidResponse,
            errorType = SuspendSubscriptionError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Suspend subscription
     *
     * Suspends the subscription.
     */
    fun suspendSubscriptionAsResult(
        request: SuspendSubscriptionRequest
    ): CompletableFuture<ApiResult<Void?, SuspendSubscriptionError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/v1/billing/subscriptions/{id}/suspend"),
            templateParams = listOf(TemplateParam("id", request.id)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = request.body?.let { JsonRequest.of(it) } ?: EmptyBody,
            responseType = VoidResponse,
            errorType = SuspendSubscriptionError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Update pricing
     *
     * Updates pricing for a plan. For example, you can update a regular billing cycle from $5 per
     * month to $7 per month.
     */
    fun updateBillingPlanPricingSchemes(
        request: UpdateBillingPlanPricingSchemesRequest
    ): CompletableFuture<Void?> =
        rawClient.executeAsync(
            urlTemplate = server.default_("/v1/billing/plans/{id}/update-pricing-schemes"),
            templateParams = listOf(TemplateParam("id", request.id)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = request.body?.let { JsonRequest.of(it) } ?: EmptyBody,
            responseType = VoidResponse,
            errorType = UpdateBillingPlanPricingSchemesError.errorType,
            auth = auth.oauth2,
        )

    /**
     * Update pricing
     *
     * Updates pricing for a plan. For example, you can update a regular billing cycle from $5 per
     * month to $7 per month.
     */
    fun updateBillingPlanPricingSchemesAsResult(
        request: UpdateBillingPlanPricingSchemesRequest
    ): CompletableFuture<ApiResult<Void?, UpdateBillingPlanPricingSchemesError>> =
        rawClient.executeResultAsync(
            urlTemplate = server.default_("/v1/billing/plans/{id}/update-pricing-schemes"),
            templateParams = listOf(TemplateParam("id", request.id)),
            queryParams = emptyList(),
            headerParams = emptyList(),
            method = HttpMethod.POST,
            requestType = request.body?.let { JsonRequest.of(it) } ?: EmptyBody,
            responseType = VoidResponse,
            errorType = UpdateBillingPlanPricingSchemesError.errorType,
            auth = auth.oauth2,
        )
}
