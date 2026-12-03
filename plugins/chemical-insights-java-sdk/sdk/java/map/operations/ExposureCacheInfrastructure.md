<!-- Generated file — do not edit; regenerated with the SDK. -->

# ExposureCacheInfrastructure — operations

Accessor: `client.exposureCacheInfrastructure()` · Async: `client.async().exposureCacheInfrastructure()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/ExposureCacheInfrastructure.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncExposureCacheInfrastructure.kt` · 2 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### getExposureCacheStatuses

- **Route**: `GET /exposure/caches`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `List<CacheStatusResponse> getExposureCacheStatuses()`
- **Result**: `ApiResult<List<CacheStatusResponse>, GetExposureCacheStatusesError> getExposureCacheStatusesAsResult()`
- **Error**: `GetExposureCacheStatusesException` holding `GetExposureCacheStatusesError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `CacheStatusResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/CacheStatusResponse.kt` |
| `GetExposureCacheStatusesError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetExposureCacheStatusesError.kt` |
| `GetExposureCacheStatusesException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetExposureCacheStatusesError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

### getExposureCardSnapshot

- **Route**: `GET /exposure`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `List<ExposureCardResponse> getExposureCardSnapshot()`
- **Result**: `ApiResult<List<ExposureCardResponse>, GetExposureCardSnapshotError> getExposureCardSnapshotAsResult()`
- **Error**: `GetExposureCardSnapshotException` holding `GetExposureCardSnapshotError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureCardResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ExposureCardResponse.kt` |
| `GetExposureCardSnapshotError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetExposureCardSnapshotError.kt` |
| `GetExposureCardSnapshotException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetExposureCardSnapshotError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

