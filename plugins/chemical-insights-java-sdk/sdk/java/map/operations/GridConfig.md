<!-- Generated file — do not edit; regenerated with the SDK. -->

# GridConfig — operations

Accessor: `client.gridConfig()` · Async: `client.async().gridConfig()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/GridConfig.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncGridConfig.kt` · 3 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### createColumns

- **Route**: `POST /ui-config/grid/{gridKey}/columns`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `List<GridColumnCreatedResponse> createColumns(CreateColumnsRequest request)`
  - builder: `CreateColumnsRequest.builder().gridKey(…).body(…).build()`
- **Result**: `ApiResult<List<GridColumnCreatedResponse>, CreateColumnsError> createColumnsAsResult(CreateColumnsRequest request)`
- **Error**: `CreateColumnsException` holding `CreateColumnsError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 404, 409, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `CreateColumnsRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/CreateColumnsRequest.kt` |
| `GridColumnConfigRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/GridColumnConfigRequest.kt` |
| `GridColumnCreatedResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/GridColumnCreatedResponse.kt` |
| `CreateColumnsError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/CreateColumnsError.kt` |
| `CreateColumnsException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/CreateColumnsError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

### createGrid

- **Route**: `POST /ui-config/grid`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `GridConfigResponse createGrid(CreateGridRequest request)`
  - builder: `CreateGridRequest.builder().body(…).build()`
- **Result**: `ApiResult<GridConfigResponse, CreateGridError> createGridAsResult(CreateGridRequest request)`
- **Error**: `CreateGridException` holding `CreateGridError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 409, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `CreateGridRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/CreateGridRequest.kt` |
| `GridConfigRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/GridConfigRequest.kt` |
| `GridConfigResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/GridConfigResponse.kt` |
| `CreateGridError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/CreateGridError.kt` |
| `CreateGridException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/CreateGridError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

### getByGridKey

- **Route**: `GET /ui-config/grid/search/by-grid-key/{gridKey}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `GridConfigResponse getByGridKey(GetByGridKeyRequest request)`
  - builder: `GetByGridKeyRequest.builder().gridKey(…).build()`
- **Result**: `ApiResult<GridConfigResponse, GetByGridKeyError> getByGridKeyAsResult(GetByGridKeyRequest request)`
- **Error**: `GetByGridKeyException` holding `GetByGridKeyError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `GetByGridKeyRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/GetByGridKeyRequest.kt` |
| `GridConfigResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/GridConfigResponse.kt` |
| `GetByGridKeyError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByGridKeyError.kt` |
| `GetByGridKeyException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByGridKeyError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

