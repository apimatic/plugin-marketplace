<!-- Generated file — do not edit; regenerated with the SDK. -->

# IdentifierTypes — operations

Accessor: `client.identifierTypes()` · Async: `client.async().identifierTypes()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/IdentifierTypes.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncIdentifierTypes.kt` · 1 operation

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### getAll1

- **Route**: `GET /chemical/identifier-types`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `List<IdentifierTypeResponse> getAll1()`
- **Result**: `ApiResult<List<IdentifierTypeResponse>, RawError> getAll1AsResult()`
- **Error**: `RawErrorException` holding `RawError` — **Case B**

| Type | Source |
| --- | --- |
| `IdentifierTypeResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/IdentifierTypeResponse.kt` |

