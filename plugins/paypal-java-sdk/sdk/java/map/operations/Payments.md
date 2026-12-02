<!-- Generated file — do not edit; regenerated with the SDK. -->

# Payments — operations

Accessor: `client.payments()` · Async: `client.async().payments()` · Source: `src/main/kotlin/com/paypalserversdk/api/Payments.kt` · Async source: `src/main/kotlin/com/paypalserversdk/api/async/AsyncPayments.kt` · 7 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### captureAuthorizedPayment

- **Route**: `POST /v2/payments/authorizations/{authorization_id}/capture`
- **Auth**: `oauth2`
- **Signature**: `CapturedPayment captureAuthorizedPayment(CaptureAuthorizedPaymentRequest request)`
  - builder: `CaptureAuthorizedPaymentRequest.builder().authorizationId(…).build()`
  - optional: `.payPalMockResponse(…)` · `.payPalRequestId(…)` · `.prefer(…)` · `.payPalAuthAssertion(…)` · `.body(…)`
- **Result**: `ApiResult<CapturedPayment, CaptureAuthorizedPaymentError> captureAuthorizedPaymentAsResult(CaptureAuthorizedPaymentRequest request)`
- **Error**: `CaptureAuthorizedPaymentException` holding `CaptureAuthorizedPaymentError` — **Case A (typed)**
- **Error accessors**: `Optional<Error> error()` [400, 401, 403, 404, 409, 422] · `Optional<RawError> noContent()` [500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `CaptureAuthorizedPaymentRequest` | `src/main/kotlin/com/paypalserversdk/requests/CaptureAuthorizedPaymentRequest.kt` |
| `CaptureRequest` | `src/main/kotlin/com/paypalserversdk/models/CaptureRequest.kt` |
| `CapturedPayment` | `src/main/kotlin/com/paypalserversdk/models/CapturedPayment.kt` |
| `CaptureAuthorizedPaymentError` | `src/main/kotlin/com/paypalserversdk/errors/CaptureAuthorizedPaymentError.kt` |
| `CaptureAuthorizedPaymentException` | `src/main/kotlin/com/paypalserversdk/errors/CaptureAuthorizedPaymentError.kt` |
| `Error` | `src/main/kotlin/com/paypalserversdk/models/Error.kt` |

### getAuthorizedPayment

- **Route**: `GET /v2/payments/authorizations/{authorization_id}`
- **Auth**: `oauth2`
- **Signature**: `PaymentAuthorization getAuthorizedPayment(GetAuthorizedPaymentRequest request)`
  - builder: `GetAuthorizedPaymentRequest.builder().authorizationId(…).build()`
  - optional: `.payPalMockResponse(…)` · `.payPalAuthAssertion(…)`
- **Result**: `ApiResult<PaymentAuthorization, GetAuthorizedPaymentError> getAuthorizedPaymentAsResult(GetAuthorizedPaymentRequest request)`
- **Error**: `GetAuthorizedPaymentException` holding `GetAuthorizedPaymentError` — **Case A (typed)**
- **Error accessors**: `Optional<Error> error()` [401, 403, 404] · `Optional<RawError> noContent()` [500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `GetAuthorizedPaymentRequest` | `src/main/kotlin/com/paypalserversdk/requests/GetAuthorizedPaymentRequest.kt` |
| `PaymentAuthorization` | `src/main/kotlin/com/paypalserversdk/models/PaymentAuthorization.kt` |
| `GetAuthorizedPaymentError` | `src/main/kotlin/com/paypalserversdk/errors/GetAuthorizedPaymentError.kt` |
| `GetAuthorizedPaymentException` | `src/main/kotlin/com/paypalserversdk/errors/GetAuthorizedPaymentError.kt` |
| `Error` | `src/main/kotlin/com/paypalserversdk/models/Error.kt` |

### getCapturedPayment

- **Route**: `GET /v2/payments/captures/{capture_id}`
- **Auth**: `oauth2`
- **Signature**: `CapturedPayment getCapturedPayment(GetCapturedPaymentRequest request)`
  - builder: `GetCapturedPaymentRequest.builder().captureId(…).build()`
  - optional: `.payPalMockResponse(…)`
- **Result**: `ApiResult<CapturedPayment, GetCapturedPaymentError> getCapturedPaymentAsResult(GetCapturedPaymentRequest request)`
- **Error**: `GetCapturedPaymentException` holding `GetCapturedPaymentError` — **Case A (typed)**
- **Error accessors**: `Optional<Error> error()` [401, 403, 404] · `Optional<RawError> noContent()` [500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `GetCapturedPaymentRequest` | `src/main/kotlin/com/paypalserversdk/requests/GetCapturedPaymentRequest.kt` |
| `CapturedPayment` | `src/main/kotlin/com/paypalserversdk/models/CapturedPayment.kt` |
| `GetCapturedPaymentError` | `src/main/kotlin/com/paypalserversdk/errors/GetCapturedPaymentError.kt` |
| `GetCapturedPaymentException` | `src/main/kotlin/com/paypalserversdk/errors/GetCapturedPaymentError.kt` |
| `Error` | `src/main/kotlin/com/paypalserversdk/models/Error.kt` |

### getRefund

- **Route**: `GET /v2/payments/refunds/{refund_id}`
- **Auth**: `oauth2`
- **Signature**: `Refund getRefund(GetRefundRequest request)`
  - builder: `GetRefundRequest.builder().refundId(…).build()`
  - optional: `.payPalMockResponse(…)` · `.payPalAuthAssertion(…)`
- **Result**: `ApiResult<Refund, GetRefundError> getRefundAsResult(GetRefundRequest request)`
- **Error**: `GetRefundException` holding `GetRefundError` — **Case A (typed)**
- **Error accessors**: `Optional<Error> error()` [401, 403, 404] · `Optional<RawError> noContent()` [500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `GetRefundRequest` | `src/main/kotlin/com/paypalserversdk/requests/GetRefundRequest.kt` |
| `Refund` | `src/main/kotlin/com/paypalserversdk/models/Refund.kt` |
| `GetRefundError` | `src/main/kotlin/com/paypalserversdk/errors/GetRefundError.kt` |
| `GetRefundException` | `src/main/kotlin/com/paypalserversdk/errors/GetRefundError.kt` |
| `Error` | `src/main/kotlin/com/paypalserversdk/models/Error.kt` |

### reauthorizePayment

- **Route**: `POST /v2/payments/authorizations/{authorization_id}/reauthorize`
- **Auth**: `oauth2`
- **Signature**: `PaymentAuthorization reauthorizePayment(ReauthorizePaymentRequest request)`
  - builder: `ReauthorizePaymentRequest.builder().authorizationId(…).build()`
  - optional: `.payPalRequestId(…)` · `.prefer(…)` · `.payPalAuthAssertion(…)` · `.body(…)`
- **Result**: `ApiResult<PaymentAuthorization, ReauthorizePaymentError> reauthorizePaymentAsResult(ReauthorizePaymentRequest request)`
- **Error**: `ReauthorizePaymentException` holding `ReauthorizePaymentError` — **Case A (typed)**
- **Error accessors**: `Optional<Error> error()` [400, 401, 403, 404, 422] · `Optional<RawError> noContent()` [500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ReauthorizePaymentRequest` | `src/main/kotlin/com/paypalserversdk/requests/ReauthorizePaymentRequest.kt` |
| `ReauthorizeRequest` | `src/main/kotlin/com/paypalserversdk/models/ReauthorizeRequest.kt` |
| `PaymentAuthorization` | `src/main/kotlin/com/paypalserversdk/models/PaymentAuthorization.kt` |
| `ReauthorizePaymentError` | `src/main/kotlin/com/paypalserversdk/errors/ReauthorizePaymentError.kt` |
| `ReauthorizePaymentException` | `src/main/kotlin/com/paypalserversdk/errors/ReauthorizePaymentError.kt` |
| `Error` | `src/main/kotlin/com/paypalserversdk/models/Error.kt` |

### refundCapturedPayment

- **Route**: `POST /v2/payments/captures/{capture_id}/refund`
- **Auth**: `oauth2`
- **Signature**: `Refund refundCapturedPayment(RefundCapturedPaymentRequest request)`
  - builder: `RefundCapturedPaymentRequest.builder().captureId(…).build()`
  - optional: `.payPalMockResponse(…)` · `.payPalRequestId(…)` · `.prefer(…)` · `.payPalAuthAssertion(…)` · `.body(…)`
- **Result**: `ApiResult<Refund, RefundCapturedPaymentError> refundCapturedPaymentAsResult(RefundCapturedPaymentRequest request)`
- **Error**: `RefundCapturedPaymentException` holding `RefundCapturedPaymentError` — **Case A (typed)**
- **Error accessors**: `Optional<Error> error()` [400, 401, 403, 404, 409, 422] · `Optional<RawError> noContent()` [500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `RefundCapturedPaymentRequest` | `src/main/kotlin/com/paypalserversdk/requests/RefundCapturedPaymentRequest.kt` |
| `RefundRequest` | `src/main/kotlin/com/paypalserversdk/models/RefundRequest.kt` |
| `Refund` | `src/main/kotlin/com/paypalserversdk/models/Refund.kt` |
| `RefundCapturedPaymentError` | `src/main/kotlin/com/paypalserversdk/errors/RefundCapturedPaymentError.kt` |
| `RefundCapturedPaymentException` | `src/main/kotlin/com/paypalserversdk/errors/RefundCapturedPaymentError.kt` |
| `Error` | `src/main/kotlin/com/paypalserversdk/models/Error.kt` |

### voidPayment

- **Route**: `POST /v2/payments/authorizations/{authorization_id}/void`
- **Auth**: `oauth2`
- **Signature**: `PaymentAuthorization voidPayment(VoidPaymentRequest request)`
  - builder: `VoidPaymentRequest.builder().authorizationId(…).build()`
  - optional: `.payPalMockResponse(…)` · `.payPalAuthAssertion(…)` · `.payPalRequestId(…)` · `.prefer(…)`
- **Result**: `ApiResult<PaymentAuthorization, VoidPaymentError> voidPaymentAsResult(VoidPaymentRequest request)`
- **Error**: `VoidPaymentException` holding `VoidPaymentError` — **Case A (typed)**
- **Error accessors**: `Optional<Error> error()` [401, 403, 404, 409, 422] · `Optional<RawError> noContent()` [500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `VoidPaymentRequest` | `src/main/kotlin/com/paypalserversdk/requests/VoidPaymentRequest.kt` |
| `PaymentAuthorization` | `src/main/kotlin/com/paypalserversdk/models/PaymentAuthorization.kt` |
| `VoidPaymentError` | `src/main/kotlin/com/paypalserversdk/errors/VoidPaymentError.kt` |
| `VoidPaymentException` | `src/main/kotlin/com/paypalserversdk/errors/VoidPaymentError.kt` |
| `Error` | `src/main/kotlin/com/paypalserversdk/models/Error.kt` |

