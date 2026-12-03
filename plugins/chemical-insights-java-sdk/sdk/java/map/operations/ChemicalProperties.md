<!-- Generated file — do not edit; regenerated with the SDK. -->

# ChemicalProperties — operations

Accessor: `client.chemicalProperties()` · Async: `client.async().chemicalProperties()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/ChemicalProperties.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncChemicalProperties.kt` · 1 operation

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### list

- **Route**: `GET /chemical/properties`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `ChemicalPropertiesListResponse list(ListRequest request)`
  - builder: `ListRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<ChemicalPropertiesListResponse, ListError> listAsResult(ListRequest request)`
- **Error**: `ListException` holding `ListError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ListRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/ListRequest.kt` |
| `ChemicalPropertiesListResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ChemicalPropertiesListResponse.kt` |
| `ListError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/ListError.kt` |
| `ListException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/ListError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

