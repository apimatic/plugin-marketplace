<!-- Generated file — do not edit; regenerated with the SDK. -->

# ExposureProductComposition — operations

Accessor: `client.exposureProductComposition()` · Async: `client.async().exposureProductComposition()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/ExposureProductComposition.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncExposureProductComposition.kt` · 2 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### searchProductCompositionsBatchByCichemId

- **Route**: `POST /exposure/use/product/composition/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `ProductCompositionFullSearchResponse searchProductCompositionsBatchByCichemId(SearchProductCompositionsBatchByCichemIdRequest request)`
  - builder: `SearchProductCompositionsBatchByCichemIdRequest.builder().body(…).build()`
- **Result**: `ApiResult<ProductCompositionFullSearchResponse, SearchProductCompositionsBatchByCichemIdError> searchProductCompositionsBatchByCichemIdAsResult(SearchProductCompositionsBatchByCichemIdRequest request)`
- **Error**: `SearchProductCompositionsBatchByCichemIdException` holding `SearchProductCompositionsBatchByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchProductCompositionsBatchByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchProductCompositionsBatchByCichemIdRequest.kt` |
| `ProductCompositionBatchRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProductCompositionBatchRequest.kt` |
| `ProductCompositionFullSearchResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProductCompositionFullSearchResponse.kt` |
| `SearchProductCompositionsBatchByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchProductCompositionsBatchByCichemIdError.kt` |
| `SearchProductCompositionsBatchByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchProductCompositionsBatchByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

### searchProductCompositionsByCichemId

- **Route**: `GET /exposure/use/product/composition/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `ProductCompositionResponse searchProductCompositionsByCichemId(SearchProductCompositionsByCichemIdRequest request)`
  - builder: `SearchProductCompositionsByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<ProductCompositionResponse, SearchProductCompositionsByCichemIdError> searchProductCompositionsByCichemIdAsResult(SearchProductCompositionsByCichemIdRequest request)`
- **Error**: `SearchProductCompositionsByCichemIdException` holding `SearchProductCompositionsByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchProductCompositionsByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchProductCompositionsByCichemIdRequest.kt` |
| `ProductCompositionResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProductCompositionResponse.kt` |
| `SearchProductCompositionsByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchProductCompositionsByCichemIdError.kt` |
| `SearchProductCompositionsByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchProductCompositionsByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

