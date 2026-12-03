<!-- Generated file — do not edit; regenerated with the SDK. -->

# ExposureUseFunctionCategoryDefinitions — operations

Accessor: `client.exposureUseFunctionCategoryDefinitions()` · Async: `client.async().exposureUseFunctionCategoryDefinitions()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/ExposureUseFunctionCategoryDefinitions.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncExposureUseFunctionCategoryDefinitions.kt` · 1 operation

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### searchFunctionCategoryDefinitionsByFunctionCategory

- **Route**: `GET /exposure/use/functional/category-definitions/search/by-function-category/{functionCategory}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `FunctionCategoryDefinitionDetailSearchResponse searchFunctionCategoryDefinitionsByFunctionCategory(SearchFunctionCategoryDefinitionsByFunctionCategoryRequest request)`
  - builder: `SearchFunctionCategoryDefinitionsByFunctionCategoryRequest.builder().functionCategory(…).build()`
- **Result**: `ApiResult<FunctionCategoryDefinitionDetailSearchResponse, SearchFunctionCategoryDefinitionsByFunctionCategoryError> searchFunctionCategoryDefinitionsByFunctionCategoryAsResult(SearchFunctionCategoryDefinitionsByFunctionCategoryRequest request)`
- **Error**: `SearchFunctionCategoryDefinitionsByFunctionCategoryException` holding `SearchFunctionCategoryDefinitionsByFunctionCategoryError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchFunctionCategoryDefinitionsByFunctionCategoryRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchFunctionCategoryDefinitionsByFunctionCategoryRequest.kt` |
| `FunctionCategoryDefinitionDetailSearchResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/FunctionCategoryDefinitionDetailSearchResponse.kt` |
| `SearchFunctionCategoryDefinitionsByFunctionCategoryError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchFunctionCategoryDefinitionsByFunctionCategoryError.kt` |
| `SearchFunctionCategoryDefinitionsByFunctionCategoryException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchFunctionCategoryDefinitionsByFunctionCategoryError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

