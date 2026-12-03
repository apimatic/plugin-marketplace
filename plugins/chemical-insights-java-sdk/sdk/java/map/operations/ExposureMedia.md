<!-- Generated file — do not edit; regenerated with the SDK. -->

# ExposureMedia — operations

Accessor: `client.exposureMedia()` · Async: `client.async().exposureMedia()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/ExposureMedia.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncExposureMedia.kt` · 2 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### getAllMedia

- **Route**: `GET /exposure/media`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `List<MediaResponse> getAllMedia()`
- **Result**: `ApiResult<List<MediaResponse>, GetAllMediaError> getAllMediaAsResult()`
- **Error**: `GetAllMediaException` holding `GetAllMediaError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `MediaResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/MediaResponse.kt` |
| `GetAllMediaError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetAllMediaError.kt` |
| `GetAllMediaException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetAllMediaError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

### getMediaByCichemId

- **Route**: `GET /exposure/media/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `List<MediaResponse> getMediaByCichemId(GetMediaByCichemIdRequest request)`
  - builder: `GetMediaByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<List<MediaResponse>, GetMediaByCichemIdError> getMediaByCichemIdAsResult(GetMediaByCichemIdRequest request)`
- **Error**: `GetMediaByCichemIdException` holding `GetMediaByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `GetMediaByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/GetMediaByCichemIdRequest.kt` |
| `MediaResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/MediaResponse.kt` |
| `GetMediaByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetMediaByCichemIdError.kt` |
| `GetMediaByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetMediaByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

