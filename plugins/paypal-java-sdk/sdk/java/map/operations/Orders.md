<!-- Generated file — do not edit; regenerated with the SDK. -->

# Orders — operations

Accessor: `client.orders()` · Async: `client.async().orders()` · Source: `src/main/kotlin/com/paypalserversdk/api/Orders.kt` · Async source: `src/main/kotlin/com/paypalserversdk/api/async/AsyncOrders.kt` · 8 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### authorizeOrder

- **Route**: `POST /v2/checkout/orders/{id}/authorize`
- **Auth**: `oauth2`
- **Signature**: `OrderAuthorizeResponse authorizeOrder(AuthorizeOrderRequest request)`
  - builder: `AuthorizeOrderRequest.builder().id(…).build()`
  - optional: `.payPalMockResponse(…)` · `.payPalRequestId(…)` · `.prefer(…)` · `.payPalClientMetadataId(…)` · `.payPalAuthAssertion(…)` · `.body(…)`
- **Result**: `ApiResult<OrderAuthorizeResponse, AuthorizeOrderError> authorizeOrderAsResult(AuthorizeOrderRequest request)`
- **Error**: `AuthorizeOrderException` holding `AuthorizeOrderError` — **Case A (typed)**
- **Error accessors**: `Optional<Error> error()` [400, 401, 403, 404, 422, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `AuthorizeOrderRequest` | `src/main/kotlin/com/paypalserversdk/requests/AuthorizeOrderRequest.kt` |
| `OrderAuthorizeRequest` | `src/main/kotlin/com/paypalserversdk/models/OrderAuthorizeRequest.kt` |
| `OrderAuthorizeResponse` | `src/main/kotlin/com/paypalserversdk/models/OrderAuthorizeResponse.kt` |
| `AuthorizeOrderError` | `src/main/kotlin/com/paypalserversdk/errors/AuthorizeOrderError.kt` |
| `AuthorizeOrderException` | `src/main/kotlin/com/paypalserversdk/errors/AuthorizeOrderError.kt` |
| `Error` | `src/main/kotlin/com/paypalserversdk/models/Error.kt` |

### captureOrder

- **Route**: `POST /v2/checkout/orders/{id}/capture`
- **Auth**: `oauth2`
- **Signature**: `Order captureOrder(CaptureOrderRequest request)`
  - builder: `CaptureOrderRequest.builder().id(…).build()`
  - optional: `.payPalMockResponse(…)` · `.payPalRequestId(…)` · `.prefer(…)` · `.payPalClientMetadataId(…)` · `.payPalAuthAssertion(…)` · `.body(…)`
- **Result**: `ApiResult<Order, CaptureOrderError> captureOrderAsResult(CaptureOrderRequest request)`
- **Error**: `CaptureOrderException` holding `CaptureOrderError` — **Case A (typed)**
- **Error accessors**: `Optional<Error> error()` [400, 401, 403, 404, 422, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `CaptureOrderRequest` | `src/main/kotlin/com/paypalserversdk/requests/CaptureOrderRequest.kt` |
| `OrderCaptureRequest` | `src/main/kotlin/com/paypalserversdk/models/OrderCaptureRequest.kt` |
| `Order` | `src/main/kotlin/com/paypalserversdk/models/Order.kt` |
| `CaptureOrderError` | `src/main/kotlin/com/paypalserversdk/errors/CaptureOrderError.kt` |
| `CaptureOrderException` | `src/main/kotlin/com/paypalserversdk/errors/CaptureOrderError.kt` |
| `Error` | `src/main/kotlin/com/paypalserversdk/models/Error.kt` |

### confirmOrder

- **Route**: `POST /v2/checkout/orders/{id}/confirm-payment-source`
- **Auth**: `oauth2`
- **Signature**: `Order confirmOrder(ConfirmOrderOperationRequest request)`
  - builder: `ConfirmOrderOperationRequest.builder().id(…).build()`
  - optional: `.payPalClientMetadataId(…)` · `.payPalAuthAssertion(…)` · `.prefer(…)` · `.body(…)`
- **Result**: `ApiResult<Order, ConfirmOrderError> confirmOrderAsResult(ConfirmOrderOperationRequest request)`
- **Error**: `ConfirmOrderException` holding `ConfirmOrderError` — **Case A (typed)**
- **Error accessors**: `Optional<Error> error()` [400, 403, 422, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ConfirmOrderOperationRequest` | `src/main/kotlin/com/paypalserversdk/requests/ConfirmOrderOperationRequest.kt` |
| `ConfirmOrderRequest` | `src/main/kotlin/com/paypalserversdk/models/ConfirmOrderRequest.kt` |
| `Order` | `src/main/kotlin/com/paypalserversdk/models/Order.kt` |
| `ConfirmOrderError` | `src/main/kotlin/com/paypalserversdk/errors/ConfirmOrderError.kt` |
| `ConfirmOrderException` | `src/main/kotlin/com/paypalserversdk/errors/ConfirmOrderError.kt` |
| `Error` | `src/main/kotlin/com/paypalserversdk/models/Error.kt` |

### createOrder

- **Route**: `POST /v2/checkout/orders`
- **Auth**: `oauth2`
- **Signature**: `Order createOrder(CreateOrderRequest request)`
  - builder: `CreateOrderRequest.builder().body(…).build()`
  - optional: `.payPalMockResponse(…)` · `.payPalRequestId(…)` · `.payPalPartnerAttributionId(…)` · `.payPalClientMetadataId(…)` · `.prefer(…)` · `.payPalAuthAssertion(…)`
- **Result**: `ApiResult<Order, CreateOrderError> createOrderAsResult(CreateOrderRequest request)`
- **Error**: `CreateOrderException` holding `CreateOrderError` — **Case A (typed)**
- **Error accessors**: `Optional<Error> error()` [400, 401, 422] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `CreateOrderRequest` | `src/main/kotlin/com/paypalserversdk/requests/CreateOrderRequest.kt` |
| `OrderRequest` | `src/main/kotlin/com/paypalserversdk/models/OrderRequest.kt` |
| `Order` | `src/main/kotlin/com/paypalserversdk/models/Order.kt` |
| `CreateOrderError` | `src/main/kotlin/com/paypalserversdk/errors/CreateOrderError.kt` |
| `CreateOrderException` | `src/main/kotlin/com/paypalserversdk/errors/CreateOrderError.kt` |
| `Error` | `src/main/kotlin/com/paypalserversdk/models/Error.kt` |

### createOrderTracking

- **Route**: `POST /v2/checkout/orders/{id}/track`
- **Auth**: `oauth2`
- **Signature**: `Order createOrderTracking(CreateOrderTrackingRequest request)`
  - builder: `CreateOrderTrackingRequest.builder().id(…).body(…).build()`
  - optional: `.payPalAuthAssertion(…)`
- **Result**: `ApiResult<Order, CreateOrderTrackingError> createOrderTrackingAsResult(CreateOrderTrackingRequest request)`
- **Error**: `CreateOrderTrackingException` holding `CreateOrderTrackingError` — **Case A (typed)**
- **Error accessors**: `Optional<Error> error()` [400, 403, 404, 422, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `CreateOrderTrackingRequest` | `src/main/kotlin/com/paypalserversdk/requests/CreateOrderTrackingRequest.kt` |
| `OrderTrackerRequest` | `src/main/kotlin/com/paypalserversdk/models/OrderTrackerRequest.kt` |
| `Order` | `src/main/kotlin/com/paypalserversdk/models/Order.kt` |
| `CreateOrderTrackingError` | `src/main/kotlin/com/paypalserversdk/errors/CreateOrderTrackingError.kt` |
| `CreateOrderTrackingException` | `src/main/kotlin/com/paypalserversdk/errors/CreateOrderTrackingError.kt` |
| `Error` | `src/main/kotlin/com/paypalserversdk/models/Error.kt` |

### getOrder

- **Route**: `GET /v2/checkout/orders/{id}`
- **Auth**: `oauth2`
- **Signature**: `Order getOrder(GetOrderRequest request)`
  - builder: `GetOrderRequest.builder().id(…).build()`
  - optional: `.fields(…)` · `.payPalMockResponse(…)` · `.payPalAuthAssertion(…)`
- **Result**: `ApiResult<Order, GetOrderError> getOrderAsResult(GetOrderRequest request)`
- **Error**: `GetOrderException` holding `GetOrderError` — **Case A (typed)**
- **Error accessors**: `Optional<Error> error()` [401, 404] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `GetOrderRequest` | `src/main/kotlin/com/paypalserversdk/requests/GetOrderRequest.kt` |
| `Order` | `src/main/kotlin/com/paypalserversdk/models/Order.kt` |
| `GetOrderError` | `src/main/kotlin/com/paypalserversdk/errors/GetOrderError.kt` |
| `GetOrderException` | `src/main/kotlin/com/paypalserversdk/errors/GetOrderError.kt` |
| `Error` | `src/main/kotlin/com/paypalserversdk/models/Error.kt` |

### patchOrder

- **Route**: `PATCH /v2/checkout/orders/{id}`
- **Auth**: `oauth2`
- **Signature**: `void patchOrder(PatchOrderRequest request)`
  - builder: `PatchOrderRequest.builder().id(…).build()`
  - optional: `.payPalMockResponse(…)` · `.payPalAuthAssertion(…)` · `.body(…)`
- **Result**: `ApiResult<Void, PatchOrderError> patchOrderAsResult(PatchOrderRequest request)`
- **Error**: `PatchOrderException` holding `PatchOrderError` — **Case A (typed)**
- **Error accessors**: `Optional<Error> error()` [400, 401, 404, 422] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `PatchOrderRequest` | `src/main/kotlin/com/paypalserversdk/requests/PatchOrderRequest.kt` |
| `Patch` | `src/main/kotlin/com/paypalserversdk/models/Patch.kt` |
| `PatchOrderError` | `src/main/kotlin/com/paypalserversdk/errors/PatchOrderError.kt` |
| `PatchOrderException` | `src/main/kotlin/com/paypalserversdk/errors/PatchOrderError.kt` |
| `Error` | `src/main/kotlin/com/paypalserversdk/models/Error.kt` |

### updateOrderTracking

- **Route**: `PATCH /v2/checkout/orders/{id}/trackers/{tracker_id}`
- **Auth**: `oauth2`
- **Signature**: `void updateOrderTracking(UpdateOrderTrackingRequest request)`
  - builder: `UpdateOrderTrackingRequest.builder().id(…).trackerId(…).build()`
  - optional: `.payPalAuthAssertion(…)` · `.body(…)`
- **Result**: `ApiResult<Void, UpdateOrderTrackingError> updateOrderTrackingAsResult(UpdateOrderTrackingRequest request)`
- **Error**: `UpdateOrderTrackingException` holding `UpdateOrderTrackingError` — **Case A (typed)**
- **Error accessors**: `Optional<Error> error()` [400, 403, 404, 422, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `UpdateOrderTrackingRequest` | `src/main/kotlin/com/paypalserversdk/requests/UpdateOrderTrackingRequest.kt` |
| `Patch` | `src/main/kotlin/com/paypalserversdk/models/Patch.kt` |
| `UpdateOrderTrackingError` | `src/main/kotlin/com/paypalserversdk/errors/UpdateOrderTrackingError.kt` |
| `UpdateOrderTrackingException` | `src/main/kotlin/com/paypalserversdk/errors/UpdateOrderTrackingError.kt` |
| `Error` | `src/main/kotlin/com/paypalserversdk/models/Error.kt` |

