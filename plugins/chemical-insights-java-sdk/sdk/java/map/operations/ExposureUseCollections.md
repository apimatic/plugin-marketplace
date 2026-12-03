<!-- Generated file — do not edit; regenerated with the SDK. -->

# ExposureUseCollections — operations

Accessor: `client.exposureUseCollections()` · Async: `client.async().exposureUseCollections()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/ExposureUseCollections.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncExposureUseCollections.kt` · 1 operation

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### listUseCollections

- **Route**: `GET /exposure/use/collections`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `List<UseCollectionsCollectionResponse> listUseCollections()`
- **Result**: `ApiResult<List<UseCollectionsCollectionResponse>, ListUseCollectionsError> listUseCollectionsAsResult()`
- **Error**: `ListUseCollectionsException` holding `ListUseCollectionsError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `UseCollectionsCollectionResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/UseCollectionsCollectionResponse.kt` |
| `ListUseCollectionsError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/ListUseCollectionsError.kt` |
| `ListUseCollectionsException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/ListUseCollectionsError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

