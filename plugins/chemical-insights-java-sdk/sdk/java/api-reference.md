# Reference

Every operation of `ChemicalInsightsApIsCiApiClient`, the synchronous client, is listed below in two forms. The method named after the operation returns the response and throws on an error status. Its `…AsResult` sibling returns `ApiResult<T, E>` instead, holding the status code, the headers and either the response or the error, and never throws for an error status. The error is the operation's error type from the spec, `RawError` (the status code and the raw body) when the spec declares none. The exception carries the same error in `getError()`: an operation with an error type throws its own exception, declared beside that type, and any other throws `RawErrorException`. Both derive from `ApiErrorException`, so one `catch` of it takes an error status of any operation. A request that produces no usable response surfaces as `SdkConnectionException` or `SdkTimeoutException`, a body that does not match the documented response type as `ResponseDeserializationException`, and a required credential that is not configured, or one that cannot be applied, as `AuthException`; all of them derive from `SdkException` and name the failed call. The asynchronous client that `client.async()` returns is covered in [async-api-reference.md](async-api-reference.md).

> Source: [ChemicalInsightsApIsCiApiClient](src/main/kotlin/com/chemicalinsightsapisciapi/ChemicalInsightsApIsCiApiClient.kt)

## ChemicalDetails

> Source: [ChemicalDetails](src/main/kotlin/com/chemicalinsightsapisciapi/api/ChemicalDetails.kt)

<details>
<summary><code>ChemicalDetailsListResponse list1(List1Request request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns full records ordered by cichem_id and id. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ChemicalDetailsListResponse response = client.chemicalDetails().list1(
            List1Request.builder().build());
    // TODO: Handle 'response' of type ChemicalDetailsListResponse
} catch (List1Exception e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ChemicalDetailsListResponse, List1Error> result = client.chemicalDetails().list1AsResult(
        List1Request.builder().build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ChemicalDetailsListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<List1Error>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[List1Request](src/main/kotlin/com/chemicalinsightsapisciapi/requests/List1Request.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ChemicalDetailsListResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ChemicalDetailsListResponse.kt)</code>

**OnError**: <code>[List1Exception](src/main/kotlin/com/chemicalinsightsapisciapi/errors/List1Error.kt)</code> holding <code>[List1Error](src/main/kotlin/com/chemicalinsightsapisciapi/errors/List1Error.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[ChemicalDetailsListResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ChemicalDetailsListResponse.kt), [List1Error](src/main/kotlin/com/chemicalinsightsapisciapi/errors/List1Error.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## ChemicalImage

> Source: [ChemicalImage](src/main/kotlin/com/chemicalinsightsapisciapi/api/ChemicalImage.kt)

<details>
<summary><code>BinaryContent getImageByChemicalId(GetImageByChemicalIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns a PNG or SVG image of the chemical structure rendered from the SMILES string for the given cichem_id.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try (BinaryContent response = client.chemicalImage().getImageByChemicalId(
        GetImageByChemicalIdRequest.builder()
                .cichemId("CICHEM000201822")
                .type(ImageType.PNG)
                .build())) {
    // TODO: Handle 'response' of type BinaryContent
} catch (GetImageByChemicalIdException e) {
    e.getError().errorByteContent().ifPresent(error -> {
        // TODO: Handle 'error' of type ErrorByteContent
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<BinaryContent, GetImageByChemicalIdError> result = client.chemicalImage()
        .getImageByChemicalIdAsResult(GetImageByChemicalIdRequest.builder()
                .cichemId("CICHEM000201822")
                .type(ImageType.PNG)
                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<BinaryContent>, and close it
} else {
    // TODO: Handle 'result.getError()' of type Optional<GetImageByChemicalIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[GetImageByChemicalIdRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/GetImageByChemicalIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[BinaryContent](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/BinaryContent.kt)</code>

**OnError**: <code>[GetImageByChemicalIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetImageByChemicalIdError.kt)</code> holding <code>[GetImageByChemicalIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetImageByChemicalIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[BinaryContent](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/BinaryContent.kt), [GetImageByChemicalIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetImageByChemicalIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## ChemicalProperties

> Source: [ChemicalProperties](src/main/kotlin/com/chemicalinsightsapisciapi/api/ChemicalProperties.kt)

<details>
<summary><code>ChemicalPropertiesListResponse list(ListRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns raw records ordered by cichem_id and id. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ChemicalPropertiesListResponse response = client.chemicalProperties().list(
            ListRequest.builder().build());
    // TODO: Handle 'response' of type ChemicalPropertiesListResponse
} catch (ListException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ChemicalPropertiesListResponse, ListError> result = client.chemicalProperties()
        .listAsResult(ListRequest.builder().build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ChemicalPropertiesListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ListError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ListRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/ListRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ChemicalPropertiesListResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ChemicalPropertiesListResponse.kt)</code>

**OnError**: <code>[ListException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/ListError.kt)</code> holding <code>[ListError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/ListError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[ChemicalPropertiesListResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ChemicalPropertiesListResponse.kt), [ListError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/ListError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## ChemicalSearch

> Source: [ChemicalSearch](src/main/kotlin/com/chemicalinsightsapisciapi/api/ChemicalSearch.kt)

<details>
<summary><code>List&lt;ChemicalBatchSearchResponse&gt; postByEqual(PostByEqualRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Accepts UTF-8 newline-separated terms (LF, CRLF or CR). Trims each line and ignores blank lines.
Uses the same normalization and equality lookup as GET equal, with no prefix/contains fallback.
Defaults (configurable): at most 1,000 nonblank terms, 255 characters per trimmed term,
and 1,048,576 request-body bytes. Validates the whole batch before lookup.
Returns all exact matches, grouped by input order and ordered by rank, search value and id
within each term. Repeated inputs and duplicate chemicals are retained. isDuplicate is true
if a nonblank cichemId was already returned in this request, otherwise false.
Each unmatched term returns one row with null chemical fields, the submitted searchValue,
existing no-match messages in searchMsg and CASRN/InChIKey suggestions when available.
Matched rows have empty searchMsg and suggestions. No projection, sorting or result truncation.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<ChemicalBatchSearchResponse> response = client.chemicalSearch().postByEqual(
            PostByEqualRequest.builder().body("water\noxidane\n50000\nno-such-chemical").build());
    // TODO: Handle 'response' of type List<ChemicalBatchSearchResponse>
} catch (PostByEqualException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<ChemicalBatchSearchResponse>, PostByEqualError> result = client.chemicalSearch()
        .postByEqualAsResult(PostByEqualRequest.builder()
                .body("water\noxidane\n50000\nno-such-chemical")
                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<ChemicalBatchSearchResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<PostByEqualError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[PostByEqualRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/PostByEqualRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[ChemicalBatchSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ChemicalBatchSearchResponse.kt)&gt;</code>

**OnError**: <code>[PostByEqualException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/PostByEqualError.kt)</code> holding <code>[PostByEqualError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/PostByEqualError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[ChemicalBatchSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ChemicalBatchSearchResponse.kt)&gt;, [PostByEqualError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/PostByEqualError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## CollectionChemicals

> Source: [CollectionChemicals](src/main/kotlin/com/chemicalinsightsapisciapi/api/CollectionChemicals.kt)

<details>
<summary><code>List&lt;CollectionChemicalIntegrateResponse&gt; integrate(IntegrateRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns chemicals from the union of collection ids within each group and the intersection across groups. Supports up to three groups and five collection ids per group. Empty groups are ignored; zero effective groups and no matches return an empty array.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<CollectionChemicalIntegrateResponse> response = client.collectionChemicals().integrate(
            IntegrateRequest.builder()
                    .body(CollectionChemicalIntegrateRequest.builder()
                            .collections(Arrays.asList(
                                    Arrays.asList(1, 2, 5),
                                    Arrays.asList(6, 7, 2),
                                    Arrays.asList(1, 5, 9, 10)))
                            .build())
                    .build());
    // TODO: Handle 'response' of type List<CollectionChemicalIntegrateResponse>
} catch (IntegrateException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<CollectionChemicalIntegrateResponse>, IntegrateError> result =
        client.collectionChemicals().integrateAsResult(
                IntegrateRequest.builder()
                        .body(CollectionChemicalIntegrateRequest.builder()
                                .collections(Arrays.asList(
                                        Arrays.asList(1, 2, 5),
                                        Arrays.asList(6, 7, 2),
                                        Arrays.asList(1, 5, 9, 10)))
                                .build())
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<CollectionChemicalIntegrateResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<IntegrateError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[IntegrateRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/IntegrateRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[CollectionChemicalIntegrateResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/CollectionChemicalIntegrateResponse.kt)&gt;</code>

**OnError**: <code>[IntegrateException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/IntegrateError.kt)</code> holding <code>[IntegrateError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/IntegrateError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[CollectionChemicalIntegrateResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/CollectionChemicalIntegrateResponse.kt)&gt;, [IntegrateError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/IntegrateError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CollectionChemicalListResponse list2(List2Request request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns link records ordered by internal id. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    CollectionChemicalListResponse response = client.collectionChemicals().list2(
            List2Request.builder().build());
    // TODO: Handle 'response' of type CollectionChemicalListResponse
} catch (List2Exception e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CollectionChemicalListResponse, List2Error> result = client.collectionChemicals()
        .list2AsResult(List2Request.builder().build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<CollectionChemicalListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<List2Error>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[List2Request](src/main/kotlin/com/chemicalinsightsapisciapi/requests/List2Request.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[CollectionChemicalListResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/CollectionChemicalListResponse.kt)</code>

**OnError**: <code>[List2Exception](src/main/kotlin/com/chemicalinsightsapisciapi/errors/List2Error.kt)</code> holding <code>[List2Error](src/main/kotlin/com/chemicalinsightsapisciapi/errors/List2Error.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[CollectionChemicalListResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/CollectionChemicalListResponse.kt), [List2Error](src/main/kotlin/com/chemicalinsightsapisciapi/errors/List2Error.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## Emission

> Source: [Emission](src/main/kotlin/com/chemicalinsightsapisciapi/api/Emission.kt)

<details>
<summary><code>List&lt;String&gt; batchEmissionByCichemId(BatchEmissionByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns emission records for multiple chemical IDs. Supports projection selection.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<String> response = client.emission().batchEmissionByCichemId(
            BatchEmissionByCichemIdRequest.builder()
                    .body(EmissionCichemIdBatchRequest.builder()
                            .cichemIds(Arrays.asList("DTXCID...", "DTXCID..."))
                            .projection(EmissionBatchProjectionEmissionCichemIdBatchRequest.SUMMARY)
                            .build())
                    .build());
    // TODO: Handle 'response' of type List<String>
} catch (BatchEmissionByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<String>, BatchEmissionByCichemIdError> result = client.emission()
        .batchEmissionByCichemIdAsResult(BatchEmissionByCichemIdRequest.builder()
                .body(EmissionCichemIdBatchRequest.builder()
                        .cichemIds(Arrays.asList("DTXCID...", "DTXCID..."))
                        .projection(EmissionBatchProjectionEmissionCichemIdBatchRequest.SUMMARY)
                        .build())
                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<String>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<BatchEmissionByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[BatchEmissionByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/BatchEmissionByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;String&gt;</code>

**OnError**: <code>[BatchEmissionByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchEmissionByCichemIdError.kt)</code> holding <code>[BatchEmissionByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchEmissionByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;String&gt;, [BatchEmissionByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchEmissionByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;String&gt; getEmissionByCichemId(GetEmissionByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns emission records for the given chemical ID. Supports optional projection parameter to control response detail level.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<String> response = client.emission().getEmissionByCichemId(
            GetEmissionByCichemIdRequest.builder()
                    .cichemId("DTXCID...")
                    .projection(EmissionProjection.SUMMARY)
                    .build());
    // TODO: Handle 'response' of type List<String>
} catch (GetEmissionByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<String>, GetEmissionByCichemIdError> result = client.emission()
        .getEmissionByCichemIdAsResult(GetEmissionByCichemIdRequest.builder()
                .cichemId("DTXCID...")
                .projection(EmissionProjection.SUMMARY)
                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<String>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<GetEmissionByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[GetEmissionByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/GetEmissionByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;String&gt;</code>

**OnError**: <code>[GetEmissionByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetEmissionByCichemIdError.kt)</code> holding <code>[GetEmissionByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetEmissionByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;String&gt;, [GetEmissionByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetEmissionByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## ExposureCdrConsumerData

> Source: [ExposureCdrConsumerData](src/main/kotlin/com/chemicalinsightsapisciapi/api/ExposureCdrConsumerData.kt)

<details>
<summary><code>CdrConsumerDataFullSearchResponse searchCdrConsumerDataBatchByCichemId(SearchCdrConsumerDataBatchByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns CDR consumer data records for a batch of Chemical Insights Chemical Identifiers.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    CdrConsumerDataFullSearchResponse response = client.exposureCdrConsumerData()
            .searchCdrConsumerDataBatchByCichemId(
                    SearchCdrConsumerDataBatchByCichemIdRequest.builder()
                            .body(CdrConsumerDataBatchRequest.builder().build())
                            .build());
    // TODO: Handle 'response' of type CdrConsumerDataFullSearchResponse
} catch (SearchCdrConsumerDataBatchByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CdrConsumerDataFullSearchResponse, SearchCdrConsumerDataBatchByCichemIdError> result =
        client.exposureCdrConsumerData().searchCdrConsumerDataBatchByCichemIdAsResult(
                SearchCdrConsumerDataBatchByCichemIdRequest.builder()
                        .body(CdrConsumerDataBatchRequest.builder().build())
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<CdrConsumerDataFullSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchCdrConsumerDataBatchByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchCdrConsumerDataBatchByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchCdrConsumerDataBatchByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[CdrConsumerDataFullSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/CdrConsumerDataFullSearchResponse.kt)</code>

**OnError**: <code>[SearchCdrConsumerDataBatchByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCdrConsumerDataBatchByCichemIdError.kt)</code> holding <code>[SearchCdrConsumerDataBatchByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCdrConsumerDataBatchByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[CdrConsumerDataFullSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/CdrConsumerDataFullSearchResponse.kt), [SearchCdrConsumerDataBatchByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCdrConsumerDataBatchByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CdrConsumerDataResponse searchCdrConsumerDataByCichemId(SearchCdrConsumerDataByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns CDR consumer and commercial use data for a given Chemical Insights Registry of Chemicals Identifier.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    CdrConsumerDataResponse response = client.exposureCdrConsumerData()
            .searchCdrConsumerDataByCichemId(SearchCdrConsumerDataByCichemIdRequest.builder()
                    .cichemId("CICHEM-12345")
                    .build());
    // TODO: Handle 'response' of type CdrConsumerDataResponse
} catch (SearchCdrConsumerDataByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CdrConsumerDataResponse, SearchCdrConsumerDataByCichemIdError> result =
        client.exposureCdrConsumerData().searchCdrConsumerDataByCichemIdAsResult(
                SearchCdrConsumerDataByCichemIdRequest.builder().cichemId("CICHEM-12345").build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<CdrConsumerDataResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchCdrConsumerDataByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchCdrConsumerDataByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchCdrConsumerDataByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[CdrConsumerDataResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/CdrConsumerDataResponse.kt)</code>

**OnError**: <code>[SearchCdrConsumerDataByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCdrConsumerDataByCichemIdError.kt)</code> holding <code>[SearchCdrConsumerDataByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCdrConsumerDataByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[CdrConsumerDataResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/CdrConsumerDataResponse.kt), [SearchCdrConsumerDataByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCdrConsumerDataByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## ExposureCdrConsumerSummary

> Source: [ExposureCdrConsumerSummary](src/main/kotlin/com/chemicalinsightsapisciapi/api/ExposureCdrConsumerSummary.kt)

<details>
<summary><code>CdrConsumerSummaryResponse searchCdrConsumerSummaryByCichemId(SearchCdrConsumerSummaryByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns summary of commercial or consumer use categories for a given Chemical Insights Registry of Chemicals Identifier.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    CdrConsumerSummaryResponse response = client.exposureCdrConsumerSummary()
            .searchCdrConsumerSummaryByCichemId(SearchCdrConsumerSummaryByCichemIdRequest.builder()
                    .cichemId("CICHEM-12345")
                    .build());
    // TODO: Handle 'response' of type CdrConsumerSummaryResponse
} catch (SearchCdrConsumerSummaryByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CdrConsumerSummaryResponse, SearchCdrConsumerSummaryByCichemIdError> result =
        client.exposureCdrConsumerSummary().searchCdrConsumerSummaryByCichemIdAsResult(
                SearchCdrConsumerSummaryByCichemIdRequest.builder()
                        .cichemId("CICHEM-12345")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<CdrConsumerSummaryResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchCdrConsumerSummaryByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchCdrConsumerSummaryByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchCdrConsumerSummaryByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[CdrConsumerSummaryResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/CdrConsumerSummaryResponse.kt)</code>

**OnError**: <code>[SearchCdrConsumerSummaryByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCdrConsumerSummaryByCichemIdError.kt)</code> holding <code>[SearchCdrConsumerSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCdrConsumerSummaryByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[CdrConsumerSummaryResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/CdrConsumerSummaryResponse.kt), [SearchCdrConsumerSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCdrConsumerSummaryByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## ExposureCdrIndustrialData

> Source: [ExposureCdrIndustrialData](src/main/kotlin/com/chemicalinsightsapisciapi/api/ExposureCdrIndustrialData.kt)

<details>
<summary><code>CdrIndustrialDataFullSearchResponse searchCdrIndustrialDataBatchByCichemId(SearchCdrIndustrialDataBatchByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns CDR industrial data records for a batch of Chemical Insights Chemical Identifiers.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    CdrIndustrialDataFullSearchResponse response = client.exposureCdrIndustrialData()
            .searchCdrIndustrialDataBatchByCichemId(
                    SearchCdrIndustrialDataBatchByCichemIdRequest.builder()
                            .body(CdrIndustrialDataBatchRequest.builder().build())
                            .build());
    // TODO: Handle 'response' of type CdrIndustrialDataFullSearchResponse
} catch (SearchCdrIndustrialDataBatchByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CdrIndustrialDataFullSearchResponse, SearchCdrIndustrialDataBatchByCichemIdError> result =
        client.exposureCdrIndustrialData().searchCdrIndustrialDataBatchByCichemIdAsResult(
                SearchCdrIndustrialDataBatchByCichemIdRequest.builder()
                        .body(CdrIndustrialDataBatchRequest.builder().build())
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<CdrIndustrialDataFullSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchCdrIndustrialDataBatchByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchCdrIndustrialDataBatchByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchCdrIndustrialDataBatchByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[CdrIndustrialDataFullSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/CdrIndustrialDataFullSearchResponse.kt)</code>

**OnError**: <code>[SearchCdrIndustrialDataBatchByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCdrIndustrialDataBatchByCichemIdError.kt)</code> holding <code>[SearchCdrIndustrialDataBatchByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCdrIndustrialDataBatchByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[CdrIndustrialDataFullSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/CdrIndustrialDataFullSearchResponse.kt), [SearchCdrIndustrialDataBatchByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCdrIndustrialDataBatchByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CdrIndustrialDataResponse searchCdrIndustrialDataByCichemId(SearchCdrIndustrialDataByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns CDR industrial use data for a given Chemical Insights Registry of Chemicals Identifier.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    CdrIndustrialDataResponse response = client.exposureCdrIndustrialData()
            .searchCdrIndustrialDataByCichemId(SearchCdrIndustrialDataByCichemIdRequest.builder()
                    .cichemId("CICHEM-12345")
                    .build());
    // TODO: Handle 'response' of type CdrIndustrialDataResponse
} catch (SearchCdrIndustrialDataByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CdrIndustrialDataResponse, SearchCdrIndustrialDataByCichemIdError> result =
        client.exposureCdrIndustrialData().searchCdrIndustrialDataByCichemIdAsResult(
                SearchCdrIndustrialDataByCichemIdRequest.builder()
                        .cichemId("CICHEM-12345")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<CdrIndustrialDataResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchCdrIndustrialDataByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchCdrIndustrialDataByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchCdrIndustrialDataByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[CdrIndustrialDataResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/CdrIndustrialDataResponse.kt)</code>

**OnError**: <code>[SearchCdrIndustrialDataByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCdrIndustrialDataByCichemIdError.kt)</code> holding <code>[SearchCdrIndustrialDataByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCdrIndustrialDataByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[CdrIndustrialDataResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/CdrIndustrialDataResponse.kt), [SearchCdrIndustrialDataByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCdrIndustrialDataByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## ExposureCdrIndustrialSummary

> Source: [ExposureCdrIndustrialSummary](src/main/kotlin/com/chemicalinsightsapisciapi/api/ExposureCdrIndustrialSummary.kt)

<details>
<summary><code>CdrIndustrialSummaryResponse searchCdrIndustrialSummaryByCichemId(SearchCdrIndustrialSummaryByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns summary of industrial use NAICS categories for a given Chemical Insights Registry of Chemicals Identifier.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    CdrIndustrialSummaryResponse response = client.exposureCdrIndustrialSummary()
            .searchCdrIndustrialSummaryByCichemId(
                    SearchCdrIndustrialSummaryByCichemIdRequest.builder()
                            .cichemId("CICHEM-12345")
                            .build());
    // TODO: Handle 'response' of type CdrIndustrialSummaryResponse
} catch (SearchCdrIndustrialSummaryByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CdrIndustrialSummaryResponse, SearchCdrIndustrialSummaryByCichemIdError> result =
        client.exposureCdrIndustrialSummary().searchCdrIndustrialSummaryByCichemIdAsResult(
                SearchCdrIndustrialSummaryByCichemIdRequest.builder()
                        .cichemId("CICHEM-12345")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<CdrIndustrialSummaryResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchCdrIndustrialSummaryByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchCdrIndustrialSummaryByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchCdrIndustrialSummaryByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[CdrIndustrialSummaryResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/CdrIndustrialSummaryResponse.kt)</code>

**OnError**: <code>[SearchCdrIndustrialSummaryByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCdrIndustrialSummaryByCichemIdError.kt)</code> holding <code>[SearchCdrIndustrialSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCdrIndustrialSummaryByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[CdrIndustrialSummaryResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/CdrIndustrialSummaryResponse.kt), [SearchCdrIndustrialSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCdrIndustrialSummaryByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## ExposureCacheInfrastructure

> Source: [ExposureCacheInfrastructure](src/main/kotlin/com/chemicalinsightsapisciapi/api/ExposureCacheInfrastructure.kt)

<details>
<summary><code>List&lt;CacheStatusResponse&gt; getExposureCacheStatuses()</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns the list of exposure cache names, statuses, and last successful refresh timestamps.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<CacheStatusResponse> response = client.exposureCacheInfrastructure()
            .getExposureCacheStatuses();
    // TODO: Handle 'response' of type List<CacheStatusResponse>
} catch (GetExposureCacheStatusesException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<CacheStatusResponse>, GetExposureCacheStatusesError> result =
        client.exposureCacheInfrastructure().getExposureCacheStatusesAsResult();
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<CacheStatusResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<GetExposureCacheStatusesError>
}
```

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[CacheStatusResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/CacheStatusResponse.kt)&gt;</code>

**OnError**: <code>[GetExposureCacheStatusesException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetExposureCacheStatusesError.kt)</code> holding <code>[GetExposureCacheStatusesError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetExposureCacheStatusesError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[CacheStatusResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/CacheStatusResponse.kt)&gt;, [GetExposureCacheStatusesError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetExposureCacheStatusesError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;ExposureCardResponse&gt; getExposureCardSnapshot()</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns the current exposure card cache snapshot with per-source cichemCount and global totalCount values. During refresh the endpoint returns an empty array.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<ExposureCardResponse> response = client.exposureCacheInfrastructure()
            .getExposureCardSnapshot();
    // TODO: Handle 'response' of type List<ExposureCardResponse>
} catch (GetExposureCardSnapshotException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<ExposureCardResponse>, GetExposureCardSnapshotError> result =
        client.exposureCacheInfrastructure().getExposureCardSnapshotAsResult();
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<ExposureCardResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<GetExposureCardSnapshotError>
}
```

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[ExposureCardResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ExposureCardResponse.kt)&gt;</code>

**OnError**: <code>[GetExposureCardSnapshotException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetExposureCardSnapshotError.kt)</code> holding <code>[GetExposureCardSnapshotError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetExposureCardSnapshotError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[ExposureCardResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ExposureCardResponse.kt)&gt;, [GetExposureCardSnapshotError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetExposureCardSnapshotError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## ExposureExposureInferences

> Source: [ExposureExposureInferences](src/main/kotlin/com/chemicalinsightsapisciapi/api/ExposureExposureInferences.kt)

<details>
<summary><code>List&lt;ExposureInferencesFullResponse&gt; getExposureInferencesByCichemId(GetExposureInferencesByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns exposure inference records for a given Chemical Insights Chemical Identifier.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<ExposureInferencesFullResponse> response = client.exposureExposureInferences()
            .getExposureInferencesByCichemId(GetExposureInferencesByCichemIdRequest.builder()
                    .cichemId("CICHEM000204420")
                    .build());
    // TODO: Handle 'response' of type List<ExposureInferencesFullResponse>
} catch (GetExposureInferencesByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<ExposureInferencesFullResponse>, GetExposureInferencesByCichemIdError> result =
        client.exposureExposureInferences().getExposureInferencesByCichemIdAsResult(
                GetExposureInferencesByCichemIdRequest.builder()
                        .cichemId("CICHEM000204420")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<ExposureInferencesFullResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<GetExposureInferencesByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[GetExposureInferencesByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/GetExposureInferencesByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[ExposureInferencesFullResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ExposureInferencesFullResponse.kt)&gt;</code>

**OnError**: <code>[GetExposureInferencesByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetExposureInferencesByCichemIdError.kt)</code> holding <code>[GetExposureInferencesByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetExposureInferencesByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[ExposureInferencesFullResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ExposureInferencesFullResponse.kt)&gt;, [GetExposureInferencesByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetExposureInferencesByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;ExposureInferencesFullResponse&gt; getExposureInferencesByCichemIds(GetExposureInferencesByCichemIdsRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns exposure inference records for a batch of Chemical Insights Chemical Identifiers.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<ExposureInferencesFullResponse> response = client.exposureExposureInferences()
            .getExposureInferencesByCichemIds(GetExposureInferencesByCichemIdsRequest.builder()
                    .body(ExposureInferencesBatchRequest.builder().build())
                    .build());
    // TODO: Handle 'response' of type List<ExposureInferencesFullResponse>
} catch (GetExposureInferencesByCichemIdsException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<ExposureInferencesFullResponse>, GetExposureInferencesByCichemIdsError> result =
        client.exposureExposureInferences().getExposureInferencesByCichemIdsAsResult(
                GetExposureInferencesByCichemIdsRequest.builder()
                        .body(ExposureInferencesBatchRequest.builder().build())
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<ExposureInferencesFullResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<GetExposureInferencesByCichemIdsError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[GetExposureInferencesByCichemIdsRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/GetExposureInferencesByCichemIdsRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[ExposureInferencesFullResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ExposureInferencesFullResponse.kt)&gt;</code>

**OnError**: <code>[GetExposureInferencesByCichemIdsException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetExposureInferencesByCichemIdsError.kt)</code> holding <code>[GetExposureInferencesByCichemIdsError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetExposureInferencesByCichemIdsError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[ExposureInferencesFullResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ExposureInferencesFullResponse.kt)&gt;, [GetExposureInferencesByCichemIdsError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetExposureInferencesByCichemIdsError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## ExposureFunctionalUse

> Source: [ExposureFunctionalUse](src/main/kotlin/com/chemicalinsightsapisciapi/api/ExposureFunctionalUse.kt)

<details>
<summary><code>FunctionalUseFullSearchResponse searchCollectedFunctionalUseBatchByCichemId(SearchCollectedFunctionalUseBatchByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns collected functional use data records for a batch of Chemical Insights Chemical Identifiers.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    FunctionalUseFullSearchResponse response = client.exposureFunctionalUse()
            .searchCollectedFunctionalUseBatchByCichemId(
                    SearchCollectedFunctionalUseBatchByCichemIdRequest.builder()
                            .body(FunctionalUseBatchRequest.builder().build())
                            .build());
    // TODO: Handle 'response' of type FunctionalUseFullSearchResponse
} catch (SearchCollectedFunctionalUseBatchByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<FunctionalUseFullSearchResponse, SearchCollectedFunctionalUseBatchByCichemIdError> result =
        client.exposureFunctionalUse().searchCollectedFunctionalUseBatchByCichemIdAsResult(
                SearchCollectedFunctionalUseBatchByCichemIdRequest.builder()
                        .body(FunctionalUseBatchRequest.builder().build())
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<FunctionalUseFullSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchCollectedFunctionalUseBatchByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchCollectedFunctionalUseBatchByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchCollectedFunctionalUseBatchByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[FunctionalUseFullSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/FunctionalUseFullSearchResponse.kt)</code>

**OnError**: <code>[SearchCollectedFunctionalUseBatchByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCollectedFunctionalUseBatchByCichemIdError.kt)</code> holding <code>[SearchCollectedFunctionalUseBatchByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCollectedFunctionalUseBatchByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[FunctionalUseFullSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/FunctionalUseFullSearchResponse.kt), [SearchCollectedFunctionalUseBatchByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCollectedFunctionalUseBatchByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>FunctionalUseResponse searchCollectedFunctionalUseByCichemId(SearchCollectedFunctionalUseByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns collected functional use data for a given Chemical Insights Chemical Identifier.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    FunctionalUseResponse response = client.exposureFunctionalUse()
            .searchCollectedFunctionalUseByCichemId(
                    SearchCollectedFunctionalUseByCichemIdRequest.builder()
                            .cichemId("CICHEM-12345")
                            .build());
    // TODO: Handle 'response' of type FunctionalUseResponse
} catch (SearchCollectedFunctionalUseByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<FunctionalUseResponse, SearchCollectedFunctionalUseByCichemIdError> result =
        client.exposureFunctionalUse().searchCollectedFunctionalUseByCichemIdAsResult(
                SearchCollectedFunctionalUseByCichemIdRequest.builder()
                        .cichemId("CICHEM-12345")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<FunctionalUseResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchCollectedFunctionalUseByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchCollectedFunctionalUseByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchCollectedFunctionalUseByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[FunctionalUseResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/FunctionalUseResponse.kt)</code>

**OnError**: <code>[SearchCollectedFunctionalUseByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCollectedFunctionalUseByCichemIdError.kt)</code> holding <code>[SearchCollectedFunctionalUseByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCollectedFunctionalUseByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[FunctionalUseResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/FunctionalUseResponse.kt), [SearchCollectedFunctionalUseByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCollectedFunctionalUseByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>PredictedFunctionalUseFullSearchResponse searchPredictedFunctionalUseBatchByCichemId(SearchPredictedFunctionalUseBatchByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns predicted functional use for a batch of Chemical Insights Chemical Identifiers.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    PredictedFunctionalUseFullSearchResponse response = client.exposureFunctionalUse()
            .searchPredictedFunctionalUseBatchByCichemId(
                    SearchPredictedFunctionalUseBatchByCichemIdRequest.builder()
                            .body(PredictedFunctionalUseBatchRequest.builder().build())
                            .build());
    // TODO: Handle 'response' of type PredictedFunctionalUseFullSearchResponse
} catch (SearchPredictedFunctionalUseBatchByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<PredictedFunctionalUseFullSearchResponse, SearchPredictedFunctionalUseBatchByCichemIdError> result =
        client.exposureFunctionalUse().searchPredictedFunctionalUseBatchByCichemIdAsResult(
                SearchPredictedFunctionalUseBatchByCichemIdRequest.builder()
                        .body(PredictedFunctionalUseBatchRequest.builder().build())
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<PredictedFunctionalUseFullSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchPredictedFunctionalUseBatchByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchPredictedFunctionalUseBatchByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchPredictedFunctionalUseBatchByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[PredictedFunctionalUseFullSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/PredictedFunctionalUseFullSearchResponse.kt)</code>

**OnError**: <code>[SearchPredictedFunctionalUseBatchByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchPredictedFunctionalUseBatchByCichemIdError.kt)</code> holding <code>[SearchPredictedFunctionalUseBatchByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchPredictedFunctionalUseBatchByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[PredictedFunctionalUseFullSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/PredictedFunctionalUseFullSearchResponse.kt), [SearchPredictedFunctionalUseBatchByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchPredictedFunctionalUseBatchByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>PredictedFunctionalUseResponse searchPredictedFunctionalUseByCichemId(SearchPredictedFunctionalUseByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns predicted functional use data for a given Chemical Insights Chemical Identifier.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    PredictedFunctionalUseResponse response = client.exposureFunctionalUse()
            .searchPredictedFunctionalUseByCichemId(
                    SearchPredictedFunctionalUseByCichemIdRequest.builder()
                            .cichemId("CICHEM-12345")
                            .build());
    // TODO: Handle 'response' of type PredictedFunctionalUseResponse
} catch (SearchPredictedFunctionalUseByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<PredictedFunctionalUseResponse, SearchPredictedFunctionalUseByCichemIdError> result =
        client.exposureFunctionalUse().searchPredictedFunctionalUseByCichemIdAsResult(
                SearchPredictedFunctionalUseByCichemIdRequest.builder()
                        .cichemId("CICHEM-12345")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<PredictedFunctionalUseResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchPredictedFunctionalUseByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchPredictedFunctionalUseByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchPredictedFunctionalUseByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[PredictedFunctionalUseResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/PredictedFunctionalUseResponse.kt)</code>

**OnError**: <code>[SearchPredictedFunctionalUseByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchPredictedFunctionalUseByCichemIdError.kt)</code> holding <code>[SearchPredictedFunctionalUseByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchPredictedFunctionalUseByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[PredictedFunctionalUseResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/PredictedFunctionalUseResponse.kt), [SearchPredictedFunctionalUseByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchPredictedFunctionalUseByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## ExposureIntakeExposurePathways

> Source: [ExposureIntakeExposurePathways](src/main/kotlin/com/chemicalinsightsapisciapi/api/ExposureIntakeExposurePathways.kt)

<details>
<summary><code>ExposurePathwaysFullSearchResponse searchExposurePathwaysBatchByCichemId(SearchExposurePathwaysBatchByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns exposure pathway records for a batch of Chemical Insights Chemical Identifiers.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ExposurePathwaysFullSearchResponse response = client.exposureIntakeExposurePathways()
            .searchExposurePathwaysBatchByCichemId(
                    SearchExposurePathwaysBatchByCichemIdRequest.builder()
                            .body(ExposurePathwaysBatchRequest.builder().build())
                            .build());
    // TODO: Handle 'response' of type ExposurePathwaysFullSearchResponse
} catch (SearchExposurePathwaysBatchByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ExposurePathwaysFullSearchResponse, SearchExposurePathwaysBatchByCichemIdError> result =
        client.exposureIntakeExposurePathways().searchExposurePathwaysBatchByCichemIdAsResult(
                SearchExposurePathwaysBatchByCichemIdRequest.builder()
                        .body(ExposurePathwaysBatchRequest.builder().build())
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ExposurePathwaysFullSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchExposurePathwaysBatchByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchExposurePathwaysBatchByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchExposurePathwaysBatchByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ExposurePathwaysFullSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ExposurePathwaysFullSearchResponse.kt)</code>

**OnError**: <code>[SearchExposurePathwaysBatchByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchExposurePathwaysBatchByCichemIdError.kt)</code> holding <code>[SearchExposurePathwaysBatchByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchExposurePathwaysBatchByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[ExposurePathwaysFullSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ExposurePathwaysFullSearchResponse.kt), [SearchExposurePathwaysBatchByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchExposurePathwaysBatchByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>ExposurePathwaysFullSearchResponse searchExposurePathwaysByCichemId(SearchExposurePathwaysByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns predicted exposure pathway probabilities for a given Chemical Insights Chemical Identifier.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ExposurePathwaysFullSearchResponse response = client.exposureIntakeExposurePathways()
            .searchExposurePathwaysByCichemId(SearchExposurePathwaysByCichemIdRequest.builder()
                    .cichemId("CICHEM-001")
                    .build());
    // TODO: Handle 'response' of type ExposurePathwaysFullSearchResponse
} catch (SearchExposurePathwaysByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ExposurePathwaysFullSearchResponse, SearchExposurePathwaysByCichemIdError> result =
        client.exposureIntakeExposurePathways().searchExposurePathwaysByCichemIdAsResult(
                SearchExposurePathwaysByCichemIdRequest.builder().cichemId("CICHEM-001").build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ExposurePathwaysFullSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchExposurePathwaysByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchExposurePathwaysByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchExposurePathwaysByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ExposurePathwaysFullSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ExposurePathwaysFullSearchResponse.kt)</code>

**OnError**: <code>[SearchExposurePathwaysByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchExposurePathwaysByCichemIdError.kt)</code> holding <code>[SearchExposurePathwaysByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchExposurePathwaysByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[ExposurePathwaysFullSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ExposurePathwaysFullSearchResponse.kt), [SearchExposurePathwaysByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchExposurePathwaysByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## ExposureIntakeSummary

> Source: [ExposureIntakeSummary](src/main/kotlin/com/chemicalinsightsapisciapi/api/ExposureIntakeSummary.kt)

<details>
<summary><code>List&lt;ExposureIntakeSummaryResponse&gt; getExposureIntakeSummaryByCichemId(GetExposureIntakeSummaryByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns exposure-intake data for a given Chemical Insights Registry of Chemicals Identifier.
The data combines exposure predictions with exposure inferences for the Total demographic
using the SEEM3-Consensus method.

The response includes:
- Percentile and rank values from both inference and prediction data
- 50th percentile (p50) exposure values from both sources
- Chemical identifier, method, and demographic information

Returns an empty list if no data is found for the given CIChem ID.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<ExposureIntakeSummaryResponse> response = client.exposureIntakeSummary()
            .getExposureIntakeSummaryByCichemId(GetExposureIntakeSummaryByCichemIdRequest.builder()
                    .cichemId("CICHEM000225292")
                    .build());
    // TODO: Handle 'response' of type List<ExposureIntakeSummaryResponse>
} catch (GetExposureIntakeSummaryByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<ExposureIntakeSummaryResponse>, GetExposureIntakeSummaryByCichemIdError> result =
        client.exposureIntakeSummary().getExposureIntakeSummaryByCichemIdAsResult(
                GetExposureIntakeSummaryByCichemIdRequest.builder()
                        .cichemId("CICHEM000225292")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<ExposureIntakeSummaryResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<GetExposureIntakeSummaryByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[GetExposureIntakeSummaryByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/GetExposureIntakeSummaryByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[ExposureIntakeSummaryResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ExposureIntakeSummaryResponse.kt)&gt;</code>

**OnError**: <code>[GetExposureIntakeSummaryByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetExposureIntakeSummaryByCichemIdError.kt)</code> holding <code>[GetExposureIntakeSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetExposureIntakeSummaryByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[ExposureIntakeSummaryResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ExposureIntakeSummaryResponse.kt)&gt;, [GetExposureIntakeSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetExposureIntakeSummaryByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## ExposureListPresence

> Source: [ExposureListPresence](src/main/kotlin/com/chemicalinsightsapisciapi/api/ExposureListPresence.kt)

<details>
<summary><code>ListPresenceResponse getListPresenceByCichemId(GetListPresenceByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns list presence data for a given Chemical Insights Registry of Chemicals Identifier.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ListPresenceResponse response = client.exposureListPresence().getListPresenceByCichemId(
            GetListPresenceByCichemIdRequest.builder().cichemId("CICHEM-12345").build());
    // TODO: Handle 'response' of type ListPresenceResponse
} catch (GetListPresenceByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ListPresenceResponse, GetListPresenceByCichemIdError> result =
        client.exposureListPresence().getListPresenceByCichemIdAsResult(
                GetListPresenceByCichemIdRequest.builder().cichemId("CICHEM-12345").build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ListPresenceResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<GetListPresenceByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[GetListPresenceByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/GetListPresenceByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ListPresenceResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ListPresenceResponse.kt)</code>

**OnError**: <code>[GetListPresenceByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetListPresenceByCichemIdError.kt)</code> holding <code>[GetListPresenceByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetListPresenceByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[ListPresenceResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ListPresenceResponse.kt), [GetListPresenceByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetListPresenceByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>ListPresenceFullSearchResponse searchListPresenceBatchByCichemId(SearchListPresenceBatchByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns list presence data records for a batch of Chemical Insights Chemical Identifiers.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ListPresenceFullSearchResponse response = client.exposureListPresence()
            .searchListPresenceBatchByCichemId(SearchListPresenceBatchByCichemIdRequest.builder()
                    .body(ListPresenceBatchRequest.builder().build())
                    .build());
    // TODO: Handle 'response' of type ListPresenceFullSearchResponse
} catch (SearchListPresenceBatchByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ListPresenceFullSearchResponse, SearchListPresenceBatchByCichemIdError> result =
        client.exposureListPresence().searchListPresenceBatchByCichemIdAsResult(
                SearchListPresenceBatchByCichemIdRequest.builder()
                        .body(ListPresenceBatchRequest.builder().build())
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ListPresenceFullSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchListPresenceBatchByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchListPresenceBatchByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchListPresenceBatchByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ListPresenceFullSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ListPresenceFullSearchResponse.kt)</code>

**OnError**: <code>[SearchListPresenceBatchByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchListPresenceBatchByCichemIdError.kt)</code> holding <code>[SearchListPresenceBatchByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchListPresenceBatchByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[ListPresenceFullSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ListPresenceFullSearchResponse.kt), [SearchListPresenceBatchByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchListPresenceBatchByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## ExposureMedia

> Source: [ExposureMedia](src/main/kotlin/com/chemicalinsightsapisciapi/api/ExposureMedia.kt)

<details>
<summary><code>List&lt;MediaResponse&gt; getAllMedia()</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns all distinct harmonized medium values from sample summaries (with detection_count > 0) and study detections.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<MediaResponse> response = client.exposureMedia().getAllMedia();
    // TODO: Handle 'response' of type List<MediaResponse>
} catch (GetAllMediaException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<MediaResponse>, GetAllMediaError> result = client.exposureMedia()
        .getAllMediaAsResult();
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<MediaResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<GetAllMediaError>
}
```

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[MediaResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/MediaResponse.kt)&gt;</code>

**OnError**: <code>[GetAllMediaException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetAllMediaError.kt)</code> holding <code>[GetAllMediaError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetAllMediaError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[MediaResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/MediaResponse.kt)&gt;, [GetAllMediaError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetAllMediaError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;MediaResponse&gt; getMediaByCichemId(GetMediaByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns distinct harmonized medium values for a specific CICHEM ID from sample summaries (with detection_count > 0) and study detections.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<MediaResponse> response = client.exposureMedia().getMediaByCichemId(
            GetMediaByCichemIdRequest.builder().cichemId("CICHEM000200063").build());
    // TODO: Handle 'response' of type List<MediaResponse>
} catch (GetMediaByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<MediaResponse>, GetMediaByCichemIdError> result = client.exposureMedia()
        .getMediaByCichemIdAsResult(GetMediaByCichemIdRequest.builder()
                .cichemId("CICHEM000200063")
                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<MediaResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<GetMediaByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[GetMediaByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/GetMediaByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[MediaResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/MediaResponse.kt)&gt;</code>

**OnError**: <code>[GetMediaByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetMediaByCichemIdError.kt)</code> holding <code>[GetMediaByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetMediaByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[MediaResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/MediaResponse.kt)&gt;, [GetMediaByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetMediaByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## ExposureProductCategories

> Source: [ExposureProductCategories](src/main/kotlin/com/chemicalinsightsapisciapi/api/ExposureProductCategories.kt)

<details>
<summary><code>ProductCategoryFullSearchResponse searchProductCategoriesBatchByCichemId(SearchProductCategoriesBatchByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns product category records for a batch of Chemical Insights Chemical Identifiers.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ProductCategoryFullSearchResponse response = client.exposureProductCategories()
            .searchProductCategoriesBatchByCichemId(
                    SearchProductCategoriesBatchByCichemIdRequest.builder()
                            .body(ProductCategoryBatchRequest.builder().build())
                            .build());
    // TODO: Handle 'response' of type ProductCategoryFullSearchResponse
} catch (SearchProductCategoriesBatchByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ProductCategoryFullSearchResponse, SearchProductCategoriesBatchByCichemIdError> result =
        client.exposureProductCategories().searchProductCategoriesBatchByCichemIdAsResult(
                SearchProductCategoriesBatchByCichemIdRequest.builder()
                        .body(ProductCategoryBatchRequest.builder().build())
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ProductCategoryFullSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchProductCategoriesBatchByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchProductCategoriesBatchByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchProductCategoriesBatchByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ProductCategoryFullSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ProductCategoryFullSearchResponse.kt)</code>

**OnError**: <code>[SearchProductCategoriesBatchByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchProductCategoriesBatchByCichemIdError.kt)</code> holding <code>[SearchProductCategoriesBatchByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchProductCategoriesBatchByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[ProductCategoryFullSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ProductCategoryFullSearchResponse.kt), [SearchProductCategoriesBatchByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchProductCategoriesBatchByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>ProductCategoryResponse searchProductCategoriesByCichemId(SearchProductCategoriesByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns product categories for a given Chemical Insights Registry of Chemicals Identifier.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ProductCategoryResponse response = client.exposureProductCategories()
            .searchProductCategoriesByCichemId(SearchProductCategoriesByCichemIdRequest.builder()
                    .cichemId("CICHEM-12345")
                    .build());
    // TODO: Handle 'response' of type ProductCategoryResponse
} catch (SearchProductCategoriesByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ProductCategoryResponse, SearchProductCategoriesByCichemIdError> result =
        client.exposureProductCategories().searchProductCategoriesByCichemIdAsResult(
                SearchProductCategoriesByCichemIdRequest.builder()
                        .cichemId("CICHEM-12345")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ProductCategoryResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchProductCategoriesByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchProductCategoriesByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchProductCategoriesByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ProductCategoryResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ProductCategoryResponse.kt)</code>

**OnError**: <code>[SearchProductCategoriesByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchProductCategoriesByCichemIdError.kt)</code> holding <code>[SearchProductCategoriesByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchProductCategoriesByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[ProductCategoryResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ProductCategoryResponse.kt), [SearchProductCategoriesByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchProductCategoriesByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## ExposureProductComposition

> Source: [ExposureProductComposition](src/main/kotlin/com/chemicalinsightsapisciapi/api/ExposureProductComposition.kt)

<details>
<summary><code>ProductCompositionFullSearchResponse searchProductCompositionsBatchByCichemId(SearchProductCompositionsBatchByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns product composition records for a batch of Chemical Insights Chemical Identifiers.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ProductCompositionFullSearchResponse response = client.exposureProductComposition()
            .searchProductCompositionsBatchByCichemId(
                    SearchProductCompositionsBatchByCichemIdRequest.builder()
                            .body(ProductCompositionBatchRequest.builder().build())
                            .build());
    // TODO: Handle 'response' of type ProductCompositionFullSearchResponse
} catch (SearchProductCompositionsBatchByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ProductCompositionFullSearchResponse, SearchProductCompositionsBatchByCichemIdError> result =
        client.exposureProductComposition().searchProductCompositionsBatchByCichemIdAsResult(
                SearchProductCompositionsBatchByCichemIdRequest.builder()
                        .body(ProductCompositionBatchRequest.builder().build())
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ProductCompositionFullSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchProductCompositionsBatchByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchProductCompositionsBatchByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchProductCompositionsBatchByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ProductCompositionFullSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ProductCompositionFullSearchResponse.kt)</code>

**OnError**: <code>[SearchProductCompositionsBatchByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchProductCompositionsBatchByCichemIdError.kt)</code> holding <code>[SearchProductCompositionsBatchByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchProductCompositionsBatchByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[ProductCompositionFullSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ProductCompositionFullSearchResponse.kt), [SearchProductCompositionsBatchByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchProductCompositionsBatchByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>ProductCompositionResponse searchProductCompositionsByCichemId(SearchProductCompositionsByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns product compositions for a given Chemical Insights Registry of Chemicals Identifier.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ProductCompositionResponse response = client.exposureProductComposition()
            .searchProductCompositionsByCichemId(
                    SearchProductCompositionsByCichemIdRequest.builder()
                            .cichemId("CICHEM-12345")
                            .build());
    // TODO: Handle 'response' of type ProductCompositionResponse
} catch (SearchProductCompositionsByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ProductCompositionResponse, SearchProductCompositionsByCichemIdError> result =
        client.exposureProductComposition().searchProductCompositionsByCichemIdAsResult(
                SearchProductCompositionsByCichemIdRequest.builder()
                        .cichemId("CICHEM-12345")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ProductCompositionResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchProductCompositionsByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchProductCompositionsByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchProductCompositionsByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ProductCompositionResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ProductCompositionResponse.kt)</code>

**OnError**: <code>[SearchProductCompositionsByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchProductCompositionsByCichemIdError.kt)</code> holding <code>[SearchProductCompositionsByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchProductCompositionsByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[ProductCompositionResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ProductCompositionResponse.kt), [SearchProductCompositionsByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchProductCompositionsByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## ExposureUseFunctionCategoryDefinitions

> Source: [ExposureUseFunctionCategoryDefinitions](src/main/kotlin/com/chemicalinsightsapisciapi/api/ExposureUseFunctionCategoryDefinitions.kt)

<details>
<summary><code>FunctionCategoryDefinitionDetailSearchResponse searchFunctionCategoryDefinitionsByFunctionCategory(SearchFunctionCategoryDefinitionsByFunctionCategoryRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns function category definition records for a given function category value.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    FunctionCategoryDefinitionDetailSearchResponse response =
            client.exposureUseFunctionCategoryDefinitions()
                    .searchFunctionCategoryDefinitionsByFunctionCategory(
                            SearchFunctionCategoryDefinitionsByFunctionCategoryRequest.builder()
                                    .functionCategory("Adhesives and Sealants")
                                    .build());
    // TODO: Handle 'response' of type FunctionCategoryDefinitionDetailSearchResponse
} catch (SearchFunctionCategoryDefinitionsByFunctionCategoryException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<FunctionCategoryDefinitionDetailSearchResponse, SearchFunctionCategoryDefinitionsByFunctionCategoryError> result =
        client.exposureUseFunctionCategoryDefinitions()
                .searchFunctionCategoryDefinitionsByFunctionCategoryAsResult(
                        SearchFunctionCategoryDefinitionsByFunctionCategoryRequest.builder()
                                .functionCategory("Adhesives and Sealants")
                                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<FunctionCategoryDefinitionDetailSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchFunctionCategoryDefinitionsByFunctionCategoryError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchFunctionCategoryDefinitionsByFunctionCategoryRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchFunctionCategoryDefinitionsByFunctionCategoryRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[FunctionCategoryDefinitionDetailSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/FunctionCategoryDefinitionDetailSearchResponse.kt)</code>

**OnError**: <code>[SearchFunctionCategoryDefinitionsByFunctionCategoryException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchFunctionCategoryDefinitionsByFunctionCategoryError.kt)</code> holding <code>[SearchFunctionCategoryDefinitionsByFunctionCategoryError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchFunctionCategoryDefinitionsByFunctionCategoryError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[FunctionCategoryDefinitionDetailSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/FunctionCategoryDefinitionDetailSearchResponse.kt), [SearchFunctionCategoryDefinitionsByFunctionCategoryError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchFunctionCategoryDefinitionsByFunctionCategoryError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## ExposureUseListPresenceKeywordDefinitions

> Source: [ExposureUseListPresenceKeywordDefinitions](src/main/kotlin/com/chemicalinsightsapisciapi/api/ExposureUseListPresenceKeywordDefinitions.kt)

<details>
<summary><code>ListPresenceKeywordDefinitionDetailSearchResponse searchListPresenceKeywordDefinitionsByKeyword(SearchListPresenceKeywordDefinitionsByKeywordRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns list presence keyword definition records for a given list presence keyword value (exact match).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ListPresenceKeywordDefinitionDetailSearchResponse response =
            client.exposureUseListPresenceKeywordDefinitions()
                    .searchListPresenceKeywordDefinitionsByKeyword(
                            SearchListPresenceKeywordDefinitionsByKeywordRequest.builder()
                                    .keyword("Cosmetics")
                                    .build());
    // TODO: Handle 'response' of type ListPresenceKeywordDefinitionDetailSearchResponse
} catch (SearchListPresenceKeywordDefinitionsByKeywordException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ListPresenceKeywordDefinitionDetailSearchResponse, SearchListPresenceKeywordDefinitionsByKeywordError> result =
        client.exposureUseListPresenceKeywordDefinitions()
                .searchListPresenceKeywordDefinitionsByKeywordAsResult(
                        SearchListPresenceKeywordDefinitionsByKeywordRequest.builder()
                                .keyword("Cosmetics")
                                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ListPresenceKeywordDefinitionDetailSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchListPresenceKeywordDefinitionsByKeywordError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchListPresenceKeywordDefinitionsByKeywordRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchListPresenceKeywordDefinitionsByKeywordRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ListPresenceKeywordDefinitionDetailSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ListPresenceKeywordDefinitionDetailSearchResponse.kt)</code>

**OnError**: <code>[SearchListPresenceKeywordDefinitionsByKeywordException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchListPresenceKeywordDefinitionsByKeywordError.kt)</code> holding <code>[SearchListPresenceKeywordDefinitionsByKeywordError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchListPresenceKeywordDefinitionsByKeywordError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[ListPresenceKeywordDefinitionDetailSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ListPresenceKeywordDefinitionDetailSearchResponse.kt), [SearchListPresenceKeywordDefinitionsByKeywordError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchListPresenceKeywordDefinitionsByKeywordError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## ExposureUsePucDefinitions

> Source: [ExposureUsePucDefinitions](src/main/kotlin/com/chemicalinsightsapisciapi/api/ExposureUsePucDefinitions.kt)

<details>
<summary><code>PucDefinitionDetailSearchResponse searchPucDefinitionsByPucShort(SearchPucDefinitionsByPucShortRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns PUC definition records for a given PUC short name value (exact match, uses index).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    PucDefinitionDetailSearchResponse response = client.exposureUsePucDefinitions()
            .searchPucDefinitionsByPucShort(SearchPucDefinitionsByPucShortRequest.builder()
                    .pucShort(
                            "Arts, Crafts, and Office Supplies_art and craft supplies_paints and finishes")
                    .build());
    // TODO: Handle 'response' of type PucDefinitionDetailSearchResponse
} catch (SearchPucDefinitionsByPucShortException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<PucDefinitionDetailSearchResponse, SearchPucDefinitionsByPucShortError> result =
        client.exposureUsePucDefinitions().searchPucDefinitionsByPucShortAsResult(
                SearchPucDefinitionsByPucShortRequest.builder()
                        .pucShort(
                                "Arts, Crafts, and Office Supplies_art and craft supplies_paints and finishes")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<PucDefinitionDetailSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchPucDefinitionsByPucShortError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchPucDefinitionsByPucShortRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchPucDefinitionsByPucShortRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[PucDefinitionDetailSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/PucDefinitionDetailSearchResponse.kt)</code>

**OnError**: <code>[SearchPucDefinitionsByPucShortException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchPucDefinitionsByPucShortError.kt)</code> holding <code>[SearchPucDefinitionsByPucShortError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchPucDefinitionsByPucShortError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[PucDefinitionDetailSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/PucDefinitionDetailSearchResponse.kt), [SearchPucDefinitionsByPucShortError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchPucDefinitionsByPucShortError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## ExposureUseCollections

> Source: [ExposureUseCollections](src/main/kotlin/com/chemicalinsightsapisciapi/api/ExposureUseCollections.kt)

<details>
<summary><code>List&lt;UseCollectionsCollectionResponse&gt; listUseCollections()</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns all grouped unique collection definitions including derived totalChemicals.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<UseCollectionsCollectionResponse> response = client.exposureUseCollections()
            .listUseCollections();
    // TODO: Handle 'response' of type List<UseCollectionsCollectionResponse>
} catch (ListUseCollectionsException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<UseCollectionsCollectionResponse>, ListUseCollectionsError> result =
        client.exposureUseCollections().listUseCollectionsAsResult();
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<UseCollectionsCollectionResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ListUseCollectionsError>
}
```

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[UseCollectionsCollectionResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/UseCollectionsCollectionResponse.kt)&gt;</code>

**OnError**: <code>[ListUseCollectionsException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/ListUseCollectionsError.kt)</code> holding <code>[ListUseCollectionsError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/ListUseCollectionsError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[UseCollectionsCollectionResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/UseCollectionsCollectionResponse.kt)&gt;, [ListUseCollectionsError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/ListUseCollectionsError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## ExposureUseSummary

> Source: [ExposureUseSummary](src/main/kotlin/com/chemicalinsightsapisciapi/api/ExposureUseSummary.kt)

<details>
<summary><code>List&lt;ExposureUseSummaryResponse&gt; getExposureUseSummaryByCichemId(GetExposureUseSummaryByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns an executive summary of exposure-use data for a given Chemical Insights Registry of Chemicals Identifier.
The summary includes aggregated counts across multiple data sources:
- Product Use Categories
- CDR Consumer Categories
- CDR NAICS Codes
- Products
- Reported Functions
- Predicted Functions (probability > 0.9)
- List Presence Keywords

Results are ordered by display_order for consistent UI presentation.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<ExposureUseSummaryResponse> response = client.exposureUseSummary()
            .getExposureUseSummaryByCichemId(GetExposureUseSummaryByCichemIdRequest.builder()
                    .cichemId("CICHEM000225292")
                    .build());
    // TODO: Handle 'response' of type List<ExposureUseSummaryResponse>
} catch (GetExposureUseSummaryByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<ExposureUseSummaryResponse>, GetExposureUseSummaryByCichemIdError> result =
        client.exposureUseSummary().getExposureUseSummaryByCichemIdAsResult(
                GetExposureUseSummaryByCichemIdRequest.builder()
                        .cichemId("CICHEM000225292")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<ExposureUseSummaryResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<GetExposureUseSummaryByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[GetExposureUseSummaryByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/GetExposureUseSummaryByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[ExposureUseSummaryResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ExposureUseSummaryResponse.kt)&gt;</code>

**OnError**: <code>[GetExposureUseSummaryByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetExposureUseSummaryByCichemIdError.kt)</code> holding <code>[GetExposureUseSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetExposureUseSummaryByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[ExposureUseSummaryResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ExposureUseSummaryResponse.kt)&gt;, [GetExposureUseSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetExposureUseSummaryByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## GridConfig

> Source: [GridConfig](src/main/kotlin/com/chemicalinsightsapisciapi/api/GridConfig.kt)

<details>
<summary><code>List&lt;GridColumnCreatedResponse&gt; createColumns(CreateColumnsRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Creates column definitions in ui.ui_grid_column for the given grid. Accepts a non-empty array of column definitions. All columns are validated before any are inserted (all-or-nothing). fieldName, displayOrder, and rowGroupIndex must be unique within the submitted array and across existing columns.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<GridColumnCreatedResponse> response = client.gridConfig().createColumns(
            CreateColumnsRequest.builder()
                    .gridKey("study-results")
                    .body(Arrays.asList(GridColumnConfigRequest.builder().build()))
                    .build());
    // TODO: Handle 'response' of type List<GridColumnCreatedResponse>
} catch (CreateColumnsException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<GridColumnCreatedResponse>, CreateColumnsError> result = client.gridConfig()
        .createColumnsAsResult(CreateColumnsRequest.builder()
                .gridKey("study-results")
                .body(Arrays.asList(GridColumnConfigRequest.builder().build()))
                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<GridColumnCreatedResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<CreateColumnsError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[CreateColumnsRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/CreateColumnsRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[GridColumnCreatedResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/GridColumnCreatedResponse.kt)&gt;</code>

**OnError**: <code>[CreateColumnsException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/CreateColumnsError.kt)</code> holding <code>[CreateColumnsError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/CreateColumnsError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[GridColumnCreatedResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/GridColumnCreatedResponse.kt)&gt;, [CreateColumnsError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/CreateColumnsError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>GridConfigResponse createGrid(CreateGridRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Creates a new grid record in ui.ui_grid. Returns the created grid with an empty columns list.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    GridConfigResponse response = client.gridConfig().createGrid(
            CreateGridRequest.builder().body(GridConfigRequest.builder().build()).build());
    // TODO: Handle 'response' of type GridConfigResponse
} catch (CreateGridException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<GridConfigResponse, CreateGridError> result = client.gridConfig().createGridAsResult(
        CreateGridRequest.builder().body(GridConfigRequest.builder().build()).build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<GridConfigResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<CreateGridError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[CreateGridRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/CreateGridRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[GridConfigResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/GridConfigResponse.kt)</code>

**OnError**: <code>[CreateGridException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/CreateGridError.kt)</code> holding <code>[CreateGridError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/CreateGridError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[GridConfigResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/GridConfigResponse.kt), [CreateGridError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/CreateGridError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>GridConfigResponse getByGridKey(GetByGridKeyRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns the grid configuration including ordered active column definitions for the given unique grid key. Only active grids and active columns are returned. Columns are ordered by display order. When detailGridKey is set, the detail grid is loaded and included one level deep.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    GridConfigResponse response = client.gridConfig().getByGridKey(
            GetByGridKeyRequest.builder().gridKey("traditional-toxicity-results").build());
    // TODO: Handle 'response' of type GridConfigResponse
} catch (GetByGridKeyException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<GridConfigResponse, GetByGridKeyError> result = client.gridConfig().getByGridKeyAsResult(
        GetByGridKeyRequest.builder().gridKey("traditional-toxicity-results").build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<GridConfigResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<GetByGridKeyError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[GetByGridKeyRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/GetByGridKeyRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[GridConfigResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/GridConfigResponse.kt)</code>

**OnError**: <code>[GetByGridKeyException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByGridKeyError.kt)</code> holding <code>[GetByGridKeyError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByGridKeyError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[GridConfigResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/GridConfigResponse.kt), [GetByGridKeyError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByGridKeyError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## HtppCategorySummary

> Source: [HtppCategorySummary](src/main/kotlin/com/chemicalinsightsapisciapi/api/HtppCategorySummary.kt)

<details>
<summary><code>List&lt;HtppCategorySummaryResponse&gt; searchHtppCategoryBatchByCichemId(SearchHtppCategoryBatchByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns HTPP category records for a batch of Chemical Insights Unique Chemical IDs.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<HtppCategorySummaryResponse> response = client.htppCategorySummary()
            .searchHtppCategoryBatchByCichemId(SearchHtppCategoryBatchByCichemIdRequest.builder()
                    .body(HtppCategoryBatchRequest.builder().build())
                    .build());
    // TODO: Handle 'response' of type List<HtppCategorySummaryResponse>
} catch (SearchHtppCategoryBatchByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<HtppCategorySummaryResponse>, SearchHtppCategoryBatchByCichemIdError> result =
        client.htppCategorySummary().searchHtppCategoryBatchByCichemIdAsResult(
                SearchHtppCategoryBatchByCichemIdRequest.builder()
                        .body(HtppCategoryBatchRequest.builder().build())
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<HtppCategorySummaryResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchHtppCategoryBatchByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchHtppCategoryBatchByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchHtppCategoryBatchByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[HtppCategorySummaryResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/HtppCategorySummaryResponse.kt)&gt;</code>

**OnError**: <code>[SearchHtppCategoryBatchByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchHtppCategoryBatchByCichemIdError.kt)</code> holding <code>[SearchHtppCategoryBatchByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchHtppCategoryBatchByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[HtppCategorySummaryResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/HtppCategorySummaryResponse.kt)&gt;, [SearchHtppCategoryBatchByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchHtppCategoryBatchByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;HtppCategorySummaryResponse&gt; searchHtppCategoryByCichemId(SearchHtppCategoryByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns HTPP category records for one Chemical Insights Unique Chemical ID. Empty matches return empty list.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<HtppCategorySummaryResponse> response = client.htppCategorySummary()
            .searchHtppCategoryByCichemId(SearchHtppCategoryByCichemIdRequest.builder()
                    .cichemId("CICHEM010365120")
                    .build());
    // TODO: Handle 'response' of type List<HtppCategorySummaryResponse>
} catch (SearchHtppCategoryByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<HtppCategorySummaryResponse>, SearchHtppCategoryByCichemIdError> result =
        client.htppCategorySummary().searchHtppCategoryByCichemIdAsResult(
                SearchHtppCategoryByCichemIdRequest.builder().cichemId("CICHEM010365120").build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<HtppCategorySummaryResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchHtppCategoryByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchHtppCategoryByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchHtppCategoryByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[HtppCategorySummaryResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/HtppCategorySummaryResponse.kt)&gt;</code>

**OnError**: <code>[SearchHtppCategoryByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchHtppCategoryByCichemIdError.kt)</code> holding <code>[SearchHtppCategoryByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchHtppCategoryByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[HtppCategorySummaryResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/HtppCategorySummaryResponse.kt)&gt;, [SearchHtppCategoryByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchHtppCategoryByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## HazardCarcinogenicClassification

> Source: [HazardCarcinogenicClassification](src/main/kotlin/com/chemicalinsightsapisciapi/api/HazardCarcinogenicClassification.kt)

<details>
<summary><code>CarcinogenicClassificationSearchResponse searchCarcinogenicClassificationBatchByCichemId(SearchCarcinogenicClassificationBatchByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns carcinogenic classification records for a batch of Chemical Insights Unique Chemical IDs.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    CarcinogenicClassificationSearchResponse response = client.hazardCarcinogenicClassification()
            .searchCarcinogenicClassificationBatchByCichemId(
                    SearchCarcinogenicClassificationBatchByCichemIdRequest.builder()
                            .body(CarcinogenicClassificationBatchByCichemIdRequest.builder()
                                    .cichemIds(Arrays.asList("some example string"))
                                    .build())
                            .build());
    // TODO: Handle 'response' of type CarcinogenicClassificationSearchResponse
} catch (SearchCarcinogenicClassificationBatchByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CarcinogenicClassificationSearchResponse, SearchCarcinogenicClassificationBatchByCichemIdError> result =
        client.hazardCarcinogenicClassification()
                .searchCarcinogenicClassificationBatchByCichemIdAsResult(
                        SearchCarcinogenicClassificationBatchByCichemIdRequest.builder()
                                .body(CarcinogenicClassificationBatchByCichemIdRequest.builder()
                                        .cichemIds(Arrays.asList("some example string"))
                                        .build())
                                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<CarcinogenicClassificationSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchCarcinogenicClassificationBatchByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchCarcinogenicClassificationBatchByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchCarcinogenicClassificationBatchByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[CarcinogenicClassificationSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/CarcinogenicClassificationSearchResponse.kt)</code>

**OnError**: <code>[SearchCarcinogenicClassificationBatchByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCarcinogenicClassificationBatchByCichemIdError.kt)</code> holding <code>[SearchCarcinogenicClassificationBatchByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCarcinogenicClassificationBatchByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[CarcinogenicClassificationSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/CarcinogenicClassificationSearchResponse.kt), [SearchCarcinogenicClassificationBatchByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCarcinogenicClassificationBatchByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CarcinogenicClassificationSearchResponse searchCarcinogenicClassificationByCichemId(SearchCarcinogenicClassificationByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns carcinogenic classification records for one Chemical Insights Unique Chemical ID. Empty matches return data=[].

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    CarcinogenicClassificationSearchResponse response = client.hazardCarcinogenicClassification()
            .searchCarcinogenicClassificationByCichemId(
                    SearchCarcinogenicClassificationByCichemIdRequest.builder()
                            .cichemId("CICHEM000215970")
                            .build());
    // TODO: Handle 'response' of type CarcinogenicClassificationSearchResponse
} catch (SearchCarcinogenicClassificationByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CarcinogenicClassificationSearchResponse, SearchCarcinogenicClassificationByCichemIdError> result =
        client.hazardCarcinogenicClassification()
                .searchCarcinogenicClassificationByCichemIdAsResult(
                        SearchCarcinogenicClassificationByCichemIdRequest.builder()
                                .cichemId("CICHEM000215970")
                                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<CarcinogenicClassificationSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchCarcinogenicClassificationByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchCarcinogenicClassificationByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchCarcinogenicClassificationByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[CarcinogenicClassificationSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/CarcinogenicClassificationSearchResponse.kt)</code>

**OnError**: <code>[SearchCarcinogenicClassificationByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCarcinogenicClassificationByCichemIdError.kt)</code> holding <code>[SearchCarcinogenicClassificationByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCarcinogenicClassificationByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[CarcinogenicClassificationSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/CarcinogenicClassificationSearchResponse.kt), [SearchCarcinogenicClassificationByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCarcinogenicClassificationByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## HazardSkinSensitization

> Source: [HazardSkinSensitization](src/main/kotlin/com/chemicalinsightsapisciapi/api/HazardSkinSensitization.kt)

<details>
<summary><code>SkinSensitizationSummarySearchResponse searchSkinSensitization(SearchSkinSensitizationRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns all skin sensitization records filtered by cichem_id. Results have no guaranteed order.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    SkinSensitizationSummarySearchResponse response = client.hazardSkinSensitization()
            .searchSkinSensitization(SearchSkinSensitizationRequest.builder()
                    .cichemId("CICHEM000278713")
                    .build());
    // TODO: Handle 'response' of type SkinSensitizationSummarySearchResponse
} catch (SearchSkinSensitizationException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<SkinSensitizationSummarySearchResponse, SearchSkinSensitizationError> result =
        client.hazardSkinSensitization().searchSkinSensitizationAsResult(
                SearchSkinSensitizationRequest.builder().cichemId("CICHEM000278713").build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<SkinSensitizationSummarySearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchSkinSensitizationError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchSkinSensitizationRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchSkinSensitizationRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[SkinSensitizationSummarySearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/SkinSensitizationSummarySearchResponse.kt)</code>

**OnError**: <code>[SearchSkinSensitizationException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchSkinSensitizationError.kt)</code> holding <code>[SearchSkinSensitizationError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchSkinSensitizationError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[SkinSensitizationSummarySearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/SkinSensitizationSummarySearchResponse.kt), [SearchSkinSensitizationError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchSkinSensitizationError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>SkinSensitizationSummarySearchResponse searchSkinSensitizationBatchByCichemId(SearchSkinSensitizationBatchByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns all skin sensitization records for a batch of Chemical Insights Unique Chemical IDs. Results have no guaranteed order.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    SkinSensitizationSummarySearchResponse response = client.hazardSkinSensitization()
            .searchSkinSensitizationBatchByCichemId(
                    SearchSkinSensitizationBatchByCichemIdRequest.builder()
                            .body(SkinSensitizationByCichemIdBatchRequest.builder()
                                    .cichemIds(Arrays.asList("some example string"))
                                    .build())
                            .build());
    // TODO: Handle 'response' of type SkinSensitizationSummarySearchResponse
} catch (SearchSkinSensitizationBatchByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<SkinSensitizationSummarySearchResponse, SearchSkinSensitizationBatchByCichemIdError> result =
        client.hazardSkinSensitization().searchSkinSensitizationBatchByCichemIdAsResult(
                SearchSkinSensitizationBatchByCichemIdRequest.builder()
                        .body(SkinSensitizationByCichemIdBatchRequest.builder()
                                .cichemIds(Arrays.asList("some example string"))
                                .build())
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<SkinSensitizationSummarySearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchSkinSensitizationBatchByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchSkinSensitizationBatchByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchSkinSensitizationBatchByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[SkinSensitizationSummarySearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/SkinSensitizationSummarySearchResponse.kt)</code>

**OnError**: <code>[SearchSkinSensitizationBatchByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchSkinSensitizationBatchByCichemIdError.kt)</code> holding <code>[SearchSkinSensitizationBatchByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchSkinSensitizationBatchByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[SkinSensitizationSummarySearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/SkinSensitizationSummarySearchResponse.kt), [SearchSkinSensitizationBatchByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchSkinSensitizationBatchByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>SkinSensitizationSummarySearchResponse searchSkinSensitizationByCichemId(SearchSkinSensitizationByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns all skin sensitization records for one Chemical Insights Unique Chemical ID. Results have no guaranteed order. Empty matches return data=[].

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    SkinSensitizationSummarySearchResponse response = client.hazardSkinSensitization()
            .searchSkinSensitizationByCichemId(SearchSkinSensitizationByCichemIdRequest.builder()
                    .cichemId("CICHEM000278713")
                    .build());
    // TODO: Handle 'response' of type SkinSensitizationSummarySearchResponse
} catch (SearchSkinSensitizationByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<SkinSensitizationSummarySearchResponse, SearchSkinSensitizationByCichemIdError> result =
        client.hazardSkinSensitization().searchSkinSensitizationByCichemIdAsResult(
                SearchSkinSensitizationByCichemIdRequest.builder()
                        .cichemId("CICHEM000278713")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<SkinSensitizationSummarySearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchSkinSensitizationByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchSkinSensitizationByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchSkinSensitizationByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[SkinSensitizationSummarySearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/SkinSensitizationSummarySearchResponse.kt)</code>

**OnError**: <code>[SearchSkinSensitizationByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchSkinSensitizationByCichemIdError.kt)</code> holding <code>[SearchSkinSensitizationByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchSkinSensitizationByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[SkinSensitizationSummarySearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/SkinSensitizationSummarySearchResponse.kt), [SearchSkinSensitizationByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchSkinSensitizationByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## HazardTargetedAssaysAssayAnnotation

> Source: [HazardTargetedAssaysAssayAnnotation](src/main/kotlin/com/chemicalinsightsapisciapi/api/HazardTargetedAssaysAssayAnnotation.kt)

<details>
<summary><code>AssayAnnotationsSearchResponse searchAssayAnnotationsByAeid(SearchAssayAnnotationsByAeidRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns assay annotation records for an invitrodb assay endpoint id (aeid).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    AssayAnnotationsSearchResponse response = client.hazardTargetedAssaysAssayAnnotation()
            .searchAssayAnnotationsByAeid(SearchAssayAnnotationsByAeidRequest.builder()
                    .aeid(1)
                    .build());
    // TODO: Handle 'response' of type AssayAnnotationsSearchResponse
} catch (SearchAssayAnnotationsByAeidException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<AssayAnnotationsSearchResponse, SearchAssayAnnotationsByAeidError> result =
        client.hazardTargetedAssaysAssayAnnotation().searchAssayAnnotationsByAeidAsResult(
                SearchAssayAnnotationsByAeidRequest.builder().aeid(1).build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<AssayAnnotationsSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchAssayAnnotationsByAeidError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchAssayAnnotationsByAeidRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchAssayAnnotationsByAeidRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[AssayAnnotationsSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/AssayAnnotationsSearchResponse.kt)</code>

**OnError**: <code>[SearchAssayAnnotationsByAeidException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayAnnotationsByAeidError.kt)</code> holding <code>[SearchAssayAnnotationsByAeidError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayAnnotationsByAeidError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[AssayAnnotationsSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/AssayAnnotationsSearchResponse.kt), [SearchAssayAnnotationsByAeidError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayAnnotationsByAeidError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>AssayAnnotationsSearchResponse searchAssayAnnotationsByAssayName(SearchAssayAnnotationsByAssayNameRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns assay annotation records matching a human-readable assay name (case-insensitive).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    AssayAnnotationsSearchResponse response = client.hazardTargetedAssaysAssayAnnotation()
            .searchAssayAnnotationsByAssayName(SearchAssayAnnotationsByAssayNameRequest.builder()
                    .assayName("some example string")
                    .build());
    // TODO: Handle 'response' of type AssayAnnotationsSearchResponse
} catch (SearchAssayAnnotationsByAssayNameException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<AssayAnnotationsSearchResponse, SearchAssayAnnotationsByAssayNameError> result =
        client.hazardTargetedAssaysAssayAnnotation().searchAssayAnnotationsByAssayNameAsResult(
                SearchAssayAnnotationsByAssayNameRequest.builder()
                        .assayName("some example string")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<AssayAnnotationsSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchAssayAnnotationsByAssayNameError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchAssayAnnotationsByAssayNameRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchAssayAnnotationsByAssayNameRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[AssayAnnotationsSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/AssayAnnotationsSearchResponse.kt)</code>

**OnError**: <code>[SearchAssayAnnotationsByAssayNameException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayAnnotationsByAssayNameError.kt)</code> holding <code>[SearchAssayAnnotationsByAssayNameError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayAnnotationsByAssayNameError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[AssayAnnotationsSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/AssayAnnotationsSearchResponse.kt), [SearchAssayAnnotationsByAssayNameError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayAnnotationsByAssayNameError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>AssayAnnotationsSearchResponse searchAssayAnnotationsByNcbiTaxonId(SearchAssayAnnotationsByNcbiTaxonIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns assay annotation records for a NCBI taxonomy id of the assay organism.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    AssayAnnotationsSearchResponse response = client.hazardTargetedAssaysAssayAnnotation()
            .searchAssayAnnotationsByNcbiTaxonId(
                    SearchAssayAnnotationsByNcbiTaxonIdRequest.builder().ncbiTaxonId(9606).build());
    // TODO: Handle 'response' of type AssayAnnotationsSearchResponse
} catch (SearchAssayAnnotationsByNcbiTaxonIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<AssayAnnotationsSearchResponse, SearchAssayAnnotationsByNcbiTaxonIdError> result =
        client.hazardTargetedAssaysAssayAnnotation().searchAssayAnnotationsByNcbiTaxonIdAsResult(
                SearchAssayAnnotationsByNcbiTaxonIdRequest.builder().ncbiTaxonId(9606).build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<AssayAnnotationsSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchAssayAnnotationsByNcbiTaxonIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchAssayAnnotationsByNcbiTaxonIdRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchAssayAnnotationsByNcbiTaxonIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[AssayAnnotationsSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/AssayAnnotationsSearchResponse.kt)</code>

**OnError**: <code>[SearchAssayAnnotationsByNcbiTaxonIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayAnnotationsByNcbiTaxonIdError.kt)</code> holding <code>[SearchAssayAnnotationsByNcbiTaxonIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayAnnotationsByNcbiTaxonIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[AssayAnnotationsSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/AssayAnnotationsSearchResponse.kt), [SearchAssayAnnotationsByNcbiTaxonIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayAnnotationsByNcbiTaxonIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>AssayAnnotationsSearchResponse searchAssayAnnotationsByOfficialSymbol(SearchAssayAnnotationsByOfficialSymbolRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns assay annotation records whose semicolon-delimited official gene symbol list contains the given symbol (case-insensitive, partial match).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    AssayAnnotationsSearchResponse response = client.hazardTargetedAssaysAssayAnnotation()
            .searchAssayAnnotationsByOfficialSymbol(
                    SearchAssayAnnotationsByOfficialSymbolRequest.builder()
                            .symbol("some example string")
                            .build());
    // TODO: Handle 'response' of type AssayAnnotationsSearchResponse
} catch (SearchAssayAnnotationsByOfficialSymbolException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<AssayAnnotationsSearchResponse, SearchAssayAnnotationsByOfficialSymbolError> result =
        client.hazardTargetedAssaysAssayAnnotation().searchAssayAnnotationsByOfficialSymbolAsResult(
                SearchAssayAnnotationsByOfficialSymbolRequest.builder()
                        .symbol("some example string")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<AssayAnnotationsSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchAssayAnnotationsByOfficialSymbolError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchAssayAnnotationsByOfficialSymbolRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchAssayAnnotationsByOfficialSymbolRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[AssayAnnotationsSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/AssayAnnotationsSearchResponse.kt)</code>

**OnError**: <code>[SearchAssayAnnotationsByOfficialSymbolException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayAnnotationsByOfficialSymbolError.kt)</code> holding <code>[SearchAssayAnnotationsByOfficialSymbolError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayAnnotationsByOfficialSymbolError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[AssayAnnotationsSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/AssayAnnotationsSearchResponse.kt), [SearchAssayAnnotationsByOfficialSymbolError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayAnnotationsByOfficialSymbolError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>AssayAnnotationsSearchResponse searchAssayAnnotationsByTissue(SearchAssayAnnotationsByTissueRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns assay annotation records matching a tissue of origin (case-insensitive).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    AssayAnnotationsSearchResponse response = client.hazardTargetedAssaysAssayAnnotation()
            .searchAssayAnnotationsByTissue(SearchAssayAnnotationsByTissueRequest.builder()
                    .tissue("some example string")
                    .build());
    // TODO: Handle 'response' of type AssayAnnotationsSearchResponse
} catch (SearchAssayAnnotationsByTissueException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<AssayAnnotationsSearchResponse, SearchAssayAnnotationsByTissueError> result =
        client.hazardTargetedAssaysAssayAnnotation().searchAssayAnnotationsByTissueAsResult(
                SearchAssayAnnotationsByTissueRequest.builder()
                        .tissue("some example string")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<AssayAnnotationsSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchAssayAnnotationsByTissueError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchAssayAnnotationsByTissueRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchAssayAnnotationsByTissueRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[AssayAnnotationsSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/AssayAnnotationsSearchResponse.kt)</code>

**OnError**: <code>[SearchAssayAnnotationsByTissueException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayAnnotationsByTissueError.kt)</code> holding <code>[SearchAssayAnnotationsByTissueError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayAnnotationsByTissueError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[AssayAnnotationsSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/AssayAnnotationsSearchResponse.kt), [SearchAssayAnnotationsByTissueError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayAnnotationsByTissueError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## HazardTargetedAssaysAssayLists

> Source: [HazardTargetedAssaysAssayLists](src/main/kotlin/com/chemicalinsightsapisciapi/api/HazardTargetedAssaysAssayLists.kt)

<details>
<summary><code>AssayListsSearchResponse searchAssayListsByAeid(SearchAssayListsByAeidRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns assay list records containing an invitrodb assay endpoint id (aeid).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    AssayListsSearchResponse response = client.hazardTargetedAssaysAssayLists()
            .searchAssayListsByAeid(SearchAssayListsByAeidRequest.builder().aeid(1).build());
    // TODO: Handle 'response' of type AssayListsSearchResponse
} catch (SearchAssayListsByAeidException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<AssayListsSearchResponse, SearchAssayListsByAeidError> result =
        client.hazardTargetedAssaysAssayLists().searchAssayListsByAeidAsResult(
                SearchAssayListsByAeidRequest.builder().aeid(1).build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<AssayListsSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchAssayListsByAeidError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchAssayListsByAeidRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchAssayListsByAeidRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[AssayListsSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/AssayListsSearchResponse.kt)</code>

**OnError**: <code>[SearchAssayListsByAeidException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayListsByAeidError.kt)</code> holding <code>[SearchAssayListsByAeidError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayListsByAeidError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[AssayListsSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/AssayListsSearchResponse.kt), [SearchAssayListsByAeidError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayListsByAeidError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>AssayListsSearchResponse searchAssayListsByName(SearchAssayListsByNameRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns assay list records matching an assay collection (list) name (case-insensitive).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    AssayListsSearchResponse response = client.hazardTargetedAssaysAssayLists()
            .searchAssayListsByName(SearchAssayListsByNameRequest.builder()
                    .name("some example string")
                    .build());
    // TODO: Handle 'response' of type AssayListsSearchResponse
} catch (SearchAssayListsByNameException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<AssayListsSearchResponse, SearchAssayListsByNameError> result =
        client.hazardTargetedAssaysAssayLists().searchAssayListsByNameAsResult(
                SearchAssayListsByNameRequest.builder().name("some example string").build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<AssayListsSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchAssayListsByNameError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchAssayListsByNameRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchAssayListsByNameRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[AssayListsSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/AssayListsSearchResponse.kt)</code>

**OnError**: <code>[SearchAssayListsByNameException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayListsByNameError.kt)</code> holding <code>[SearchAssayListsByNameError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayListsByNameError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[AssayListsSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/AssayListsSearchResponse.kt), [SearchAssayListsByNameError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayListsByNameError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## HazardTargetedAssaysBioactivity

> Source: [HazardTargetedAssaysBioactivity](src/main/kotlin/com/chemicalinsightsapisciapi/api/HazardTargetedAssaysBioactivity.kt)

<details>
<summary><code>BioactivitySearchResponse searchBioactivityByAeid(SearchBioactivityByAeidRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns bioactivity records for the given invitrodb assay endpoint id (aeid).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    BioactivitySearchResponse response = client.hazardTargetedAssaysBioactivity()
            .searchBioactivityByAeid(SearchBioactivityByAeidRequest.builder().aeid(1L).build());
    // TODO: Handle 'response' of type BioactivitySearchResponse
} catch (SearchBioactivityByAeidException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<BioactivitySearchResponse, SearchBioactivityByAeidError> result =
        client.hazardTargetedAssaysBioactivity().searchBioactivityByAeidAsResult(
                SearchBioactivityByAeidRequest.builder().aeid(1L).build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<BioactivitySearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchBioactivityByAeidError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchBioactivityByAeidRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchBioactivityByAeidRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[BioactivitySearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/BioactivitySearchResponse.kt)</code>

**OnError**: <code>[SearchBioactivityByAeidException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchBioactivityByAeidError.kt)</code> holding <code>[SearchBioactivityByAeidError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchBioactivityByAeidError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[BioactivitySearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/BioactivitySearchResponse.kt), [SearchBioactivityByAeidError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchBioactivityByAeidError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## HazardTargetedAssaysMcAllData

> Source: [HazardTargetedAssaysMcAllData](src/main/kotlin/com/chemicalinsightsapisciapi/api/HazardTargetedAssaysMcAllData.kt)

<details>
<summary><code>McAllDataSearchResponse searchMcAllDataByAeid(SearchMcAllDataByAeidRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns mc all data records for the given invitrodb assay endpoint id (aeid).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    McAllDataSearchResponse response = client.hazardTargetedAssaysMcAllData().searchMcAllDataByAeid(
            SearchMcAllDataByAeidRequest.builder().aeid(1L).build());
    // TODO: Handle 'response' of type McAllDataSearchResponse
} catch (SearchMcAllDataByAeidException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<McAllDataSearchResponse, SearchMcAllDataByAeidError> result =
        client.hazardTargetedAssaysMcAllData().searchMcAllDataByAeidAsResult(
                SearchMcAllDataByAeidRequest.builder().aeid(1L).build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<McAllDataSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchMcAllDataByAeidError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchMcAllDataByAeidRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchMcAllDataByAeidRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[McAllDataSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/McAllDataSearchResponse.kt)</code>

**OnError**: <code>[SearchMcAllDataByAeidException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcAllDataByAeidError.kt)</code> holding <code>[SearchMcAllDataByAeidError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcAllDataByAeidError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[McAllDataSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/McAllDataSearchResponse.kt), [SearchMcAllDataByAeidError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcAllDataByAeidError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>McAllDataSearchResponse searchMcAllDataByCichemId(SearchMcAllDataByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns mc all data records for the given CIChem checksum chemical identifier.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    McAllDataSearchResponse response = client.hazardTargetedAssaysMcAllData()
            .searchMcAllDataByCichemId(SearchMcAllDataByCichemIdRequest.builder()
                    .cichemId("some example string")
                    .build());
    // TODO: Handle 'response' of type McAllDataSearchResponse
} catch (SearchMcAllDataByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<McAllDataSearchResponse, SearchMcAllDataByCichemIdError> result =
        client.hazardTargetedAssaysMcAllData().searchMcAllDataByCichemIdAsResult(
                SearchMcAllDataByCichemIdRequest.builder().cichemId("some example string").build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<McAllDataSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchMcAllDataByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchMcAllDataByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchMcAllDataByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[McAllDataSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/McAllDataSearchResponse.kt)</code>

**OnError**: <code>[SearchMcAllDataByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcAllDataByCichemIdError.kt)</code> holding <code>[SearchMcAllDataByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcAllDataByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[McAllDataSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/McAllDataSearchResponse.kt), [SearchMcAllDataByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcAllDataByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## HazardTargetedAssaysMcBioactivitySummary

> Source: [HazardTargetedAssaysMcBioactivitySummary](src/main/kotlin/com/chemicalinsightsapisciapi/api/HazardTargetedAssaysMcBioactivitySummary.kt)

<details>
<summary><code>McBioactivitySummarySearchResponse searchMcBioactivitySummaryByCichemId(SearchMcBioactivitySummaryByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns mc bioactivity summary records for the given CIChem checksum chemical identifier.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    McBioactivitySummarySearchResponse response = client.hazardTargetedAssaysMcBioactivitySummary()
            .searchMcBioactivitySummaryByCichemId(
                    SearchMcBioactivitySummaryByCichemIdRequest.builder()
                            .cichemId("some example string")
                            .build());
    // TODO: Handle 'response' of type McBioactivitySummarySearchResponse
} catch (SearchMcBioactivitySummaryByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<McBioactivitySummarySearchResponse, SearchMcBioactivitySummaryByCichemIdError> result =
        client.hazardTargetedAssaysMcBioactivitySummary()
                .searchMcBioactivitySummaryByCichemIdAsResult(
                        SearchMcBioactivitySummaryByCichemIdRequest.builder()
                                .cichemId("some example string")
                                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<McBioactivitySummarySearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchMcBioactivitySummaryByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchMcBioactivitySummaryByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchMcBioactivitySummaryByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[McBioactivitySummarySearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/McBioactivitySummarySearchResponse.kt)</code>

**OnError**: <code>[SearchMcBioactivitySummaryByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcBioactivitySummaryByCichemIdError.kt)</code> holding <code>[SearchMcBioactivitySummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcBioactivitySummaryByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[McBioactivitySummarySearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/McBioactivitySummarySearchResponse.kt), [SearchMcBioactivitySummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcBioactivitySummaryByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## HazardTargetedAssaysMcBioactivitySummaryByAssayList

> Source: [HazardTargetedAssaysMcBioactivitySummaryByAssayList](src/main/kotlin/com/chemicalinsightsapisciapi/api/HazardTargetedAssaysMcBioactivitySummaryByAssayList.kt)

<details>
<summary><code>McBioactivitySummaryByAssayListSearchResponse searchMcBioactivitySummaryByAssayListByAssayListId(SearchMcBioactivitySummaryByAssayListByAssayListIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns mc bioactivity summary by assay list records for the given invitrodb assay list (collection) id (exact match).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    McBioactivitySummaryByAssayListSearchResponse response =
            client.hazardTargetedAssaysMcBioactivitySummaryByAssayList()
                    .searchMcBioactivitySummaryByAssayListByAssayListId(
                            SearchMcBioactivitySummaryByAssayListByAssayListIdRequest.builder()
                                    .assayListId(1)
                                    .build());
    // TODO: Handle 'response' of type McBioactivitySummaryByAssayListSearchResponse
} catch (SearchMcBioactivitySummaryByAssayListByAssayListIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<McBioactivitySummaryByAssayListSearchResponse, SearchMcBioactivitySummaryByAssayListByAssayListIdError> result =
        client.hazardTargetedAssaysMcBioactivitySummaryByAssayList()
                .searchMcBioactivitySummaryByAssayListByAssayListIdAsResult(
                        SearchMcBioactivitySummaryByAssayListByAssayListIdRequest.builder()
                                .assayListId(1)
                                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<McBioactivitySummaryByAssayListSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchMcBioactivitySummaryByAssayListByAssayListIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchMcBioactivitySummaryByAssayListByAssayListIdRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchMcBioactivitySummaryByAssayListByAssayListIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[McBioactivitySummaryByAssayListSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/McBioactivitySummaryByAssayListSearchResponse.kt)</code>

**OnError**: <code>[SearchMcBioactivitySummaryByAssayListByAssayListIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcBioactivitySummaryByAssayListByAssayListIdError.kt)</code> holding <code>[SearchMcBioactivitySummaryByAssayListByAssayListIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcBioactivitySummaryByAssayListByAssayListIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[McBioactivitySummaryByAssayListSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/McBioactivitySummaryByAssayListSearchResponse.kt), [SearchMcBioactivitySummaryByAssayListByAssayListIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcBioactivitySummaryByAssayListByAssayListIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>McBioactivitySummaryByAssayListSearchResponse searchMcBioactivitySummaryByAssayListByAssayListName(SearchMcBioactivitySummaryByAssayListByAssayListNameRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns mc bioactivity summary by assay list records whose assay collection (list) name contains the given value, using a case-insensitive partial match (ILIKE).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    McBioactivitySummaryByAssayListSearchResponse response =
            client.hazardTargetedAssaysMcBioactivitySummaryByAssayList()
                    .searchMcBioactivitySummaryByAssayListByAssayListName(
                            SearchMcBioactivitySummaryByAssayListByAssayListNameRequest.builder()
                                    .assayListName("some example string")
                                    .build());
    // TODO: Handle 'response' of type McBioactivitySummaryByAssayListSearchResponse
} catch (SearchMcBioactivitySummaryByAssayListByAssayListNameException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<McBioactivitySummaryByAssayListSearchResponse, SearchMcBioactivitySummaryByAssayListByAssayListNameError> result =
        client.hazardTargetedAssaysMcBioactivitySummaryByAssayList()
                .searchMcBioactivitySummaryByAssayListByAssayListNameAsResult(
                        SearchMcBioactivitySummaryByAssayListByAssayListNameRequest.builder()
                                .assayListName("some example string")
                                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<McBioactivitySummaryByAssayListSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchMcBioactivitySummaryByAssayListByAssayListNameError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchMcBioactivitySummaryByAssayListByAssayListNameRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchMcBioactivitySummaryByAssayListByAssayListNameRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[McBioactivitySummaryByAssayListSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/McBioactivitySummaryByAssayListSearchResponse.kt)</code>

**OnError**: <code>[SearchMcBioactivitySummaryByAssayListByAssayListNameException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcBioactivitySummaryByAssayListByAssayListNameError.kt)</code> holding <code>[SearchMcBioactivitySummaryByAssayListByAssayListNameError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcBioactivitySummaryByAssayListByAssayListNameError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[McBioactivitySummaryByAssayListSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/McBioactivitySummaryByAssayListSearchResponse.kt), [SearchMcBioactivitySummaryByAssayListByAssayListNameError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcBioactivitySummaryByAssayListByAssayListNameError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>McBioactivitySummaryByAssayListSearchResponse searchMcBioactivitySummaryByAssayListByCichemId(SearchMcBioactivitySummaryByAssayListByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns mc bioactivity summary by assay list records for the given CIChem checksum chemical identifier (exact match).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    McBioactivitySummaryByAssayListSearchResponse response =
            client.hazardTargetedAssaysMcBioactivitySummaryByAssayList()
                    .searchMcBioactivitySummaryByAssayListByCichemId(
                            SearchMcBioactivitySummaryByAssayListByCichemIdRequest.builder()
                                    .cichemId("some example string")
                                    .build());
    // TODO: Handle 'response' of type McBioactivitySummaryByAssayListSearchResponse
} catch (SearchMcBioactivitySummaryByAssayListByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<McBioactivitySummaryByAssayListSearchResponse, SearchMcBioactivitySummaryByAssayListByCichemIdError> result =
        client.hazardTargetedAssaysMcBioactivitySummaryByAssayList()
                .searchMcBioactivitySummaryByAssayListByCichemIdAsResult(
                        SearchMcBioactivitySummaryByAssayListByCichemIdRequest.builder()
                                .cichemId("some example string")
                                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<McBioactivitySummaryByAssayListSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchMcBioactivitySummaryByAssayListByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchMcBioactivitySummaryByAssayListByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchMcBioactivitySummaryByAssayListByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[McBioactivitySummaryByAssayListSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/McBioactivitySummaryByAssayListSearchResponse.kt)</code>

**OnError**: <code>[SearchMcBioactivitySummaryByAssayListByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcBioactivitySummaryByAssayListByCichemIdError.kt)</code> holding <code>[SearchMcBioactivitySummaryByAssayListByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcBioactivitySummaryByAssayListByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[McBioactivitySummaryByAssayListSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/McBioactivitySummaryByAssayListSearchResponse.kt), [SearchMcBioactivitySummaryByAssayListByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcBioactivitySummaryByAssayListByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## HazardTargetedAssaysMcRepresentativeSample

> Source: [HazardTargetedAssaysMcRepresentativeSample](src/main/kotlin/com/chemicalinsightsapisciapi/api/HazardTargetedAssaysMcRepresentativeSample.kt)

<details>
<summary><code>McRepresentativeSampleSearchResponse searchMcRepresentativeSampleByAeid(SearchMcRepresentativeSampleByAeidRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns mc representative sample records for the given invitrodb assay endpoint id (aeid).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    McRepresentativeSampleSearchResponse response =
            client.hazardTargetedAssaysMcRepresentativeSample().searchMcRepresentativeSampleByAeid(
                    SearchMcRepresentativeSampleByAeidRequest.builder().aeid(1L).build());
    // TODO: Handle 'response' of type McRepresentativeSampleSearchResponse
} catch (SearchMcRepresentativeSampleByAeidException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<McRepresentativeSampleSearchResponse, SearchMcRepresentativeSampleByAeidError> result =
        client.hazardTargetedAssaysMcRepresentativeSample()
                .searchMcRepresentativeSampleByAeidAsResult(
                        SearchMcRepresentativeSampleByAeidRequest.builder().aeid(1L).build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<McRepresentativeSampleSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchMcRepresentativeSampleByAeidError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchMcRepresentativeSampleByAeidRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchMcRepresentativeSampleByAeidRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[McRepresentativeSampleSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/McRepresentativeSampleSearchResponse.kt)</code>

**OnError**: <code>[SearchMcRepresentativeSampleByAeidException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcRepresentativeSampleByAeidError.kt)</code> holding <code>[SearchMcRepresentativeSampleByAeidError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcRepresentativeSampleByAeidError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[McRepresentativeSampleSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/McRepresentativeSampleSearchResponse.kt), [SearchMcRepresentativeSampleByAeidError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcRepresentativeSampleByAeidError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## HazardTargetedAssaysMinimumBioactivity

> Source: [HazardTargetedAssaysMinimumBioactivity](src/main/kotlin/com/chemicalinsightsapisciapi/api/HazardTargetedAssaysMinimumBioactivity.kt)

<details>
<summary><code>MinimumBioactivitySearchResponse searchMinimumBioactivityByCichemId(SearchMinimumBioactivityByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns minimum bioactivity records for the given CIChem checksum chemical identifier.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    MinimumBioactivitySearchResponse response = client.hazardTargetedAssaysMinimumBioactivity()
            .searchMinimumBioactivityByCichemId(SearchMinimumBioactivityByCichemIdRequest.builder()
                    .cichemId("some example string")
                    .build());
    // TODO: Handle 'response' of type MinimumBioactivitySearchResponse
} catch (SearchMinimumBioactivityByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<MinimumBioactivitySearchResponse, SearchMinimumBioactivityByCichemIdError> result =
        client.hazardTargetedAssaysMinimumBioactivity().searchMinimumBioactivityByCichemIdAsResult(
                SearchMinimumBioactivityByCichemIdRequest.builder()
                        .cichemId("some example string")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<MinimumBioactivitySearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchMinimumBioactivityByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchMinimumBioactivityByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchMinimumBioactivityByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[MinimumBioactivitySearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/MinimumBioactivitySearchResponse.kt)</code>

**OnError**: <code>[SearchMinimumBioactivityByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMinimumBioactivityByCichemIdError.kt)</code> holding <code>[SearchMinimumBioactivityByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMinimumBioactivityByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[MinimumBioactivitySearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/MinimumBioactivitySearchResponse.kt), [SearchMinimumBioactivityByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMinimumBioactivityByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## HazardTargetedAssaysScAllData

> Source: [HazardTargetedAssaysScAllData](src/main/kotlin/com/chemicalinsightsapisciapi/api/HazardTargetedAssaysScAllData.kt)

<details>
<summary><code>ScAllDataSearchResponse searchScAllDataByAeid(SearchScAllDataByAeidRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns sc all data records for the given invitrodb assay endpoint id (aeid).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ScAllDataSearchResponse response = client.hazardTargetedAssaysScAllData().searchScAllDataByAeid(
            SearchScAllDataByAeidRequest.builder().aeid(1L).build());
    // TODO: Handle 'response' of type ScAllDataSearchResponse
} catch (SearchScAllDataByAeidException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ScAllDataSearchResponse, SearchScAllDataByAeidError> result =
        client.hazardTargetedAssaysScAllData().searchScAllDataByAeidAsResult(
                SearchScAllDataByAeidRequest.builder().aeid(1L).build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ScAllDataSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchScAllDataByAeidError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchScAllDataByAeidRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchScAllDataByAeidRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ScAllDataSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ScAllDataSearchResponse.kt)</code>

**OnError**: <code>[SearchScAllDataByAeidException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScAllDataByAeidError.kt)</code> holding <code>[SearchScAllDataByAeidError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScAllDataByAeidError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[ScAllDataSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ScAllDataSearchResponse.kt), [SearchScAllDataByAeidError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScAllDataByAeidError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>ScAllDataSearchResponse searchScAllDataByCichemId(SearchScAllDataByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns sc all data records for the given CIChem checksum chemical identifier.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ScAllDataSearchResponse response = client.hazardTargetedAssaysScAllData()
            .searchScAllDataByCichemId(SearchScAllDataByCichemIdRequest.builder()
                    .cichemId("some example string")
                    .build());
    // TODO: Handle 'response' of type ScAllDataSearchResponse
} catch (SearchScAllDataByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ScAllDataSearchResponse, SearchScAllDataByCichemIdError> result =
        client.hazardTargetedAssaysScAllData().searchScAllDataByCichemIdAsResult(
                SearchScAllDataByCichemIdRequest.builder().cichemId("some example string").build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ScAllDataSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchScAllDataByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchScAllDataByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchScAllDataByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ScAllDataSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ScAllDataSearchResponse.kt)</code>

**OnError**: <code>[SearchScAllDataByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScAllDataByCichemIdError.kt)</code> holding <code>[SearchScAllDataByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScAllDataByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[ScAllDataSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ScAllDataSearchResponse.kt), [SearchScAllDataByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScAllDataByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## HazardTargetedAssaysScBioactivitySummary

> Source: [HazardTargetedAssaysScBioactivitySummary](src/main/kotlin/com/chemicalinsightsapisciapi/api/HazardTargetedAssaysScBioactivitySummary.kt)

<details>
<summary><code>ScBioactivitySummarySearchResponse searchScBioactivitySummaryByCichemId(SearchScBioactivitySummaryByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns sc bioactivity summary records for the given CIChem checksum chemical identifier.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ScBioactivitySummarySearchResponse response = client.hazardTargetedAssaysScBioactivitySummary()
            .searchScBioactivitySummaryByCichemId(
                    SearchScBioactivitySummaryByCichemIdRequest.builder()
                            .cichemId("some example string")
                            .build());
    // TODO: Handle 'response' of type ScBioactivitySummarySearchResponse
} catch (SearchScBioactivitySummaryByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ScBioactivitySummarySearchResponse, SearchScBioactivitySummaryByCichemIdError> result =
        client.hazardTargetedAssaysScBioactivitySummary()
                .searchScBioactivitySummaryByCichemIdAsResult(
                        SearchScBioactivitySummaryByCichemIdRequest.builder()
                                .cichemId("some example string")
                                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ScBioactivitySummarySearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchScBioactivitySummaryByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchScBioactivitySummaryByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchScBioactivitySummaryByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ScBioactivitySummarySearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ScBioactivitySummarySearchResponse.kt)</code>

**OnError**: <code>[SearchScBioactivitySummaryByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScBioactivitySummaryByCichemIdError.kt)</code> holding <code>[SearchScBioactivitySummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScBioactivitySummaryByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[ScBioactivitySummarySearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ScBioactivitySummarySearchResponse.kt), [SearchScBioactivitySummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScBioactivitySummaryByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## HazardTargetedAssaysScBioactivitySummaryByAssayList

> Source: [HazardTargetedAssaysScBioactivitySummaryByAssayList](src/main/kotlin/com/chemicalinsightsapisciapi/api/HazardTargetedAssaysScBioactivitySummaryByAssayList.kt)

<details>
<summary><code>ScBioactivitySummaryByAssayListSearchResponse searchScBioactivitySummaryByAssayListByAssayListId(SearchScBioactivitySummaryByAssayListByAssayListIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns sc bioactivity summary by assay list records for the given invitrodb assay list (collection) id (exact match).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ScBioactivitySummaryByAssayListSearchResponse response =
            client.hazardTargetedAssaysScBioactivitySummaryByAssayList()
                    .searchScBioactivitySummaryByAssayListByAssayListId(
                            SearchScBioactivitySummaryByAssayListByAssayListIdRequest.builder()
                                    .assayListId(1)
                                    .build());
    // TODO: Handle 'response' of type ScBioactivitySummaryByAssayListSearchResponse
} catch (SearchScBioactivitySummaryByAssayListByAssayListIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ScBioactivitySummaryByAssayListSearchResponse, SearchScBioactivitySummaryByAssayListByAssayListIdError> result =
        client.hazardTargetedAssaysScBioactivitySummaryByAssayList()
                .searchScBioactivitySummaryByAssayListByAssayListIdAsResult(
                        SearchScBioactivitySummaryByAssayListByAssayListIdRequest.builder()
                                .assayListId(1)
                                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ScBioactivitySummaryByAssayListSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchScBioactivitySummaryByAssayListByAssayListIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchScBioactivitySummaryByAssayListByAssayListIdRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchScBioactivitySummaryByAssayListByAssayListIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ScBioactivitySummaryByAssayListSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ScBioactivitySummaryByAssayListSearchResponse.kt)</code>

**OnError**: <code>[SearchScBioactivitySummaryByAssayListByAssayListIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScBioactivitySummaryByAssayListByAssayListIdError.kt)</code> holding <code>[SearchScBioactivitySummaryByAssayListByAssayListIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScBioactivitySummaryByAssayListByAssayListIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[ScBioactivitySummaryByAssayListSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ScBioactivitySummaryByAssayListSearchResponse.kt), [SearchScBioactivitySummaryByAssayListByAssayListIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScBioactivitySummaryByAssayListByAssayListIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>ScBioactivitySummaryByAssayListSearchResponse searchScBioactivitySummaryByAssayListByAssayListName(SearchScBioactivitySummaryByAssayListByAssayListNameRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns sc bioactivity summary by assay list records whose assay collection (list) name contains the given value, using a case-insensitive partial match (ILIKE).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ScBioactivitySummaryByAssayListSearchResponse response =
            client.hazardTargetedAssaysScBioactivitySummaryByAssayList()
                    .searchScBioactivitySummaryByAssayListByAssayListName(
                            SearchScBioactivitySummaryByAssayListByAssayListNameRequest.builder()
                                    .assayListName("some example string")
                                    .build());
    // TODO: Handle 'response' of type ScBioactivitySummaryByAssayListSearchResponse
} catch (SearchScBioactivitySummaryByAssayListByAssayListNameException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ScBioactivitySummaryByAssayListSearchResponse, SearchScBioactivitySummaryByAssayListByAssayListNameError> result =
        client.hazardTargetedAssaysScBioactivitySummaryByAssayList()
                .searchScBioactivitySummaryByAssayListByAssayListNameAsResult(
                        SearchScBioactivitySummaryByAssayListByAssayListNameRequest.builder()
                                .assayListName("some example string")
                                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ScBioactivitySummaryByAssayListSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchScBioactivitySummaryByAssayListByAssayListNameError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchScBioactivitySummaryByAssayListByAssayListNameRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchScBioactivitySummaryByAssayListByAssayListNameRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ScBioactivitySummaryByAssayListSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ScBioactivitySummaryByAssayListSearchResponse.kt)</code>

**OnError**: <code>[SearchScBioactivitySummaryByAssayListByAssayListNameException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScBioactivitySummaryByAssayListByAssayListNameError.kt)</code> holding <code>[SearchScBioactivitySummaryByAssayListByAssayListNameError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScBioactivitySummaryByAssayListByAssayListNameError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[ScBioactivitySummaryByAssayListSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ScBioactivitySummaryByAssayListSearchResponse.kt), [SearchScBioactivitySummaryByAssayListByAssayListNameError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScBioactivitySummaryByAssayListByAssayListNameError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>ScBioactivitySummaryByAssayListSearchResponse searchScBioactivitySummaryByAssayListByCichemId(SearchScBioactivitySummaryByAssayListByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns sc bioactivity summary by assay list records for the given CIChem checksum chemical identifier (exact match).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ScBioactivitySummaryByAssayListSearchResponse response =
            client.hazardTargetedAssaysScBioactivitySummaryByAssayList()
                    .searchScBioactivitySummaryByAssayListByCichemId(
                            SearchScBioactivitySummaryByAssayListByCichemIdRequest.builder()
                                    .cichemId("some example string")
                                    .build());
    // TODO: Handle 'response' of type ScBioactivitySummaryByAssayListSearchResponse
} catch (SearchScBioactivitySummaryByAssayListByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ScBioactivitySummaryByAssayListSearchResponse, SearchScBioactivitySummaryByAssayListByCichemIdError> result =
        client.hazardTargetedAssaysScBioactivitySummaryByAssayList()
                .searchScBioactivitySummaryByAssayListByCichemIdAsResult(
                        SearchScBioactivitySummaryByAssayListByCichemIdRequest.builder()
                                .cichemId("some example string")
                                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ScBioactivitySummaryByAssayListSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchScBioactivitySummaryByAssayListByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchScBioactivitySummaryByAssayListByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchScBioactivitySummaryByAssayListByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ScBioactivitySummaryByAssayListSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ScBioactivitySummaryByAssayListSearchResponse.kt)</code>

**OnError**: <code>[SearchScBioactivitySummaryByAssayListByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScBioactivitySummaryByAssayListByCichemIdError.kt)</code> holding <code>[SearchScBioactivitySummaryByAssayListByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScBioactivitySummaryByAssayListByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[ScBioactivitySummaryByAssayListSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ScBioactivitySummaryByAssayListSearchResponse.kt), [SearchScBioactivitySummaryByAssayListByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScBioactivitySummaryByAssayListByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## HazardTargetedAssaysScRepresentativeSample

> Source: [HazardTargetedAssaysScRepresentativeSample](src/main/kotlin/com/chemicalinsightsapisciapi/api/HazardTargetedAssaysScRepresentativeSample.kt)

<details>
<summary><code>ScRepresentativeSampleSearchResponse searchScRepresentativeSampleByAeid(SearchScRepresentativeSampleByAeidRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns sc representative sample records for the given invitrodb assay endpoint id (aeid).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ScRepresentativeSampleSearchResponse response =
            client.hazardTargetedAssaysScRepresentativeSample().searchScRepresentativeSampleByAeid(
                    SearchScRepresentativeSampleByAeidRequest.builder().aeid(1L).build());
    // TODO: Handle 'response' of type ScRepresentativeSampleSearchResponse
} catch (SearchScRepresentativeSampleByAeidException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ScRepresentativeSampleSearchResponse, SearchScRepresentativeSampleByAeidError> result =
        client.hazardTargetedAssaysScRepresentativeSample()
                .searchScRepresentativeSampleByAeidAsResult(
                        SearchScRepresentativeSampleByAeidRequest.builder().aeid(1L).build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ScRepresentativeSampleSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchScRepresentativeSampleByAeidError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchScRepresentativeSampleByAeidRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchScRepresentativeSampleByAeidRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ScRepresentativeSampleSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ScRepresentativeSampleSearchResponse.kt)</code>

**OnError**: <code>[SearchScRepresentativeSampleByAeidException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScRepresentativeSampleByAeidError.kt)</code> holding <code>[SearchScRepresentativeSampleByAeidError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScRepresentativeSampleByAeidError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[ScRepresentativeSampleSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ScRepresentativeSampleSearchResponse.kt), [SearchScRepresentativeSampleByAeidError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScRepresentativeSampleByAeidError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>ScRepresentativeSampleSearchResponse searchScRepresentativeSampleByCichemId(SearchScRepresentativeSampleByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns sc representative sample records for the given CIChem checksum chemical identifier.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ScRepresentativeSampleSearchResponse response =
            client.hazardTargetedAssaysScRepresentativeSample()
                    .searchScRepresentativeSampleByCichemId(
                            SearchScRepresentativeSampleByCichemIdRequest.builder()
                                    .cichemId("some example string")
                                    .build());
    // TODO: Handle 'response' of type ScRepresentativeSampleSearchResponse
} catch (SearchScRepresentativeSampleByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ScRepresentativeSampleSearchResponse, SearchScRepresentativeSampleByCichemIdError> result =
        client.hazardTargetedAssaysScRepresentativeSample()
                .searchScRepresentativeSampleByCichemIdAsResult(
                        SearchScRepresentativeSampleByCichemIdRequest.builder()
                                .cichemId("some example string")
                                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ScRepresentativeSampleSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchScRepresentativeSampleByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchScRepresentativeSampleByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/SearchScRepresentativeSampleByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ScRepresentativeSampleSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ScRepresentativeSampleSearchResponse.kt)</code>

**OnError**: <code>[SearchScRepresentativeSampleByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScRepresentativeSampleByCichemIdError.kt)</code> holding <code>[SearchScRepresentativeSampleByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScRepresentativeSampleByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[ScRepresentativeSampleSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ScRepresentativeSampleSearchResponse.kt), [SearchScRepresentativeSampleByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScRepresentativeSampleByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## HazardModelsExecutiveSummary

> Source: [HazardModelsExecutiveSummary](src/main/kotlin/com/chemicalinsightsapisciapi/api/HazardModelsExecutiveSummary.kt)

<details>
<summary><code>List&lt;HazardModelsExecSummaryResponse&gt; getByCichemId2(GetByCichemId2Request request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns a fixed-shape executive summary (always 5 rows) indicating data presence and result classification for the following hazard models: ToxCast AR pathway model 2017, ToxCast ER pathway model 2017, OPERA COMPARA, OPERA CERAPP, and OPERA CATMoS. Each row's 'present' is 1 when a positive (bioactivity models) or reliable (structure-based models) result is found, otherwise 0.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<HazardModelsExecSummaryResponse> response = client.hazardModelsExecutiveSummary()
            .getByCichemId2(GetByCichemId2Request.builder().cichemId("CICHEM000249409").build());
    // TODO: Handle 'response' of type List<HazardModelsExecSummaryResponse>
} catch (GetByCichemId2Exception e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<HazardModelsExecSummaryResponse>, GetByCichemId2Error> result =
        client.hazardModelsExecutiveSummary().getByCichemId2AsResult(
                GetByCichemId2Request.builder().cichemId("CICHEM000249409").build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<HazardModelsExecSummaryResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<GetByCichemId2Error>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[GetByCichemId2Request](src/main/kotlin/com/chemicalinsightsapisciapi/requests/GetByCichemId2Request.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[HazardModelsExecSummaryResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/HazardModelsExecSummaryResponse.kt)&gt;</code>

**OnError**: <code>[GetByCichemId2Exception](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByCichemId2Error.kt)</code> holding <code>[GetByCichemId2Error](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByCichemId2Error.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[HazardModelsExecSummaryResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/HazardModelsExecSummaryResponse.kt)&gt;, [GetByCichemId2Error](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByCichemId2Error.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## HelpContent

> Source: [HelpContent](src/main/kotlin/com/chemicalinsightsapisciapi/api/HelpContent.kt)

<details>
<summary><code>List&lt;HelpContentResponse&gt; getAllHelpContent()</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns all help content records from ui.ui_help_content, ordered by lookup_key. The frontend loads this at startup and resolves tooltip or panel help by lookupKey. Returns an empty array when no records are configured.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<HelpContentResponse> response = client.helpContent().getAllHelpContent();
    // TODO: Handle 'response' of type List<HelpContentResponse>
} catch (GetAllHelpContentException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<HelpContentResponse>, GetAllHelpContentError> result = client.helpContent()
        .getAllHelpContentAsResult();
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<HelpContentResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<GetAllHelpContentError>
}
```

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[HelpContentResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/HelpContentResponse.kt)&gt;</code>

**OnError**: <code>[GetAllHelpContentException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetAllHelpContentError.kt)</code> holding <code>[GetAllHelpContentError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetAllHelpContentError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[HelpContentResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/HelpContentResponse.kt)&gt;, [GetAllHelpContentError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetAllHelpContentError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## Httk

> Source: [Httk](src/main/kotlin/com/chemicalinsightsapisciapi/api/Httk.kt)

<details>
<summary><code>List&lt;HttkFullResponse&gt; batchSearchByCichemIds3(BatchSearchByCichemIds3Request request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns toxicokinetic parameters predicted using HTTK models, including chemical half-life and total clearance, for multiple Chemical Insights identifiers. Maximum batch size: 1000.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<HttkFullResponse> response = client.httk().batchSearchByCichemIds3(
            BatchSearchByCichemIds3Request.builder()
                    .body(HttkBatchRequest.builder()
                            .cichemIds(Arrays.asList("CICHEM000255695", "CICHEM000201822"))
                            .build())
                    .build());
    // TODO: Handle 'response' of type List<HttkFullResponse>
} catch (BatchSearchByCichemIds3Exception e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<HttkFullResponse>, BatchSearchByCichemIds3Error> result = client.httk()
        .batchSearchByCichemIds3AsResult(BatchSearchByCichemIds3Request.builder()
                .body(HttkBatchRequest.builder()
                        .cichemIds(Arrays.asList("CICHEM000255695", "CICHEM000201822"))
                        .build())
                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<HttkFullResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<BatchSearchByCichemIds3Error>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[BatchSearchByCichemIds3Request](src/main/kotlin/com/chemicalinsightsapisciapi/requests/BatchSearchByCichemIds3Request.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[HttkFullResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/HttkFullResponse.kt)&gt;</code>

**OnError**: <code>[BatchSearchByCichemIds3Exception](src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchSearchByCichemIds3Error.kt)</code> holding <code>[BatchSearchByCichemIds3Error](src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchSearchByCichemIds3Error.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[HttkFullResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/HttkFullResponse.kt)&gt;, [BatchSearchByCichemIds3Error](src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchSearchByCichemIds3Error.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;HttkFullResponse&gt; getByCichemId9(GetByCichemId9Request request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns toxicokinetic parameters predicted using HTTK models, including chemical half-life and total clearance, for a specific Chemical Insights identifier.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<HttkFullResponse> response = client.httk().getByCichemId9(
            GetByCichemId9Request.builder().cichemId("CICHEM000255695").build());
    // TODO: Handle 'response' of type List<HttkFullResponse>
} catch (GetByCichemId9Exception e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<HttkFullResponse>, GetByCichemId9Error> result = client.httk()
        .getByCichemId9AsResult(GetByCichemId9Request.builder()
                .cichemId("CICHEM000255695")
                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<HttkFullResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<GetByCichemId9Error>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[GetByCichemId9Request](src/main/kotlin/com/chemicalinsightsapisciapi/requests/GetByCichemId9Request.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[HttkFullResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/HttkFullResponse.kt)&gt;</code>

**OnError**: <code>[GetByCichemId9Exception](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByCichemId9Error.kt)</code> holding <code>[GetByCichemId9Error](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByCichemId9Error.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[HttkFullResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/HttkFullResponse.kt)&gt;, [GetByCichemId9Error](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByCichemId9Error.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## IdentifierTypes

> Source: [IdentifierTypes](src/main/kotlin/com/chemicalinsightsapisciapi/api/IdentifierTypes.kt)

<details>
<summary><code>List&lt;IdentifierTypeResponse&gt; getAll1()</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns all records from mv_identifier_types ordered by id ascending.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<IdentifierTypeResponse> response = client.identifierTypes().getAll1();
    // TODO: Handle 'response' of type List<IdentifierTypeResponse>
} catch (RawErrorException e) {
    RawError error = e.getError();
    // TODO: Handle 'error' of type RawError
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<IdentifierTypeResponse>, RawError> result = client.identifierTypes()
        .getAll1AsResult();
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<IdentifierTypeResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<RawError>
}
```

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[IdentifierTypeResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/IdentifierTypeResponse.kt)&gt;</code>

**OnError**: <code>[RawErrorException](src/main/kotlin/com/chemicalinsightsapisciapi/core/exceptions/RawErrorException.kt)</code> holding <code>[RawError](src/main/kotlin/com/chemicalinsightsapisciapi/core/errorresponse/RawError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[IdentifierTypeResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/IdentifierTypeResponse.kt)&gt;, [RawError](src/main/kotlin/com/chemicalinsightsapisciapi/core/errorresponse/RawError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## Invitrotk

> Source: [Invitrotk](src/main/kotlin/com/chemicalinsightsapisciapi/api/Invitrotk.kt)

<details>
<summary><code>List&lt;InvitrotkFullResponse&gt; batchSearchByCichemIds2(BatchSearchByCichemIds2Request request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns in vitro measurements of toxicokinetic properties, including chemical-specific intrinsic hepatic clearance (Clint) and fraction unbound in plasma (fup), for multiple Chemical Insights identifiers. Maximum batch size: 1000.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<InvitrotkFullResponse> response = client.invitrotk().batchSearchByCichemIds2(
            BatchSearchByCichemIds2Request.builder()
                    .body(InvitrotkBatchRequest.builder()
                            .cichemIds(Arrays.asList("CICHEM000255695", "CICHEM000201822"))
                            .build())
                    .build());
    // TODO: Handle 'response' of type List<InvitrotkFullResponse>
} catch (BatchSearchByCichemIds2Exception e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<InvitrotkFullResponse>, BatchSearchByCichemIds2Error> result = client.invitrotk()
        .batchSearchByCichemIds2AsResult(BatchSearchByCichemIds2Request.builder()
                .body(InvitrotkBatchRequest.builder()
                        .cichemIds(Arrays.asList("CICHEM000255695", "CICHEM000201822"))
                        .build())
                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<InvitrotkFullResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<BatchSearchByCichemIds2Error>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[BatchSearchByCichemIds2Request](src/main/kotlin/com/chemicalinsightsapisciapi/requests/BatchSearchByCichemIds2Request.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[InvitrotkFullResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/InvitrotkFullResponse.kt)&gt;</code>

**OnError**: <code>[BatchSearchByCichemIds2Exception](src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchSearchByCichemIds2Error.kt)</code> holding <code>[BatchSearchByCichemIds2Error](src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchSearchByCichemIds2Error.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[InvitrotkFullResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/InvitrotkFullResponse.kt)&gt;, [BatchSearchByCichemIds2Error](src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchSearchByCichemIds2Error.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;InvitrotkFullResponse&gt; getByCichemId8(GetByCichemId8Request request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns in vitro measurements of toxicokinetic properties, including chemical-specific intrinsic hepatic clearance (Clint) and fraction unbound in plasma (fup), for a specific Chemical Insights identifier.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<InvitrotkFullResponse> response = client.invitrotk().getByCichemId8(
            GetByCichemId8Request.builder().cichemId("CICHEM000255695").build());
    // TODO: Handle 'response' of type List<InvitrotkFullResponse>
} catch (GetByCichemId8Exception e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<InvitrotkFullResponse>, GetByCichemId8Error> result = client.invitrotk()
        .getByCichemId8AsResult(GetByCichemId8Request.builder()
                .cichemId("CICHEM000255695")
                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<InvitrotkFullResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<GetByCichemId8Error>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[GetByCichemId8Request](src/main/kotlin/com/chemicalinsightsapisciapi/requests/GetByCichemId8Request.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[InvitrotkFullResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/InvitrotkFullResponse.kt)&gt;</code>

**OnError**: <code>[GetByCichemId8Exception](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByCichemId8Error.kt)</code> holding <code>[GetByCichemId8Error](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByCichemId8Error.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[InvitrotkFullResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/InvitrotkFullResponse.kt)&gt;, [GetByCichemId8Error](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByCichemId8Error.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## Invivo

> Source: [Invivo](src/main/kotlin/com/chemicalinsightsapisciapi/api/Invivo.kt)

<details>
<summary><code>List&lt;InvivoFullResponse&gt; batchSearchByCichemIds1(BatchSearchByCichemIds1Request request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns in vivo experimental measurements of toxicokinetic properties, mostly from animal studies, for multiple Chemical Insights identifiers. Human data are used by default when available. Maximum batch size: 1000.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<InvivoFullResponse> response = client.invivo().batchSearchByCichemIds1(
            BatchSearchByCichemIds1Request.builder()
                    .body(InvivoBatchRequest.builder()
                            .cichemIds(Arrays.asList("CICHEM000255695", "CICHEM000201822"))
                            .build())
                    .build());
    // TODO: Handle 'response' of type List<InvivoFullResponse>
} catch (BatchSearchByCichemIds1Exception e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<InvivoFullResponse>, BatchSearchByCichemIds1Error> result = client.invivo()
        .batchSearchByCichemIds1AsResult(BatchSearchByCichemIds1Request.builder()
                .body(InvivoBatchRequest.builder()
                        .cichemIds(Arrays.asList("CICHEM000255695", "CICHEM000201822"))
                        .build())
                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<InvivoFullResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<BatchSearchByCichemIds1Error>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[BatchSearchByCichemIds1Request](src/main/kotlin/com/chemicalinsightsapisciapi/requests/BatchSearchByCichemIds1Request.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[InvivoFullResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/InvivoFullResponse.kt)&gt;</code>

**OnError**: <code>[BatchSearchByCichemIds1Exception](src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchSearchByCichemIds1Error.kt)</code> holding <code>[BatchSearchByCichemIds1Error](src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchSearchByCichemIds1Error.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[InvivoFullResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/InvivoFullResponse.kt)&gt;, [BatchSearchByCichemIds1Error](src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchSearchByCichemIds1Error.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;InvivoFullResponse&gt; getByCichemId7(GetByCichemId7Request request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns in vivo experimental measurements of toxicokinetic properties, mostly from animal studies, for a specific Chemical Insights identifier. Human data are used by default when available.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<InvivoFullResponse> response = client.invivo().getByCichemId7(
            GetByCichemId7Request.builder().cichemId("CICHEM000255695").build());
    // TODO: Handle 'response' of type List<InvivoFullResponse>
} catch (GetByCichemId7Exception e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<InvivoFullResponse>, GetByCichemId7Error> result = client.invivo()
        .getByCichemId7AsResult(GetByCichemId7Request.builder()
                .cichemId("CICHEM000255695")
                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<InvivoFullResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<GetByCichemId7Error>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[GetByCichemId7Request](src/main/kotlin/com/chemicalinsightsapisciapi/requests/GetByCichemId7Request.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[InvivoFullResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/InvivoFullResponse.kt)&gt;</code>

**OnError**: <code>[GetByCichemId7Exception](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByCichemId7Error.kt)</code> holding <code>[GetByCichemId7Error](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByCichemId7Error.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[InvivoFullResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/InvivoFullResponse.kt)&gt;, [GetByCichemId7Error](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByCichemId7Error.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## Ivive

> Source: [Ivive](src/main/kotlin/com/chemicalinsightsapisciapi/api/Ivive.kt)

<details>
<summary><code>List&lt;IviveFullResponse&gt; batchSearchByCichemIds(BatchSearchByCichemIdsRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns IVIVE factors predicted with HTTK for multiple Chemical Insights identifiers. These factors convert in vitro bioactive concentrations into administered equivalent doses. Maximum batch size: 1000.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<IviveFullResponse> response = client.ivive().batchSearchByCichemIds(
            BatchSearchByCichemIdsRequest.builder()
                    .body(IviveBatchRequest.builder()
                            .cichemIds(Arrays.asList("CICHEM000255695", "CICHEM000201822"))
                            .build())
                    .build());
    // TODO: Handle 'response' of type List<IviveFullResponse>
} catch (BatchSearchByCichemIdsException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<IviveFullResponse>, BatchSearchByCichemIdsError> result = client.ivive()
        .batchSearchByCichemIdsAsResult(BatchSearchByCichemIdsRequest.builder()
                .body(IviveBatchRequest.builder()
                        .cichemIds(Arrays.asList("CICHEM000255695", "CICHEM000201822"))
                        .build())
                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<IviveFullResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<BatchSearchByCichemIdsError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[BatchSearchByCichemIdsRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/BatchSearchByCichemIdsRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[IviveFullResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/IviveFullResponse.kt)&gt;</code>

**OnError**: <code>[BatchSearchByCichemIdsException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchSearchByCichemIdsError.kt)</code> holding <code>[BatchSearchByCichemIdsError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchSearchByCichemIdsError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[IviveFullResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/IviveFullResponse.kt)&gt;, [BatchSearchByCichemIdsError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchSearchByCichemIdsError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;IviveFullResponse&gt; getByCichemId6(GetByCichemId6Request request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns IVIVE factors predicted with HTTK for a specific Chemical Insights identifier. These factors convert in vitro bioactive concentrations into administered equivalent doses.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<IviveFullResponse> response = client.ivive().getByCichemId6(
            GetByCichemId6Request.builder().cichemId("CICHEM000255695").build());
    // TODO: Handle 'response' of type List<IviveFullResponse>
} catch (GetByCichemId6Exception e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<IviveFullResponse>, GetByCichemId6Error> result = client.ivive()
        .getByCichemId6AsResult(GetByCichemId6Request.builder()
                .cichemId("CICHEM000255695")
                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<IviveFullResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<GetByCichemId6Error>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[GetByCichemId6Request](src/main/kotlin/com/chemicalinsightsapisciapi/requests/GetByCichemId6Request.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[IviveFullResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/IviveFullResponse.kt)&gt;</code>

**OnError**: <code>[GetByCichemId6Exception](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByCichemId6Error.kt)</code> holding <code>[GetByCichemId6Error](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByCichemId6Error.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[IviveFullResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/IviveFullResponse.kt)&gt;, [GetByCichemId6Error](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByCichemId6Error.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## LinkSpecs

> Source: [LinkSpecs](src/main/kotlin/com/chemicalinsightsapisciapi/api/LinkSpecs.kt)

<details>
<summary><code>List&lt;LinkSpecResponse&gt; getAllLinkSpecs()</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns all active link specifications from ui.ui_link_spec, ordered by link_key. Only rows where is_active = true are returned. The frontend loads this at startup and resolves link behavior by linkKey. Returns an empty array when no active records are configured.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<LinkSpecResponse> response = client.linkSpecs().getAllLinkSpecs();
    // TODO: Handle 'response' of type List<LinkSpecResponse>
} catch (GetAllLinkSpecsException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<LinkSpecResponse>, GetAllLinkSpecsError> result = client.linkSpecs()
        .getAllLinkSpecsAsResult();
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<LinkSpecResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<GetAllLinkSpecsError>
}
```

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[LinkSpecResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/LinkSpecResponse.kt)&gt;</code>

**OnError**: <code>[GetAllLinkSpecsException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetAllLinkSpecsError.kt)</code> holding <code>[GetAllLinkSpecsError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetAllLinkSpecsError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[LinkSpecResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/LinkSpecResponse.kt)&gt;, [GetAllLinkSpecsError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetAllLinkSpecsError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## PredictedEmission

> Source: [PredictedEmission](src/main/kotlin/com/chemicalinsightsapisciapi/api/PredictedEmission.kt)

<details>
<summary><code>List&lt;String&gt; batchPredictedEmissionByCichemId(BatchPredictedEmissionByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns predicted emission records for multiple chemical IDs. Supports projection selection.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<String> response = client.predictedEmission().batchPredictedEmissionByCichemId(
            BatchPredictedEmissionByCichemIdRequest.builder()
                    .body(EmissionCichemIdBatchRequest.builder()
                            .cichemIds(Arrays.asList("DTXCID...", "DTXCID..."))
                            .projection(EmissionBatchProjectionEmissionCichemIdBatchRequest.SUMMARY)
                            .build())
                    .build());
    // TODO: Handle 'response' of type List<String>
} catch (BatchPredictedEmissionByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<String>, BatchPredictedEmissionByCichemIdError> result = client.predictedEmission()
        .batchPredictedEmissionByCichemIdAsResult(BatchPredictedEmissionByCichemIdRequest.builder()
                .body(EmissionCichemIdBatchRequest.builder()
                        .cichemIds(Arrays.asList("DTXCID...", "DTXCID..."))
                        .projection(EmissionBatchProjectionEmissionCichemIdBatchRequest.SUMMARY)
                        .build())
                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<String>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<BatchPredictedEmissionByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[BatchPredictedEmissionByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/BatchPredictedEmissionByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;String&gt;</code>

**OnError**: <code>[BatchPredictedEmissionByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchPredictedEmissionByCichemIdError.kt)</code> holding <code>[BatchPredictedEmissionByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchPredictedEmissionByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;String&gt;, [BatchPredictedEmissionByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchPredictedEmissionByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;String&gt; getPredictedEmissionByCichemId(GetPredictedEmissionByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns predicted emission records for the given chemical ID. Supports optional projection parameter to control response detail level.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<String> response = client.predictedEmission().getPredictedEmissionByCichemId(
            GetPredictedEmissionByCichemIdRequest.builder()
                    .cichemId("DTXCID...")
                    .projection(EmissionProjection.SUMMARY)
                    .build());
    // TODO: Handle 'response' of type List<String>
} catch (GetPredictedEmissionByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<String>, GetPredictedEmissionByCichemIdError> result = client.predictedEmission()
        .getPredictedEmissionByCichemIdAsResult(GetPredictedEmissionByCichemIdRequest.builder()
                .cichemId("DTXCID...")
                .projection(EmissionProjection.SUMMARY)
                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<String>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<GetPredictedEmissionByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[GetPredictedEmissionByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/GetPredictedEmissionByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;String&gt;</code>

**OnError**: <code>[GetPredictedEmissionByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetPredictedEmissionByCichemIdError.kt)</code> holding <code>[GetPredictedEmissionByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetPredictedEmissionByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;String&gt;, [GetPredictedEmissionByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetPredictedEmissionByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## ProductionUse

> Source: [ProductionUse](src/main/kotlin/com/chemicalinsightsapisciapi/api/ProductionUse.kt)

<details>
<summary><code>List&lt;String&gt; batchProductionUseByCichemId(BatchProductionUseByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns production and use volume records for multiple chemical IDs. Supports projection selection.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<String> response = client.productionUse().batchProductionUseByCichemId(
            BatchProductionUseByCichemIdRequest.builder()
                    .body(EmissionCichemIdBatchRequest.builder()
                            .cichemIds(Arrays.asList("DTXCID...", "DTXCID..."))
                            .projection(EmissionBatchProjectionEmissionCichemIdBatchRequest.SUMMARY)
                            .build())
                    .build());
    // TODO: Handle 'response' of type List<String>
} catch (BatchProductionUseByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<String>, BatchProductionUseByCichemIdError> result = client.productionUse()
        .batchProductionUseByCichemIdAsResult(BatchProductionUseByCichemIdRequest.builder()
                .body(EmissionCichemIdBatchRequest.builder()
                        .cichemIds(Arrays.asList("DTXCID...", "DTXCID..."))
                        .projection(EmissionBatchProjectionEmissionCichemIdBatchRequest.SUMMARY)
                        .build())
                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<String>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<BatchProductionUseByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[BatchProductionUseByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/BatchProductionUseByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;String&gt;</code>

**OnError**: <code>[BatchProductionUseByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchProductionUseByCichemIdError.kt)</code> holding <code>[BatchProductionUseByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchProductionUseByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;String&gt;, [BatchProductionUseByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchProductionUseByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;String&gt; getProductionUseByCichemId(GetProductionUseByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns production and use volume records for the given chemical ID. Supports optional projection parameter to control response detail level.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<String> response = client.productionUse().getProductionUseByCichemId(
            GetProductionUseByCichemIdRequest.builder()
                    .cichemId("DTXCID...")
                    .projection(ProductionUseProjection.SUMMARY)
                    .build());
    // TODO: Handle 'response' of type List<String>
} catch (GetProductionUseByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<String>, GetProductionUseByCichemIdError> result = client.productionUse()
        .getProductionUseByCichemIdAsResult(GetProductionUseByCichemIdRequest.builder()
                .cichemId("DTXCID...")
                .projection(ProductionUseProjection.SUMMARY)
                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<String>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<GetProductionUseByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[GetProductionUseByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapisciapi/requests/GetProductionUseByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;String&gt;</code>

**OnError**: <code>[GetProductionUseByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetProductionUseByCichemIdError.kt)</code> holding <code>[GetProductionUseByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetProductionUseByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;String&gt;, [GetProductionUseByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetProductionUseByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## QcLevels

> Source: [QcLevels](src/main/kotlin/com/chemicalinsightsapisciapi/api/QcLevels.kt)

<details>
<summary><code>List&lt;QcLevelResponse&gt; getAll()</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns all records from mv_qc_levels ordered by weight ascending, then id ascending.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<QcLevelResponse> response = client.qcLevels().getAll();
    // TODO: Handle 'response' of type List<QcLevelResponse>
} catch (RawErrorException e) {
    RawError error = e.getError();
    // TODO: Handle 'error' of type RawError
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<QcLevelResponse>, RawError> result = client.qcLevels().getAllAsResult();
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<QcLevelResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<RawError>
}
```

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[QcLevelResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/QcLevelResponse.kt)&gt;</code>

**OnError**: <code>[RawErrorException](src/main/kotlin/com/chemicalinsightsapisciapi/core/exceptions/RawErrorException.kt)</code> holding <code>[RawError](src/main/kotlin/com/chemicalinsightsapisciapi/core/errorresponse/RawError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[QcLevelResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/QcLevelResponse.kt)&gt;, [RawError](src/main/kotlin/com/chemicalinsightsapisciapi/core/errorresponse/RawError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## Tk

> Source: [Tk](src/main/kotlin/com/chemicalinsightsapisciapi/api/Tk.kt)

<details>
<summary><code>List&lt;TkExecSummaryResponse&gt; getByCichemId5(GetByCichemId5Request request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns a summary of TK data availability for a specific chemical identifier across multiple tables. Checks existence in mv_chemicals, mv_httk, mv_invivo (human), mv_invivo (non-human), and mv_ivive tables.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<TkExecSummaryResponse> response = client.tk().getByCichemId5(
            GetByCichemId5Request.builder().cichemId("CICHEM000255273").build());
    // TODO: Handle 'response' of type List<TkExecSummaryResponse>
} catch (GetByCichemId5Exception e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<TkExecSummaryResponse>, GetByCichemId5Error> result = client.tk()
        .getByCichemId5AsResult(GetByCichemId5Request.builder()
                .cichemId("CICHEM000255273")
                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<TkExecSummaryResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<GetByCichemId5Error>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[GetByCichemId5Request](src/main/kotlin/com/chemicalinsightsapisciapi/requests/GetByCichemId5Request.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[TkExecSummaryResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/TkExecSummaryResponse.kt)&gt;</code>

**OnError**: <code>[GetByCichemId5Exception](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByCichemId5Error.kt)</code> holding <code>[GetByCichemId5Error](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByCichemId5Error.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[TkExecSummaryResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/TkExecSummaryResponse.kt)&gt;, [GetByCichemId5Error](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByCichemId5Error.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;HttkMetricsResponse&gt; getMetrics()</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns aggregated metrics across HTTK and IVIVE data including unique chemical counts, in-vivo data (human and animal), and HTTK measurements (measured and predicted).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<HttkMetricsResponse> response = client.tk().getMetrics();
    // TODO: Handle 'response' of type List<HttkMetricsResponse>
} catch (GetMetricsException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<HttkMetricsResponse>, GetMetricsError> result = client.tk().getMetricsAsResult();
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<HttkMetricsResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<GetMetricsError>
}
```

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[HttkMetricsResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/HttkMetricsResponse.kt)&gt;</code>

**OnError**: <code>[GetMetricsException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetMetricsError.kt)</code> holding <code>[GetMetricsError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetMetricsError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[HttkMetricsResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/HttkMetricsResponse.kt)&gt;, [GetMetricsError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetMetricsError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

