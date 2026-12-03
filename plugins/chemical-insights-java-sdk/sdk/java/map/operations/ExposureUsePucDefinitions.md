<!-- Generated file — do not edit; regenerated with the SDK. -->

# ExposureUsePucDefinitions — operations

Accessor: `client.exposureUsePucDefinitions()` · Async: `client.async().exposureUsePucDefinitions()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/ExposureUsePucDefinitions.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncExposureUsePucDefinitions.kt` · 1 operation

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### searchPucDefinitionsByPucShort

- **Route**: `GET /exposure/use/puc-definitions/search/by-puc-short/{pucShort}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `PucDefinitionDetailSearchResponse searchPucDefinitionsByPucShort(SearchPucDefinitionsByPucShortRequest request)`
  - builder: `SearchPucDefinitionsByPucShortRequest.builder().pucShort(…).build()`
- **Result**: `ApiResult<PucDefinitionDetailSearchResponse, SearchPucDefinitionsByPucShortError> searchPucDefinitionsByPucShortAsResult(SearchPucDefinitionsByPucShortRequest request)`
- **Error**: `SearchPucDefinitionsByPucShortException` holding `SearchPucDefinitionsByPucShortError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchPucDefinitionsByPucShortRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchPucDefinitionsByPucShortRequest.kt` |
| `PucDefinitionDetailSearchResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/PucDefinitionDetailSearchResponse.kt` |
| `SearchPucDefinitionsByPucShortError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchPucDefinitionsByPucShortError.kt` |
| `SearchPucDefinitionsByPucShortException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchPucDefinitionsByPucShortError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

