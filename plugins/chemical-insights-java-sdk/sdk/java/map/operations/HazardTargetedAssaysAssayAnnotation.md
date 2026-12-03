<!-- Generated file — do not edit; regenerated with the SDK. -->

# HazardTargetedAssaysAssayAnnotation — operations

Accessor: `client.hazardTargetedAssaysAssayAnnotation()` · Async: `client.async().hazardTargetedAssaysAssayAnnotation()` · Source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/HazardTargetedAssaysAssayAnnotation.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncHazardTargetedAssaysAssayAnnotation.kt` · 5 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### searchAssayAnnotationsByAeid

- **Route**: `GET /hazard/targeted-assays/assay-annotation/search/by-aeid/{aeid}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `AssayAnnotationsSearchResponse searchAssayAnnotationsByAeid(SearchAssayAnnotationsByAeidRequest request)`
  - builder: `SearchAssayAnnotationsByAeidRequest.builder().aeid(…).build()`
- **Result**: `ApiResult<AssayAnnotationsSearchResponse, SearchAssayAnnotationsByAeidError> searchAssayAnnotationsByAeidAsResult(SearchAssayAnnotationsByAeidRequest request)`
- **Error**: `SearchAssayAnnotationsByAeidException` holding `SearchAssayAnnotationsByAeidError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchAssayAnnotationsByAeidRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchAssayAnnotationsByAeidRequest.kt` |
| `AssayAnnotationsSearchResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/AssayAnnotationsSearchResponse.kt` |
| `SearchAssayAnnotationsByAeidError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayAnnotationsByAeidError.kt` |
| `SearchAssayAnnotationsByAeidException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayAnnotationsByAeidError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

### searchAssayAnnotationsByAssayName

- **Route**: `GET /hazard/targeted-assays/assay-annotation/search/by-assay-name/{assayName}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `AssayAnnotationsSearchResponse searchAssayAnnotationsByAssayName(SearchAssayAnnotationsByAssayNameRequest request)`
  - builder: `SearchAssayAnnotationsByAssayNameRequest.builder().assayName(…).build()`
- **Result**: `ApiResult<AssayAnnotationsSearchResponse, SearchAssayAnnotationsByAssayNameError> searchAssayAnnotationsByAssayNameAsResult(SearchAssayAnnotationsByAssayNameRequest request)`
- **Error**: `SearchAssayAnnotationsByAssayNameException` holding `SearchAssayAnnotationsByAssayNameError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchAssayAnnotationsByAssayNameRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchAssayAnnotationsByAssayNameRequest.kt` |
| `AssayAnnotationsSearchResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/AssayAnnotationsSearchResponse.kt` |
| `SearchAssayAnnotationsByAssayNameError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayAnnotationsByAssayNameError.kt` |
| `SearchAssayAnnotationsByAssayNameException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayAnnotationsByAssayNameError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

### searchAssayAnnotationsByNcbiTaxonId

- **Route**: `GET /hazard/targeted-assays/assay-annotation/search/by-ncbi-taxon-id/{ncbiTaxonId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `AssayAnnotationsSearchResponse searchAssayAnnotationsByNcbiTaxonId(SearchAssayAnnotationsByNcbiTaxonIdRequest request)`
  - builder: `SearchAssayAnnotationsByNcbiTaxonIdRequest.builder().ncbiTaxonId(…).build()`
- **Result**: `ApiResult<AssayAnnotationsSearchResponse, SearchAssayAnnotationsByNcbiTaxonIdError> searchAssayAnnotationsByNcbiTaxonIdAsResult(SearchAssayAnnotationsByNcbiTaxonIdRequest request)`
- **Error**: `SearchAssayAnnotationsByNcbiTaxonIdException` holding `SearchAssayAnnotationsByNcbiTaxonIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchAssayAnnotationsByNcbiTaxonIdRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchAssayAnnotationsByNcbiTaxonIdRequest.kt` |
| `AssayAnnotationsSearchResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/AssayAnnotationsSearchResponse.kt` |
| `SearchAssayAnnotationsByNcbiTaxonIdError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayAnnotationsByNcbiTaxonIdError.kt` |
| `SearchAssayAnnotationsByNcbiTaxonIdException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayAnnotationsByNcbiTaxonIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

### searchAssayAnnotationsByOfficialSymbol

- **Route**: `GET /hazard/targeted-assays/assay-annotation/search/by-official-symbol/{symbol}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `AssayAnnotationsSearchResponse searchAssayAnnotationsByOfficialSymbol(SearchAssayAnnotationsByOfficialSymbolRequest request)`
  - builder: `SearchAssayAnnotationsByOfficialSymbolRequest.builder().symbol(…).build()`
- **Result**: `ApiResult<AssayAnnotationsSearchResponse, SearchAssayAnnotationsByOfficialSymbolError> searchAssayAnnotationsByOfficialSymbolAsResult(SearchAssayAnnotationsByOfficialSymbolRequest request)`
- **Error**: `SearchAssayAnnotationsByOfficialSymbolException` holding `SearchAssayAnnotationsByOfficialSymbolError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchAssayAnnotationsByOfficialSymbolRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchAssayAnnotationsByOfficialSymbolRequest.kt` |
| `AssayAnnotationsSearchResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/AssayAnnotationsSearchResponse.kt` |
| `SearchAssayAnnotationsByOfficialSymbolError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayAnnotationsByOfficialSymbolError.kt` |
| `SearchAssayAnnotationsByOfficialSymbolException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayAnnotationsByOfficialSymbolError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

### searchAssayAnnotationsByTissue

- **Route**: `GET /hazard/targeted-assays/assay-annotation/search/by-tissue/{tissue}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `AssayAnnotationsSearchResponse searchAssayAnnotationsByTissue(SearchAssayAnnotationsByTissueRequest request)`
  - builder: `SearchAssayAnnotationsByTissueRequest.builder().tissue(…).build()`
- **Result**: `ApiResult<AssayAnnotationsSearchResponse, SearchAssayAnnotationsByTissueError> searchAssayAnnotationsByTissueAsResult(SearchAssayAnnotationsByTissueRequest request)`
- **Error**: `SearchAssayAnnotationsByTissueException` holding `SearchAssayAnnotationsByTissueError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `SearchAssayAnnotationsByTissueRequest` | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchAssayAnnotationsByTissueRequest.kt` |
| `AssayAnnotationsSearchResponse` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/AssayAnnotationsSearchResponse.kt` |
| `SearchAssayAnnotationsByTissueError` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayAnnotationsByTissueError.kt` |
| `SearchAssayAnnotationsByTissueException` | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayAnnotationsByTissueError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapisciapi/models/ProblemDetail.kt` |

