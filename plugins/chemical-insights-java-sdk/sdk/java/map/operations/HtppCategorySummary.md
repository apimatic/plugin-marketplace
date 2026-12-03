<!-- Generated file — do not edit; regenerated with the SDK. -->

# HtppCategorySummary — operations

Accessor: `client.htppCategorySummary()` · Async: `client.async().htppCategorySummary()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/HtppCategorySummary.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncHtppCategorySummary.kt` · 2 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### searchHtppCategoryBatchByCichemId

- **Route**: `POST /hazard/profiling/htpp/category/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `List<HtppCategorySummaryResponse> searchHtppCategoryBatchByCichemId(SearchHtppCategoryBatchByCichemIdRequest request)`
  - builder: `SearchHtppCategoryBatchByCichemIdRequest.builder().body(…).build()`
- **Result**: `ApiResult<List<HtppCategorySummaryResponse>, SearchHtppCategoryBatchByCichemIdError> searchHtppCategoryBatchByCichemIdAsResult(SearchHtppCategoryBatchByCichemIdRequest request)`
- **Error**: `SearchHtppCategoryBatchByCichemIdException` holding `SearchHtppCategoryBatchByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchHtppCategoryBatchByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchHtppCategoryBatchByCichemIdRequest.kt` |
| `HtppCategoryBatchRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/HtppCategoryBatchRequest.kt` |
| `HtppCategorySummaryResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/HtppCategorySummaryResponse.kt` |
| `SearchHtppCategoryBatchByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchHtppCategoryBatchByCichemIdError.kt` |
| `SearchHtppCategoryBatchByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchHtppCategoryBatchByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

### searchHtppCategoryByCichemId

- **Route**: `GET /hazard/profiling/htpp/category/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `List<HtppCategorySummaryResponse> searchHtppCategoryByCichemId(SearchHtppCategoryByCichemIdRequest request)`
  - builder: `SearchHtppCategoryByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<List<HtppCategorySummaryResponse>, SearchHtppCategoryByCichemIdError> searchHtppCategoryByCichemIdAsResult(SearchHtppCategoryByCichemIdRequest request)`
- **Error**: `SearchHtppCategoryByCichemIdException` holding `SearchHtppCategoryByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchHtppCategoryByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchHtppCategoryByCichemIdRequest.kt` |
| `HtppCategorySummaryResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/HtppCategorySummaryResponse.kt` |
| `SearchHtppCategoryByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchHtppCategoryByCichemIdError.kt` |
| `SearchHtppCategoryByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchHtppCategoryByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

