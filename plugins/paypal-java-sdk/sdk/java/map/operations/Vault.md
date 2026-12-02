<!-- Generated file — do not edit; regenerated with the SDK. -->

# Vault — operations

Accessor: `client.vault()` · Async: `client.async().vault()` · Source: `src/main/kotlin/com/paypalserversdk/api/Vault.kt` · Async source: `src/main/kotlin/com/paypalserversdk/api/async/AsyncVault.kt` · 6 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### createPaymentToken

- **Route**: `POST /v3/vault/payment-tokens`
- **Auth**: `oauth2`
- **Signature**: `PaymentTokenResponse createPaymentToken(CreatePaymentTokenRequest request)`
  - builder: `CreatePaymentTokenRequest.builder().body(…).build()`
  - optional: `.payPalRequestId(…)`
- **Result**: `ApiResult<PaymentTokenResponse, CreatePaymentTokenError> createPaymentTokenAsResult(CreatePaymentTokenRequest request)`
- **Error**: `CreatePaymentTokenException` holding `CreatePaymentTokenError` — **Case A (typed)**
- **Error accessors**: `Optional<Error> error()` [400, 403, 404, 422, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `CreatePaymentTokenRequest` | `src/main/kotlin/com/paypalserversdk/requests/CreatePaymentTokenRequest.kt` |
| `PaymentTokenRequest` | `src/main/kotlin/com/paypalserversdk/models/PaymentTokenRequest.kt` |
| `PaymentTokenResponse` | `src/main/kotlin/com/paypalserversdk/models/PaymentTokenResponse.kt` |
| `CreatePaymentTokenError` | `src/main/kotlin/com/paypalserversdk/errors/CreatePaymentTokenError.kt` |
| `CreatePaymentTokenException` | `src/main/kotlin/com/paypalserversdk/errors/CreatePaymentTokenError.kt` |
| `Error` | `src/main/kotlin/com/paypalserversdk/models/Error.kt` |

### createSetupToken

- **Route**: `POST /v3/vault/setup-tokens`
- **Auth**: `oauth2`
- **Signature**: `SetupTokenResponse createSetupToken(CreateSetupTokenRequest request)`
  - builder: `CreateSetupTokenRequest.builder().body(…).build()`
  - optional: `.payPalRequestId(…)`
- **Result**: `ApiResult<SetupTokenResponse, CreateSetupTokenError> createSetupTokenAsResult(CreateSetupTokenRequest request)`
- **Error**: `CreateSetupTokenException` holding `CreateSetupTokenError` — **Case A (typed)**
- **Error accessors**: `Optional<Error> error()` [400, 403, 422, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `CreateSetupTokenRequest` | `src/main/kotlin/com/paypalserversdk/requests/CreateSetupTokenRequest.kt` |
| `SetupTokenRequest` | `src/main/kotlin/com/paypalserversdk/models/SetupTokenRequest.kt` |
| `SetupTokenResponse` | `src/main/kotlin/com/paypalserversdk/models/SetupTokenResponse.kt` |
| `CreateSetupTokenError` | `src/main/kotlin/com/paypalserversdk/errors/CreateSetupTokenError.kt` |
| `CreateSetupTokenException` | `src/main/kotlin/com/paypalserversdk/errors/CreateSetupTokenError.kt` |
| `Error` | `src/main/kotlin/com/paypalserversdk/models/Error.kt` |

### deletePaymentToken

- **Route**: `DELETE /v3/vault/payment-tokens/{id}`
- **Auth**: `oauth2`
- **Signature**: `void deletePaymentToken(DeletePaymentTokenRequest request)`
  - builder: `DeletePaymentTokenRequest.builder().id(…).build()`
- **Result**: `ApiResult<Void, DeletePaymentTokenError> deletePaymentTokenAsResult(DeletePaymentTokenRequest request)`
- **Error**: `DeletePaymentTokenException` holding `DeletePaymentTokenError` — **Case A (typed)**
- **Error accessors**: `Optional<Error> error()` [400, 403, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `DeletePaymentTokenRequest` | `src/main/kotlin/com/paypalserversdk/requests/DeletePaymentTokenRequest.kt` |
| `DeletePaymentTokenError` | `src/main/kotlin/com/paypalserversdk/errors/DeletePaymentTokenError.kt` |
| `DeletePaymentTokenException` | `src/main/kotlin/com/paypalserversdk/errors/DeletePaymentTokenError.kt` |
| `Error` | `src/main/kotlin/com/paypalserversdk/models/Error.kt` |

### getPaymentToken

- **Route**: `GET /v3/vault/payment-tokens/{id}`
- **Auth**: `oauth2`
- **Signature**: `PaymentTokenResponse getPaymentToken(GetPaymentTokenRequest request)`
  - builder: `GetPaymentTokenRequest.builder().id(…).build()`
- **Result**: `ApiResult<PaymentTokenResponse, GetPaymentTokenError> getPaymentTokenAsResult(GetPaymentTokenRequest request)`
- **Error**: `GetPaymentTokenException` holding `GetPaymentTokenError` — **Case A (typed)**
- **Error accessors**: `Optional<Error> error()` [403, 404, 422, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `GetPaymentTokenRequest` | `src/main/kotlin/com/paypalserversdk/requests/GetPaymentTokenRequest.kt` |
| `PaymentTokenResponse` | `src/main/kotlin/com/paypalserversdk/models/PaymentTokenResponse.kt` |
| `GetPaymentTokenError` | `src/main/kotlin/com/paypalserversdk/errors/GetPaymentTokenError.kt` |
| `GetPaymentTokenException` | `src/main/kotlin/com/paypalserversdk/errors/GetPaymentTokenError.kt` |
| `Error` | `src/main/kotlin/com/paypalserversdk/models/Error.kt` |

### getSetupToken

- **Route**: `GET /v3/vault/setup-tokens/{id}`
- **Auth**: `oauth2`
- **Signature**: `SetupTokenResponse getSetupToken(GetSetupTokenRequest request)`
  - builder: `GetSetupTokenRequest.builder().id(…).build()`
- **Result**: `ApiResult<SetupTokenResponse, GetSetupTokenError> getSetupTokenAsResult(GetSetupTokenRequest request)`
- **Error**: `GetSetupTokenException` holding `GetSetupTokenError` — **Case A (typed)**
- **Error accessors**: `Optional<Error> error()` [403, 404, 422, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `GetSetupTokenRequest` | `src/main/kotlin/com/paypalserversdk/requests/GetSetupTokenRequest.kt` |
| `SetupTokenResponse` | `src/main/kotlin/com/paypalserversdk/models/SetupTokenResponse.kt` |
| `GetSetupTokenError` | `src/main/kotlin/com/paypalserversdk/errors/GetSetupTokenError.kt` |
| `GetSetupTokenException` | `src/main/kotlin/com/paypalserversdk/errors/GetSetupTokenError.kt` |
| `Error` | `src/main/kotlin/com/paypalserversdk/models/Error.kt` |

### listCustomerPaymentTokens

- **Route**: `GET /v3/vault/payment-tokens`
- **Auth**: `oauth2`
- **Signature**: `CustomerVaultPaymentTokensResponse listCustomerPaymentTokens(ListCustomerPaymentTokensRequest request)`
  - builder: `ListCustomerPaymentTokensRequest.builder().customerId(…).build()`
  - optional: `.pageSize(…)` · `.page(…)` · `.totalRequired(…)`
- **Result**: `ApiResult<CustomerVaultPaymentTokensResponse, ListCustomerPaymentTokensError> listCustomerPaymentTokensAsResult(ListCustomerPaymentTokensRequest request)`
- **Error**: `ListCustomerPaymentTokensException` holding `ListCustomerPaymentTokensError` — **Case A (typed)**
- **Error accessors**: `Optional<Error> error()` [400, 403, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ListCustomerPaymentTokensRequest` | `src/main/kotlin/com/paypalserversdk/requests/ListCustomerPaymentTokensRequest.kt` |
| `CustomerVaultPaymentTokensResponse` | `src/main/kotlin/com/paypalserversdk/models/CustomerVaultPaymentTokensResponse.kt` |
| `ListCustomerPaymentTokensError` | `src/main/kotlin/com/paypalserversdk/errors/ListCustomerPaymentTokensError.kt` |
| `ListCustomerPaymentTokensException` | `src/main/kotlin/com/paypalserversdk/errors/ListCustomerPaymentTokensError.kt` |
| `Error` | `src/main/kotlin/com/paypalserversdk/models/Error.kt` |

