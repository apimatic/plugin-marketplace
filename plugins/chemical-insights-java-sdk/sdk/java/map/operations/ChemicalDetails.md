<!-- Generated file — do not edit; regenerated with the SDK. -->

# ChemicalDetails — operations

Accessor: `client.chemicalDetails()` · Async: `client.async().chemicalDetails()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/ChemicalDetails.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncChemicalDetails.kt` · 1 operation

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### list1

- **Route**: `GET /chemical/details`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `ChemicalDetailsListResponse list1(List1Request request)`
  - builder: `List1Request.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<ChemicalDetailsListResponse, List1Error> list1AsResult(List1Request request)`
- **Error**: `List1Exception` holding `List1Error` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `List1Request` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/List1Request.kt` |
| `ChemicalDetailsListResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ChemicalDetailsListResponse.kt` |
| `List1Error` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/List1Error.kt` |
| `List1Exception` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/List1Error.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

