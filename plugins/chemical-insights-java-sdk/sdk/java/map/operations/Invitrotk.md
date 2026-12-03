<!-- Generated file — do not edit; regenerated with the SDK. -->

# Invitrotk — operations

Accessor: `client.invitrotk()` · Async: `client.async().invitrotk()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/Invitrotk.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncInvitrotk.kt` · 2 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### batchSearchByCichemIds2

- **Route**: `POST /exposure/ivive/invitrotk/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `List<InvitrotkFullResponse> batchSearchByCichemIds2(BatchSearchByCichemIds2Request request)`
  - builder: `BatchSearchByCichemIds2Request.builder().body(…).build()`
- **Result**: `ApiResult<List<InvitrotkFullResponse>, BatchSearchByCichemIds2Error> batchSearchByCichemIds2AsResult(BatchSearchByCichemIds2Request request)`
- **Error**: `BatchSearchByCichemIds2Exception` holding `BatchSearchByCichemIds2Error` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `BatchSearchByCichemIds2Request` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/BatchSearchByCichemIds2Request.kt` |
| `InvitrotkBatchRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/InvitrotkBatchRequest.kt` |
| `InvitrotkFullResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/InvitrotkFullResponse.kt` |
| `BatchSearchByCichemIds2Error` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchSearchByCichemIds2Error.kt` |
| `BatchSearchByCichemIds2Exception` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchSearchByCichemIds2Error.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

### getByCichemId8

- **Route**: `GET /exposure/ivive/invitrotk/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `List<InvitrotkFullResponse> getByCichemId8(GetByCichemId8Request request)`
  - builder: `GetByCichemId8Request.builder().cichemId(…).build()`
- **Result**: `ApiResult<List<InvitrotkFullResponse>, GetByCichemId8Error> getByCichemId8AsResult(GetByCichemId8Request request)`
- **Error**: `GetByCichemId8Exception` holding `GetByCichemId8Error` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `GetByCichemId8Request` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/GetByCichemId8Request.kt` |
| `InvitrotkFullResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/InvitrotkFullResponse.kt` |
| `GetByCichemId8Error` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByCichemId8Error.kt` |
| `GetByCichemId8Exception` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByCichemId8Error.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

