<!-- Generated file — do not edit; regenerated with the SDK. -->

# QcLevels — operations

Accessor: `client.qcLevels()` · Async: `client.async().qcLevels()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/QcLevels.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncQcLevels.kt` · 1 operation

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### getAll

- **Route**: `GET /chemical/qc-level`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `List<QcLevelResponse> getAll()`
- **Result**: `ApiResult<List<QcLevelResponse>, RawError> getAllAsResult()`
- **Error**: `RawErrorException` holding `RawError` — **Case B**

| Type | Source |
| --- | --- |
| `QcLevelResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/QcLevelResponse.kt` |

