<!-- Generated file — do not edit; regenerated with the SDK. -->

# LinkSpecs — operations

Accessor: `client.linkSpecs()` · Async: `client.async().linkSpecs()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/LinkSpecs.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncLinkSpecs.kt` · 1 operation

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### getAllLinkSpecs

- **Route**: `GET /ui-config/link-specs`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `List<LinkSpecResponse> getAllLinkSpecs()`
- **Result**: `ApiResult<List<LinkSpecResponse>, GetAllLinkSpecsError> getAllLinkSpecsAsResult()`
- **Error**: `GetAllLinkSpecsException` holding `GetAllLinkSpecsError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `LinkSpecResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/LinkSpecResponse.kt` |
| `GetAllLinkSpecsError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetAllLinkSpecsError.kt` |
| `GetAllLinkSpecsException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetAllLinkSpecsError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

