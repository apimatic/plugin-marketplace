<!-- Generated file — do not edit; regenerated with the SDK. -->

# ChemicalSearch — operations

Accessor: `client.chemicalSearch()` · Async: `client.async().chemicalSearch()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/ChemicalSearch.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncChemicalSearch.kt` · 1 operation

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### postByEqual

- **Route**: `POST /chemical/search/equal`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `List<ChemicalBatchSearchResponse> postByEqual(PostByEqualRequest request)`
  - builder: `PostByEqualRequest.builder().body(…).build()`
- **Result**: `ApiResult<List<ChemicalBatchSearchResponse>, PostByEqualError> postByEqualAsResult(PostByEqualRequest request)`
- **Error**: `PostByEqualException` holding `PostByEqualError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 415] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `PostByEqualRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/PostByEqualRequest.kt` |
| `ChemicalBatchSearchResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ChemicalBatchSearchResponse.kt` |
| `PostByEqualError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/PostByEqualError.kt` |
| `PostByEqualException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/PostByEqualError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

