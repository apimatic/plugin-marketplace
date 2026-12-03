<!-- Generated file — do not edit; regenerated with the SDK. -->

# ExposureCdrIndustrialSummary — operations

Accessor: `client.exposureCdrIndustrialSummary()` · Async: `client.async().exposureCdrIndustrialSummary()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/ExposureCdrIndustrialSummary.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncExposureCdrIndustrialSummary.kt` · 1 operation

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### searchCdrIndustrialSummaryByCichemId

- **Route**: `GET /exposure/use/cdr/industrial/summary/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `CdrIndustrialSummaryResponse searchCdrIndustrialSummaryByCichemId(SearchCdrIndustrialSummaryByCichemIdRequest request)`
  - builder: `SearchCdrIndustrialSummaryByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<CdrIndustrialSummaryResponse, SearchCdrIndustrialSummaryByCichemIdError> searchCdrIndustrialSummaryByCichemIdAsResult(SearchCdrIndustrialSummaryByCichemIdRequest request)`
- **Error**: `SearchCdrIndustrialSummaryByCichemIdException` holding `SearchCdrIndustrialSummaryByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchCdrIndustrialSummaryByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchCdrIndustrialSummaryByCichemIdRequest.kt` |
| `CdrIndustrialSummaryResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/CdrIndustrialSummaryResponse.kt` |
| `SearchCdrIndustrialSummaryByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCdrIndustrialSummaryByCichemIdError.kt` |
| `SearchCdrIndustrialSummaryByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCdrIndustrialSummaryByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

