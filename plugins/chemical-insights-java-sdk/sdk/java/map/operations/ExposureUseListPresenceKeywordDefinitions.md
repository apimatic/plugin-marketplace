<!-- Generated file — do not edit; regenerated with the SDK. -->

# ExposureUseListPresenceKeywordDefinitions — operations

Accessor: `client.exposureUseListPresenceKeywordDefinitions()` · Async: `client.async().exposureUseListPresenceKeywordDefinitions()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/ExposureUseListPresenceKeywordDefinitions.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncExposureUseListPresenceKeywordDefinitions.kt` · 1 operation

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### searchListPresenceKeywordDefinitionsByKeyword

- **Route**: `GET /exposure/use/list-presence/keyword-definitions/search/by-keyword/{keyword}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `ListPresenceKeywordDefinitionDetailSearchResponse searchListPresenceKeywordDefinitionsByKeyword(SearchListPresenceKeywordDefinitionsByKeywordRequest request)`
  - builder: `SearchListPresenceKeywordDefinitionsByKeywordRequest.builder().keyword(…).build()`
- **Result**: `ApiResult<ListPresenceKeywordDefinitionDetailSearchResponse, SearchListPresenceKeywordDefinitionsByKeywordError> searchListPresenceKeywordDefinitionsByKeywordAsResult(SearchListPresenceKeywordDefinitionsByKeywordRequest request)`
- **Error**: `SearchListPresenceKeywordDefinitionsByKeywordException` holding `SearchListPresenceKeywordDefinitionsByKeywordError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchListPresenceKeywordDefinitionsByKeywordRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchListPresenceKeywordDefinitionsByKeywordRequest.kt` |
| `ListPresenceKeywordDefinitionDetailSearchResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ListPresenceKeywordDefinitionDetailSearchResponse.kt` |
| `SearchListPresenceKeywordDefinitionsByKeywordError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchListPresenceKeywordDefinitionsByKeywordError.kt` |
| `SearchListPresenceKeywordDefinitionsByKeywordException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchListPresenceKeywordDefinitionsByKeywordError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

