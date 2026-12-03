<!-- Generated file — do not edit; regenerated with the SDK. -->

# ExposureIntakeSummary — operations

Accessor: `client.exposureIntakeSummary()` · Async: `client.async().exposureIntakeSummary()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/ExposureIntakeSummary.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncExposureIntakeSummary.kt` · 1 operation

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### getExposureIntakeSummaryByCichemId

- **Route**: `GET /exposure/intake/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `List<ExposureIntakeSummaryResponse> getExposureIntakeSummaryByCichemId(GetExposureIntakeSummaryByCichemIdRequest request)`
  - builder: `GetExposureIntakeSummaryByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<List<ExposureIntakeSummaryResponse>, GetExposureIntakeSummaryByCichemIdError> getExposureIntakeSummaryByCichemIdAsResult(GetExposureIntakeSummaryByCichemIdRequest request)`
- **Error**: `GetExposureIntakeSummaryByCichemIdException` holding `GetExposureIntakeSummaryByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `GetExposureIntakeSummaryByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/GetExposureIntakeSummaryByCichemIdRequest.kt` |
| `ExposureIntakeSummaryResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ExposureIntakeSummaryResponse.kt` |
| `GetExposureIntakeSummaryByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetExposureIntakeSummaryByCichemIdError.kt` |
| `GetExposureIntakeSummaryByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetExposureIntakeSummaryByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

