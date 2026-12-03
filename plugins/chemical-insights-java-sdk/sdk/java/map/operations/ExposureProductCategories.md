<!-- Generated file — do not edit; regenerated with the SDK. -->

# ExposureProductCategories — operations

Accessor: `client.exposureProductCategories()` · Async: `client.async().exposureProductCategories()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/ExposureProductCategories.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncExposureProductCategories.kt` · 2 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### searchProductCategoriesBatchByCichemId

- **Route**: `POST /exposure/use/product/category/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `ProductCategoryFullSearchResponse searchProductCategoriesBatchByCichemId(SearchProductCategoriesBatchByCichemIdRequest request)`
  - builder: `SearchProductCategoriesBatchByCichemIdRequest.builder().body(…).build()`
- **Result**: `ApiResult<ProductCategoryFullSearchResponse, SearchProductCategoriesBatchByCichemIdError> searchProductCategoriesBatchByCichemIdAsResult(SearchProductCategoriesBatchByCichemIdRequest request)`
- **Error**: `SearchProductCategoriesBatchByCichemIdException` holding `SearchProductCategoriesBatchByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchProductCategoriesBatchByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchProductCategoriesBatchByCichemIdRequest.kt` |
| `ProductCategoryBatchRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProductCategoryBatchRequest.kt` |
| `ProductCategoryFullSearchResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProductCategoryFullSearchResponse.kt` |
| `SearchProductCategoriesBatchByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchProductCategoriesBatchByCichemIdError.kt` |
| `SearchProductCategoriesBatchByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchProductCategoriesBatchByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

### searchProductCategoriesByCichemId

- **Route**: `GET /exposure/use/product/category/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `ProductCategoryResponse searchProductCategoriesByCichemId(SearchProductCategoriesByCichemIdRequest request)`
  - builder: `SearchProductCategoriesByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<ProductCategoryResponse, SearchProductCategoriesByCichemIdError> searchProductCategoriesByCichemIdAsResult(SearchProductCategoriesByCichemIdRequest request)`
- **Error**: `SearchProductCategoriesByCichemIdException` holding `SearchProductCategoriesByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchProductCategoriesByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchProductCategoriesByCichemIdRequest.kt` |
| `ProductCategoryResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProductCategoryResponse.kt` |
| `SearchProductCategoriesByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchProductCategoriesByCichemIdError.kt` |
| `SearchProductCategoriesByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchProductCategoriesByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

