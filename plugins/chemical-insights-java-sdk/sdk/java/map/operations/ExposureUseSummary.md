<!-- Generated file — do not edit; regenerated with the SDK. -->

# ExposureUseSummary — operations

Accessor: `client.exposureUseSummary()` · Async: `client.async().exposureUseSummary()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/ExposureUseSummary.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncExposureUseSummary.kt` · 1 operation

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### getExposureUseSummaryByCichemId

- **Route**: `GET /exposure/use/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `List<ExposureUseSummaryResponse> getExposureUseSummaryByCichemId(GetExposureUseSummaryByCichemIdRequest request)`
  - builder: `GetExposureUseSummaryByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<List<ExposureUseSummaryResponse>, GetExposureUseSummaryByCichemIdError> getExposureUseSummaryByCichemIdAsResult(GetExposureUseSummaryByCichemIdRequest request)`
- **Error**: `GetExposureUseSummaryByCichemIdException` holding `GetExposureUseSummaryByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `GetExposureUseSummaryByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/GetExposureUseSummaryByCichemIdRequest.kt` |
| `ExposureUseSummaryResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ExposureUseSummaryResponse.kt` |
| `GetExposureUseSummaryByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetExposureUseSummaryByCichemIdError.kt` |
| `GetExposureUseSummaryByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetExposureUseSummaryByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

