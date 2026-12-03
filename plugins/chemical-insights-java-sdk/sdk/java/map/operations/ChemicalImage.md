<!-- Generated file — do not edit; regenerated with the SDK. -->

# ChemicalImage — operations

Accessor: `client.chemicalImage()` · Async: `client.async().chemicalImage()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/ChemicalImage.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncChemicalImage.kt` · 1 operation

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### getImageByChemicalId

- **Route**: `GET /chemical/image/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `BinaryContent getImageByChemicalId(GetImageByChemicalIdRequest request)`
  - builder: `GetImageByChemicalIdRequest.builder().cichemId(…).build()`
  - optional: `.type(…)`
- **Result**: `ApiResult<BinaryContent, GetImageByChemicalIdError> getImageByChemicalIdAsResult(GetImageByChemicalIdRequest request)`
- **Error**: `GetImageByChemicalIdException` holding `GetImageByChemicalIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ErrorByteContent> errorByteContent()` [400, 404, 422, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `GetImageByChemicalIdRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/GetImageByChemicalIdRequest.kt` |
| `ImageType` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/enums/ImageType.kt` |
| `BinaryContent` | `src/main/kotlin/com/chemicalinsightsapisciapi/core/models/BinaryContent.kt` |
| `GetImageByChemicalIdError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetImageByChemicalIdError.kt` |
| `GetImageByChemicalIdException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetImageByChemicalIdError.kt` |
| `ErrorByteContent` | `src/main/kotlin/com/chemicalinsightsapisciapi/core/errorresponse/ErrorByteContent.kt` |

