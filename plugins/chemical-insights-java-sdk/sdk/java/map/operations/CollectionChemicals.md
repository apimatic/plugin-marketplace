<!-- Generated file — do not edit; regenerated with the SDK. -->

# CollectionChemicals — operations

Accessor: `client.collectionChemicals()` · Async: `client.async().collectionChemicals()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/CollectionChemicals.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncCollectionChemicals.kt` · 2 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### integrate

- **Route**: `POST /chemical/collection/chemicals/integrate`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `List<CollectionChemicalIntegrateResponse> integrate(IntegrateRequest request)`
  - builder: `IntegrateRequest.builder().body(…).build()`
- **Result**: `ApiResult<List<CollectionChemicalIntegrateResponse>, IntegrateError> integrateAsResult(IntegrateRequest request)`
- **Error**: `IntegrateException` holding `IntegrateError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `IntegrateRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/IntegrateRequest.kt` |
| `CollectionChemicalIntegrateRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/CollectionChemicalIntegrateRequest.kt` |
| `CollectionChemicalIntegrateResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/CollectionChemicalIntegrateResponse.kt` |
| `IntegrateError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/IntegrateError.kt` |
| `IntegrateException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/IntegrateError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

### list2

- **Route**: `GET /chemical/collection/chemicals`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `CollectionChemicalListResponse list2(List2Request request)`
  - builder: `List2Request.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<CollectionChemicalListResponse, List2Error> list2AsResult(List2Request request)`
- **Error**: `List2Exception` holding `List2Error` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `List2Request` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/List2Request.kt` |
| `CollectionChemicalListResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/CollectionChemicalListResponse.kt` |
| `List2Error` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/List2Error.kt` |
| `List2Exception` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/List2Error.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

