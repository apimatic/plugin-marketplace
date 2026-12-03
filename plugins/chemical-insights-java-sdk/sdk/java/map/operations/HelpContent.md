<!-- Generated file — do not edit; regenerated with the SDK. -->

# HelpContent — operations

Accessor: `client.helpContent()` · Async: `client.async().helpContent()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/HelpContent.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncHelpContent.kt` · 1 operation

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### getAllHelpContent

- **Route**: `GET /ui-config/help-content`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `List<HelpContentResponse> getAllHelpContent()`
- **Result**: `ApiResult<List<HelpContentResponse>, GetAllHelpContentError> getAllHelpContentAsResult()`
- **Error**: `GetAllHelpContentException` holding `GetAllHelpContentError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HelpContentResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/HelpContentResponse.kt` |
| `GetAllHelpContentError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetAllHelpContentError.kt` |
| `GetAllHelpContentException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetAllHelpContentError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

