<!-- Generated file — do not edit; regenerated with the SDK. -->

# Subscriptions — operations

Accessor: `client.subscriptions()` · Async: `client.async().subscriptions()` · Source: `src/main/kotlin/com/paypalserversdk/api/Subscriptions.kt` · Async source: `src/main/kotlin/com/paypalserversdk/api/async/AsyncSubscriptions.kt` · 17 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### activateBillingPlan

- **Route**: `POST /v1/billing/plans/{id}/activate`
- **Auth**: `oauth2`
- **Signature**: `void activateBillingPlan(ActivateBillingPlanRequest request)`
  - builder: `ActivateBillingPlanRequest.builder().id(…).build()`
- **Result**: `ApiResult<Void, ActivateBillingPlanError> activateBillingPlanAsResult(ActivateBillingPlanRequest request)`
- **Error**: `ActivateBillingPlanException` holding `ActivateBillingPlanError` — **Case A (typed)**
- **Error accessors**: `Optional<SubscriptionError> subscriptionError()` [401, 403, 404, 422, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ActivateBillingPlanRequest` | `src/main/kotlin/com/paypalserversdk/requests/ActivateBillingPlanRequest.kt` |
| `ActivateBillingPlanError` | `src/main/kotlin/com/paypalserversdk/errors/ActivateBillingPlanError.kt` |
| `ActivateBillingPlanException` | `src/main/kotlin/com/paypalserversdk/errors/ActivateBillingPlanError.kt` |
| `SubscriptionError` | `src/main/kotlin/com/paypalserversdk/models/SubscriptionError.kt` |

### activateSubscription

- **Route**: `POST /v1/billing/subscriptions/{id}/activate`
- **Auth**: `oauth2`
- **Signature**: `void activateSubscription(ActivateSubscriptionOperationRequest request)`
  - builder: `ActivateSubscriptionOperationRequest.builder().id(…).build()`
  - optional: `.body(…)`
- **Result**: `ApiResult<Void, ActivateSubscriptionError> activateSubscriptionAsResult(ActivateSubscriptionOperationRequest request)`
- **Error**: `ActivateSubscriptionException` holding `ActivateSubscriptionError` — **Case A (typed)**
- **Error accessors**: `Optional<SubscriptionError> subscriptionError()` [400, 401, 403, 404, 422, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ActivateSubscriptionOperationRequest` | `src/main/kotlin/com/paypalserversdk/requests/ActivateSubscriptionOperationRequest.kt` |
| `ActivateSubscriptionRequest` | `src/main/kotlin/com/paypalserversdk/models/ActivateSubscriptionRequest.kt` |
| `ActivateSubscriptionError` | `src/main/kotlin/com/paypalserversdk/errors/ActivateSubscriptionError.kt` |
| `ActivateSubscriptionException` | `src/main/kotlin/com/paypalserversdk/errors/ActivateSubscriptionError.kt` |
| `SubscriptionError` | `src/main/kotlin/com/paypalserversdk/models/SubscriptionError.kt` |

### cancelSubscription

- **Route**: `POST /v1/billing/subscriptions/{id}/cancel`
- **Auth**: `oauth2`
- **Signature**: `void cancelSubscription(CancelSubscriptionOperationRequest request)`
  - builder: `CancelSubscriptionOperationRequest.builder().id(…).build()`
  - optional: `.body(…)`
- **Result**: `ApiResult<Void, CancelSubscriptionError> cancelSubscriptionAsResult(CancelSubscriptionOperationRequest request)`
- **Error**: `CancelSubscriptionException` holding `CancelSubscriptionError` — **Case A (typed)**
- **Error accessors**: `Optional<SubscriptionError> subscriptionError()` [400, 401, 403, 404, 422, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `CancelSubscriptionOperationRequest` | `src/main/kotlin/com/paypalserversdk/requests/CancelSubscriptionOperationRequest.kt` |
| `CancelSubscriptionRequest` | `src/main/kotlin/com/paypalserversdk/models/CancelSubscriptionRequest.kt` |
| `CancelSubscriptionError` | `src/main/kotlin/com/paypalserversdk/errors/CancelSubscriptionError.kt` |
| `CancelSubscriptionException` | `src/main/kotlin/com/paypalserversdk/errors/CancelSubscriptionError.kt` |
| `SubscriptionError` | `src/main/kotlin/com/paypalserversdk/models/SubscriptionError.kt` |

### captureSubscription

- **Route**: `POST /v1/billing/subscriptions/{id}/capture`
- **Auth**: `oauth2`
- **Signature**: `SubscriptionTransactionDetails captureSubscription(CaptureSubscriptionOperationRequest request)`
  - builder: `CaptureSubscriptionOperationRequest.builder().id(…).build()`
  - optional: `.payPalRequestId(…)` · `.body(…)`
- **Result**: `ApiResult<SubscriptionTransactionDetails, CaptureSubscriptionError> captureSubscriptionAsResult(CaptureSubscriptionOperationRequest request)`
- **Error**: `CaptureSubscriptionException` holding `CaptureSubscriptionError` — **Case A (typed)**
- **Error accessors**: `Optional<SubscriptionError> subscriptionError()` [400, 401, 403, 404, 422, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `CaptureSubscriptionOperationRequest` | `src/main/kotlin/com/paypalserversdk/requests/CaptureSubscriptionOperationRequest.kt` |
| `CaptureSubscriptionRequest` | `src/main/kotlin/com/paypalserversdk/models/CaptureSubscriptionRequest.kt` |
| `SubscriptionTransactionDetails` | `src/main/kotlin/com/paypalserversdk/models/SubscriptionTransactionDetails.kt` |
| `CaptureSubscriptionError` | `src/main/kotlin/com/paypalserversdk/errors/CaptureSubscriptionError.kt` |
| `CaptureSubscriptionException` | `src/main/kotlin/com/paypalserversdk/errors/CaptureSubscriptionError.kt` |
| `SubscriptionError` | `src/main/kotlin/com/paypalserversdk/models/SubscriptionError.kt` |

### createBillingPlan

- **Route**: `POST /v1/billing/plans`
- **Auth**: `oauth2`
- **Signature**: `BillingPlan createBillingPlan(CreateBillingPlanRequest request)`
  - builder: `CreateBillingPlanRequest.builder().build()`
  - optional: `.prefer(…)` · `.payPalRequestId(…)` · `.body(…)`
- **Result**: `ApiResult<BillingPlan, CreateBillingPlanError> createBillingPlanAsResult(CreateBillingPlanRequest request)`
- **Error**: `CreateBillingPlanException` holding `CreateBillingPlanError` — **Case A (typed)**
- **Error accessors**: `Optional<SubscriptionError> subscriptionError()` [400, 401, 403, 422, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `CreateBillingPlanRequest` | `src/main/kotlin/com/paypalserversdk/requests/CreateBillingPlanRequest.kt` |
| `PlanRequest` | `src/main/kotlin/com/paypalserversdk/models/PlanRequest.kt` |
| `BillingPlan` | `src/main/kotlin/com/paypalserversdk/models/BillingPlan.kt` |
| `CreateBillingPlanError` | `src/main/kotlin/com/paypalserversdk/errors/CreateBillingPlanError.kt` |
| `CreateBillingPlanException` | `src/main/kotlin/com/paypalserversdk/errors/CreateBillingPlanError.kt` |
| `SubscriptionError` | `src/main/kotlin/com/paypalserversdk/models/SubscriptionError.kt` |

### createSubscription

- **Route**: `POST /v1/billing/subscriptions`
- **Auth**: `oauth2`
- **Signature**: `Subscription createSubscription(CreateSubscriptionOperationRequest request)`
  - builder: `CreateSubscriptionOperationRequest.builder().build()`
  - optional: `.prefer(…)` · `.payPalRequestId(…)` · `.payPalClientMetadataId(…)` · `.body(…)`
- **Result**: `ApiResult<Subscription, CreateSubscriptionError> createSubscriptionAsResult(CreateSubscriptionOperationRequest request)`
- **Error**: `CreateSubscriptionException` holding `CreateSubscriptionError` — **Case A (typed)**
- **Error accessors**: `Optional<SubscriptionError> subscriptionError()` [400, 401, 403, 422, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `CreateSubscriptionOperationRequest` | `src/main/kotlin/com/paypalserversdk/requests/CreateSubscriptionOperationRequest.kt` |
| `CreateSubscriptionRequest` | `src/main/kotlin/com/paypalserversdk/models/CreateSubscriptionRequest.kt` |
| `Subscription` | `src/main/kotlin/com/paypalserversdk/models/Subscription.kt` |
| `CreateSubscriptionError` | `src/main/kotlin/com/paypalserversdk/errors/CreateSubscriptionError.kt` |
| `CreateSubscriptionException` | `src/main/kotlin/com/paypalserversdk/errors/CreateSubscriptionError.kt` |
| `SubscriptionError` | `src/main/kotlin/com/paypalserversdk/models/SubscriptionError.kt` |

### deactivateBillingPlan

- **Route**: `POST /v1/billing/plans/{id}/deactivate`
- **Auth**: `oauth2`
- **Signature**: `void deactivateBillingPlan(DeactivateBillingPlanRequest request)`
  - builder: `DeactivateBillingPlanRequest.builder().id(…).build()`
- **Result**: `ApiResult<Void, DeactivateBillingPlanError> deactivateBillingPlanAsResult(DeactivateBillingPlanRequest request)`
- **Error**: `DeactivateBillingPlanException` holding `DeactivateBillingPlanError` — **Case A (typed)**
- **Error accessors**: `Optional<SubscriptionError> subscriptionError()` [401, 403, 404, 422, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `DeactivateBillingPlanRequest` | `src/main/kotlin/com/paypalserversdk/requests/DeactivateBillingPlanRequest.kt` |
| `DeactivateBillingPlanError` | `src/main/kotlin/com/paypalserversdk/errors/DeactivateBillingPlanError.kt` |
| `DeactivateBillingPlanException` | `src/main/kotlin/com/paypalserversdk/errors/DeactivateBillingPlanError.kt` |
| `SubscriptionError` | `src/main/kotlin/com/paypalserversdk/models/SubscriptionError.kt` |

### getBillingPlan

- **Route**: `GET /v1/billing/plans/{id}`
- **Auth**: `oauth2`
- **Signature**: `BillingPlan getBillingPlan(GetBillingPlanRequest request)`
  - builder: `GetBillingPlanRequest.builder().id(…).build()`
- **Result**: `ApiResult<BillingPlan, GetBillingPlanError> getBillingPlanAsResult(GetBillingPlanRequest request)`
- **Error**: `GetBillingPlanException` holding `GetBillingPlanError` — **Case A (typed)**
- **Error accessors**: `Optional<SubscriptionError> subscriptionError()` [401, 403, 404, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `GetBillingPlanRequest` | `src/main/kotlin/com/paypalserversdk/requests/GetBillingPlanRequest.kt` |
| `BillingPlan` | `src/main/kotlin/com/paypalserversdk/models/BillingPlan.kt` |
| `GetBillingPlanError` | `src/main/kotlin/com/paypalserversdk/errors/GetBillingPlanError.kt` |
| `GetBillingPlanException` | `src/main/kotlin/com/paypalserversdk/errors/GetBillingPlanError.kt` |
| `SubscriptionError` | `src/main/kotlin/com/paypalserversdk/models/SubscriptionError.kt` |

### getSubscription

- **Route**: `GET /v1/billing/subscriptions/{id}`
- **Auth**: `oauth2`
- **Signature**: `Subscription getSubscription(GetSubscriptionRequest request)`
  - builder: `GetSubscriptionRequest.builder().id(…).build()`
  - optional: `.fields(…)`
- **Result**: `ApiResult<Subscription, GetSubscriptionError> getSubscriptionAsResult(GetSubscriptionRequest request)`
- **Error**: `GetSubscriptionException` holding `GetSubscriptionError` — **Case A (typed)**
- **Error accessors**: `Optional<SubscriptionError> subscriptionError()` [401, 403, 404, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `GetSubscriptionRequest` | `src/main/kotlin/com/paypalserversdk/requests/GetSubscriptionRequest.kt` |
| `Subscription` | `src/main/kotlin/com/paypalserversdk/models/Subscription.kt` |
| `GetSubscriptionError` | `src/main/kotlin/com/paypalserversdk/errors/GetSubscriptionError.kt` |
| `GetSubscriptionException` | `src/main/kotlin/com/paypalserversdk/errors/GetSubscriptionError.kt` |
| `SubscriptionError` | `src/main/kotlin/com/paypalserversdk/models/SubscriptionError.kt` |

### listBillingPlans

- **Route**: `GET /v1/billing/plans`
- **Auth**: `oauth2`
- **Signature**: `PlanCollection listBillingPlans(ListBillingPlansRequest request)`
  - builder: `ListBillingPlansRequest.builder().build()`
  - optional: `.productId(…)` · `.pageSize(…)` · `.page(…)` · `.totalRequired(…)` · `.prefer(…)`
- **Result**: `ApiResult<PlanCollection, ListBillingPlansError> listBillingPlansAsResult(ListBillingPlansRequest request)`
- **Error**: `ListBillingPlansException` holding `ListBillingPlansError` — **Case A (typed)**
- **Error accessors**: `Optional<SubscriptionError> subscriptionError()` [400, 401, 403, 404, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ListBillingPlansRequest` | `src/main/kotlin/com/paypalserversdk/requests/ListBillingPlansRequest.kt` |
| `PlanCollection` | `src/main/kotlin/com/paypalserversdk/models/PlanCollection.kt` |
| `ListBillingPlansError` | `src/main/kotlin/com/paypalserversdk/errors/ListBillingPlansError.kt` |
| `ListBillingPlansException` | `src/main/kotlin/com/paypalserversdk/errors/ListBillingPlansError.kt` |
| `SubscriptionError` | `src/main/kotlin/com/paypalserversdk/models/SubscriptionError.kt` |

### listSubscriptionTransactions

- **Route**: `GET /v1/billing/subscriptions/{id}/transactions`
- **Auth**: `oauth2`
- **Signature**: `TransactionsList listSubscriptionTransactions(ListSubscriptionTransactionsRequest request)`
  - builder: `ListSubscriptionTransactionsRequest.builder().id(…).startTime(…).endTime(…).build()`
- **Result**: `ApiResult<TransactionsList, ListSubscriptionTransactionsError> listSubscriptionTransactionsAsResult(ListSubscriptionTransactionsRequest request)`
- **Error**: `ListSubscriptionTransactionsException` holding `ListSubscriptionTransactionsError` — **Case A (typed)**
- **Error accessors**: `Optional<SubscriptionError> subscriptionError()` [400, 401, 403, 404, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ListSubscriptionTransactionsRequest` | `src/main/kotlin/com/paypalserversdk/requests/ListSubscriptionTransactionsRequest.kt` |
| `TransactionsList` | `src/main/kotlin/com/paypalserversdk/models/TransactionsList.kt` |
| `ListSubscriptionTransactionsError` | `src/main/kotlin/com/paypalserversdk/errors/ListSubscriptionTransactionsError.kt` |
| `ListSubscriptionTransactionsException` | `src/main/kotlin/com/paypalserversdk/errors/ListSubscriptionTransactionsError.kt` |
| `SubscriptionError` | `src/main/kotlin/com/paypalserversdk/models/SubscriptionError.kt` |

### listSubscriptions

- **Route**: `GET /v1/billing/subscriptions`
- **Auth**: `oauth2`
- **Signature**: `SubscriptionCollection listSubscriptions(ListSubscriptionsRequest request)`
  - builder: `ListSubscriptionsRequest.builder().build()`
  - optional: `.planIds(…)` · `.statuses(…)` · `.createdAfter(…)` · `.createdBefore(…)` · `.statusUpdatedBefore(…)` · `.statusUpdatedAfter(…)` · `.filter(…)` · `.pageSize(…)` · `.page(…)` · `.customerIds(…)`
- **Result**: `ApiResult<SubscriptionCollection, ListSubscriptionsError> listSubscriptionsAsResult(ListSubscriptionsRequest request)`
- **Error**: `ListSubscriptionsException` holding `ListSubscriptionsError` — **Case A (typed)**
- **Error accessors**: `Optional<SubscriptionError> subscriptionError()` [400, 401, 403, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ListSubscriptionsRequest` | `src/main/kotlin/com/paypalserversdk/requests/ListSubscriptionsRequest.kt` |
| `SubscriptionCollection` | `src/main/kotlin/com/paypalserversdk/models/SubscriptionCollection.kt` |
| `ListSubscriptionsError` | `src/main/kotlin/com/paypalserversdk/errors/ListSubscriptionsError.kt` |
| `ListSubscriptionsException` | `src/main/kotlin/com/paypalserversdk/errors/ListSubscriptionsError.kt` |
| `SubscriptionError` | `src/main/kotlin/com/paypalserversdk/models/SubscriptionError.kt` |

### patchBillingPlan

- **Route**: `PATCH /v1/billing/plans/{id}`
- **Auth**: `oauth2`
- **Signature**: `void patchBillingPlan(PatchBillingPlanRequest request)`
  - builder: `PatchBillingPlanRequest.builder().id(…).build()`
  - optional: `.body(…)`
- **Result**: `ApiResult<Void, PatchBillingPlanError> patchBillingPlanAsResult(PatchBillingPlanRequest request)`
- **Error**: `PatchBillingPlanException` holding `PatchBillingPlanError` — **Case A (typed)**
- **Error accessors**: `Optional<SubscriptionError> subscriptionError()` [400, 401, 403, 404, 422, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `PatchBillingPlanRequest` | `src/main/kotlin/com/paypalserversdk/requests/PatchBillingPlanRequest.kt` |
| `Patch` | `src/main/kotlin/com/paypalserversdk/models/Patch.kt` |
| `PatchBillingPlanError` | `src/main/kotlin/com/paypalserversdk/errors/PatchBillingPlanError.kt` |
| `PatchBillingPlanException` | `src/main/kotlin/com/paypalserversdk/errors/PatchBillingPlanError.kt` |
| `SubscriptionError` | `src/main/kotlin/com/paypalserversdk/models/SubscriptionError.kt` |

### patchSubscription

- **Route**: `PATCH /v1/billing/subscriptions/{id}`
- **Auth**: `oauth2`
- **Signature**: `void patchSubscription(PatchSubscriptionRequest request)`
  - builder: `PatchSubscriptionRequest.builder().id(…).build()`
  - optional: `.body(…)`
- **Result**: `ApiResult<Void, PatchSubscriptionError> patchSubscriptionAsResult(PatchSubscriptionRequest request)`
- **Error**: `PatchSubscriptionException` holding `PatchSubscriptionError` — **Case A (typed)**
- **Error accessors**: `Optional<SubscriptionError> subscriptionError()` [400, 401, 403, 404, 422, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `PatchSubscriptionRequest` | `src/main/kotlin/com/paypalserversdk/requests/PatchSubscriptionRequest.kt` |
| `Patch` | `src/main/kotlin/com/paypalserversdk/models/Patch.kt` |
| `PatchSubscriptionError` | `src/main/kotlin/com/paypalserversdk/errors/PatchSubscriptionError.kt` |
| `PatchSubscriptionException` | `src/main/kotlin/com/paypalserversdk/errors/PatchSubscriptionError.kt` |
| `SubscriptionError` | `src/main/kotlin/com/paypalserversdk/models/SubscriptionError.kt` |

### reviseSubscription

- **Route**: `POST /v1/billing/subscriptions/{id}/revise`
- **Auth**: `oauth2`
- **Signature**: `ModifySubscriptionResponse reviseSubscription(ReviseSubscriptionRequest request)`
  - builder: `ReviseSubscriptionRequest.builder().id(…).build()`
  - optional: `.body(…)`
- **Result**: `ApiResult<ModifySubscriptionResponse, ReviseSubscriptionError> reviseSubscriptionAsResult(ReviseSubscriptionRequest request)`
- **Error**: `ReviseSubscriptionException` holding `ReviseSubscriptionError` — **Case A (typed)**
- **Error accessors**: `Optional<SubscriptionError> subscriptionError()` [400, 401, 403, 404, 422, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ReviseSubscriptionRequest` | `src/main/kotlin/com/paypalserversdk/requests/ReviseSubscriptionRequest.kt` |
| `ModifySubscriptionRequest` | `src/main/kotlin/com/paypalserversdk/models/ModifySubscriptionRequest.kt` |
| `ModifySubscriptionResponse` | `src/main/kotlin/com/paypalserversdk/models/ModifySubscriptionResponse.kt` |
| `ReviseSubscriptionError` | `src/main/kotlin/com/paypalserversdk/errors/ReviseSubscriptionError.kt` |
| `ReviseSubscriptionException` | `src/main/kotlin/com/paypalserversdk/errors/ReviseSubscriptionError.kt` |
| `SubscriptionError` | `src/main/kotlin/com/paypalserversdk/models/SubscriptionError.kt` |

### suspendSubscription

- **Route**: `POST /v1/billing/subscriptions/{id}/suspend`
- **Auth**: `oauth2`
- **Signature**: `void suspendSubscription(SuspendSubscriptionRequest request)`
  - builder: `SuspendSubscriptionRequest.builder().id(…).build()`
  - optional: `.body(…)`
- **Result**: `ApiResult<Void, SuspendSubscriptionError> suspendSubscriptionAsResult(SuspendSubscriptionRequest request)`
- **Error**: `SuspendSubscriptionException` holding `SuspendSubscriptionError` — **Case A (typed)**
- **Error accessors**: `Optional<SubscriptionError> subscriptionError()` [400, 401, 403, 404, 422, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SuspendSubscriptionRequest` | `src/main/kotlin/com/paypalserversdk/requests/SuspendSubscriptionRequest.kt` |
| `SuspendSubscription` | `src/main/kotlin/com/paypalserversdk/models/SuspendSubscription.kt` |
| `SuspendSubscriptionError` | `src/main/kotlin/com/paypalserversdk/errors/SuspendSubscriptionError.kt` |
| `SuspendSubscriptionException` | `src/main/kotlin/com/paypalserversdk/errors/SuspendSubscriptionError.kt` |
| `SubscriptionError` | `src/main/kotlin/com/paypalserversdk/models/SubscriptionError.kt` |

### updateBillingPlanPricingSchemes

- **Route**: `POST /v1/billing/plans/{id}/update-pricing-schemes`
- **Auth**: `oauth2`
- **Signature**: `void updateBillingPlanPricingSchemes(UpdateBillingPlanPricingSchemesRequest request)`
  - builder: `UpdateBillingPlanPricingSchemesRequest.builder().id(…).build()`
  - optional: `.body(…)`
- **Result**: `ApiResult<Void, UpdateBillingPlanPricingSchemesError> updateBillingPlanPricingSchemesAsResult(UpdateBillingPlanPricingSchemesRequest request)`
- **Error**: `UpdateBillingPlanPricingSchemesException` holding `UpdateBillingPlanPricingSchemesError` — **Case A (typed)**
- **Error accessors**: `Optional<SubscriptionError> subscriptionError()` [400, 401, 403, 404, 422, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `UpdateBillingPlanPricingSchemesRequest` | `src/main/kotlin/com/paypalserversdk/requests/UpdateBillingPlanPricingSchemesRequest.kt` |
| `UpdatePricingSchemesRequest` | `src/main/kotlin/com/paypalserversdk/models/UpdatePricingSchemesRequest.kt` |
| `UpdateBillingPlanPricingSchemesError` | `src/main/kotlin/com/paypalserversdk/errors/UpdateBillingPlanPricingSchemesError.kt` |
| `UpdateBillingPlanPricingSchemesException` | `src/main/kotlin/com/paypalserversdk/errors/UpdateBillingPlanPricingSchemesError.kt` |
| `SubscriptionError` | `src/main/kotlin/com/paypalserversdk/models/SubscriptionError.kt` |

