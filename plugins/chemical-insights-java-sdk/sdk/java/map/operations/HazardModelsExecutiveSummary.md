<!-- Generated file — do not edit; regenerated with the SDK. -->

# HazardModelsExecutiveSummary — operations

Accessor: `client.hazardModelsExecutiveSummary()` · Async: `client.async().hazardModelsExecutiveSummary()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/HazardModelsExecutiveSummary.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncHazardModelsExecutiveSummary.kt` · 1 operation

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### getByCichemId2

- **Route**: `GET /hazard/models/exec-summary/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `List<HazardModelsExecSummaryResponse> getByCichemId2(GetByCichemId2Request request)`
  - builder: `GetByCichemId2Request.builder().cichemId(…).build()`
- **Result**: `ApiResult<List<HazardModelsExecSummaryResponse>, GetByCichemId2Error> getByCichemId2AsResult(GetByCichemId2Request request)`
- **Error**: `GetByCichemId2Exception` holding `GetByCichemId2Error` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `GetByCichemId2Request` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/GetByCichemId2Request.kt` |
| `HazardModelsExecSummaryResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/HazardModelsExecSummaryResponse.kt` |
| `GetByCichemId2Error` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByCichemId2Error.kt` |
| `GetByCichemId2Exception` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByCichemId2Error.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

