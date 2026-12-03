<!-- Generated file — do not edit; regenerated with the SDK. -->

# HazardTargetedAssaysMcRepresentativeSample — operations

Accessor: `client.hazardTargetedAssaysMcRepresentativeSample()` · Async: `client.async().hazardTargetedAssaysMcRepresentativeSample()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/HazardTargetedAssaysMcRepresentativeSample.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncHazardTargetedAssaysMcRepresentativeSample.kt` · 1 operation

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### searchMcRepresentativeSampleByAeid

- **Route**: `GET /hazard/targeted-assays/bioactivity/mc/representative/search/by-aeid/{aeid}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `McRepresentativeSampleSearchResponse searchMcRepresentativeSampleByAeid(SearchMcRepresentativeSampleByAeidRequest request)`
  - builder: `SearchMcRepresentativeSampleByAeidRequest.builder().aeid(…).build()`
- **Result**: `ApiResult<McRepresentativeSampleSearchResponse, SearchMcRepresentativeSampleByAeidError> searchMcRepresentativeSampleByAeidAsResult(SearchMcRepresentativeSampleByAeidRequest request)`
- **Error**: `SearchMcRepresentativeSampleByAeidException` holding `SearchMcRepresentativeSampleByAeidError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchMcRepresentativeSampleByAeidRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchMcRepresentativeSampleByAeidRequest.kt` |
| `McRepresentativeSampleSearchResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/McRepresentativeSampleSearchResponse.kt` |
| `SearchMcRepresentativeSampleByAeidError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcRepresentativeSampleByAeidError.kt` |
| `SearchMcRepresentativeSampleByAeidException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcRepresentativeSampleByAeidError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

