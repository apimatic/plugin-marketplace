# Async Reference

Every operation of `ChemicalInsightsApIsCiApiAsyncClient`, the asynchronous client that `client.async()` returns, is listed below in two forms. Both return a `CompletableFuture` and send the request without blocking the calling thread. The method named after the operation completes with the response, and exceptionally on an error status. Its `…AsResult` sibling completes with `ApiResult<T, E>` instead, holding the status code, the headers and either the response or the error, and never completes exceptionally for an error status. The samples wait with `join()`, which throws `CompletionException` when the call failed; its cause is the exception the synchronous client throws for the same failure: the operation's own exception when the spec declares an error type for it, `RawErrorException` when it declares none, and otherwise `SdkConnectionException`, `SdkTimeoutException`, `ResponseDeserializationException` or `AuthException`. The synchronous client is covered in [api-reference.md](api-reference.md).

> Source: [ChemicalInsightsApIsCiApiAsyncClient](src/main/kotlin/com/chemicalinsightsapisciapi/ChemicalInsightsApIsCiApiAsyncClient.kt)

## AsyncChemicalDetails

> Source: [AsyncChemicalDetails](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncChemicalDetails.kt)

<details>
<summary><code>CompletableFuture&lt;ChemicalDetailsListResponse&gt; list1(List1Request request)</code></summary>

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
    ChemicalDetailsListResponse response = client.async()
            .chemicalDetails()
            .list1(List1Request.builder().build())
            .join();
    // TODO: Handle 'response' of type ChemicalDetailsListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof List1Exception) {
        List1Exception cause = (List1Exception) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ChemicalDetailsListResponse, List1Error> result = client.async()
        .chemicalDetails()
        .list1AsResult(List1Request.builder().build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[List1Exception](src/main/kotlin/com/chemicalinsightsapisciapi/errors/List1Error.kt)</code> holding <code>[List1Error](src/main/kotlin/com/chemicalinsightsapisciapi/errors/List1Error.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[ChemicalDetailsListResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ChemicalDetailsListResponse.kt), [List1Error](src/main/kotlin/com/chemicalinsightsapisciapi/errors/List1Error.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncChemicalImage

> Source: [AsyncChemicalImage](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncChemicalImage.kt)

<details>
<summary><code>CompletableFuture&lt;BinaryContent&gt; getImageByChemicalId(GetImageByChemicalIdRequest request)</code></summary>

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
try (BinaryContent response = client.async()
        .chemicalImage()
        .getImageByChemicalId(GetImageByChemicalIdRequest.builder()
                .cichemId("CICHEM000201822")
                .type(ImageType.PNG)
                .build())
        .join()) {
    // TODO: Handle 'response' of type BinaryContent
} catch (CompletionException e) {
    if (e.getCause() instanceof GetImageByChemicalIdException) {
        GetImageByChemicalIdException cause = (GetImageByChemicalIdException) e.getCause();
        cause.getError().errorByteContent().ifPresent(error -> {
            // TODO: Handle 'error' of type ErrorByteContent
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<BinaryContent, GetImageByChemicalIdError> result = client.async()
        .chemicalImage()
        .getImageByChemicalIdAsResult(GetImageByChemicalIdRequest.builder()
                .cichemId("CICHEM000201822")
                .type(ImageType.PNG)
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[GetImageByChemicalIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetImageByChemicalIdError.kt)</code> holding <code>[GetImageByChemicalIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetImageByChemicalIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[BinaryContent](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/BinaryContent.kt), [GetImageByChemicalIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetImageByChemicalIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncChemicalProperties

> Source: [AsyncChemicalProperties](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncChemicalProperties.kt)

<details>
<summary><code>CompletableFuture&lt;ChemicalPropertiesListResponse&gt; list(ListRequest request)</code></summary>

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
    ChemicalPropertiesListResponse response = client.async()
            .chemicalProperties()
            .list(ListRequest.builder().build())
            .join();
    // TODO: Handle 'response' of type ChemicalPropertiesListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ListException) {
        ListException cause = (ListException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ChemicalPropertiesListResponse, ListError> result = client.async()
        .chemicalProperties()
        .listAsResult(ListRequest.builder().build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ListException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/ListError.kt)</code> holding <code>[ListError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/ListError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[ChemicalPropertiesListResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ChemicalPropertiesListResponse.kt), [ListError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/ListError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncChemicalSearch

> Source: [AsyncChemicalSearch](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncChemicalSearch.kt)

<details>
<summary><code>CompletableFuture&lt;List&lt;ChemicalBatchSearchResponse&gt;&gt; postByEqual(PostByEqualRequest request)</code></summary>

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
    List<ChemicalBatchSearchResponse> response = client.async()
            .chemicalSearch()
            .postByEqual(PostByEqualRequest.builder()
                    .body("water\noxidane\n50000\nno-such-chemical")
                    .build())
            .join();
    // TODO: Handle 'response' of type List<ChemicalBatchSearchResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof PostByEqualException) {
        PostByEqualException cause = (PostByEqualException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<ChemicalBatchSearchResponse>, PostByEqualError> result = client.async()
        .chemicalSearch()
        .postByEqualAsResult(PostByEqualRequest.builder()
                .body("water\noxidane\n50000\nno-such-chemical")
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[PostByEqualException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/PostByEqualError.kt)</code> holding <code>[PostByEqualError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/PostByEqualError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[ChemicalBatchSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ChemicalBatchSearchResponse.kt)&gt;, [PostByEqualError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/PostByEqualError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncCollectionChemicals

> Source: [AsyncCollectionChemicals](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncCollectionChemicals.kt)

<details>
<summary><code>CompletableFuture&lt;List&lt;CollectionChemicalIntegrateResponse&gt;&gt; integrate(IntegrateRequest request)</code></summary>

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
    List<CollectionChemicalIntegrateResponse> response = client.async()
            .collectionChemicals()
            .integrate(IntegrateRequest.builder()
                    .body(CollectionChemicalIntegrateRequest.builder()
                            .collections(Arrays.asList(
                                    Arrays.asList(1, 2, 5),
                                    Arrays.asList(6, 7, 2),
                                    Arrays.asList(1, 5, 9, 10)))
                            .build())
                    .build())
            .join();
    // TODO: Handle 'response' of type List<CollectionChemicalIntegrateResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof IntegrateException) {
        IntegrateException cause = (IntegrateException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<CollectionChemicalIntegrateResponse>, IntegrateError> result = client.async()
        .collectionChemicals()
        .integrateAsResult(IntegrateRequest.builder()
                .body(CollectionChemicalIntegrateRequest.builder()
                        .collections(Arrays.asList(
                                Arrays.asList(1, 2, 5),
                                Arrays.asList(6, 7, 2),
                                Arrays.asList(1, 5, 9, 10)))
                        .build())
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[IntegrateException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/IntegrateError.kt)</code> holding <code>[IntegrateError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/IntegrateError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[CollectionChemicalIntegrateResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/CollectionChemicalIntegrateResponse.kt)&gt;, [IntegrateError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/IntegrateError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;CollectionChemicalListResponse&gt; list2(List2Request request)</code></summary>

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
    CollectionChemicalListResponse response = client.async()
            .collectionChemicals()
            .list2(List2Request.builder().build())
            .join();
    // TODO: Handle 'response' of type CollectionChemicalListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof List2Exception) {
        List2Exception cause = (List2Exception) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CollectionChemicalListResponse, List2Error> result = client.async()
        .collectionChemicals()
        .list2AsResult(List2Request.builder().build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[List2Exception](src/main/kotlin/com/chemicalinsightsapisciapi/errors/List2Error.kt)</code> holding <code>[List2Error](src/main/kotlin/com/chemicalinsightsapisciapi/errors/List2Error.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[CollectionChemicalListResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/CollectionChemicalListResponse.kt), [List2Error](src/main/kotlin/com/chemicalinsightsapisciapi/errors/List2Error.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncEmission

> Source: [AsyncEmission](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncEmission.kt)

<details>
<summary><code>CompletableFuture&lt;List&lt;String&gt;&gt; batchEmissionByCichemId(BatchEmissionByCichemIdRequest request)</code></summary>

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
    List<String> response = client.async()
            .emission()
            .batchEmissionByCichemId(BatchEmissionByCichemIdRequest.builder()
                    .body(EmissionCichemIdBatchRequest.builder()
                            .cichemIds(Arrays.asList("DTXCID...", "DTXCID..."))
                            .projection(EmissionBatchProjectionEmissionCichemIdBatchRequest.SUMMARY)
                            .build())
                    .build())
            .join();
    // TODO: Handle 'response' of type List<String>
} catch (CompletionException e) {
    if (e.getCause() instanceof BatchEmissionByCichemIdException) {
        BatchEmissionByCichemIdException cause = (BatchEmissionByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<String>, BatchEmissionByCichemIdError> result = client.async()
        .emission()
        .batchEmissionByCichemIdAsResult(BatchEmissionByCichemIdRequest.builder()
                .body(EmissionCichemIdBatchRequest.builder()
                        .cichemIds(Arrays.asList("DTXCID...", "DTXCID..."))
                        .projection(EmissionBatchProjectionEmissionCichemIdBatchRequest.SUMMARY)
                        .build())
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[BatchEmissionByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchEmissionByCichemIdError.kt)</code> holding <code>[BatchEmissionByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchEmissionByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;String&gt;, [BatchEmissionByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchEmissionByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;String&gt;&gt; getEmissionByCichemId(GetEmissionByCichemIdRequest request)</code></summary>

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
    List<String> response = client.async()
            .emission()
            .getEmissionByCichemId(GetEmissionByCichemIdRequest.builder()
                    .cichemId("DTXCID...")
                    .projection(EmissionProjection.SUMMARY)
                    .build())
            .join();
    // TODO: Handle 'response' of type List<String>
} catch (CompletionException e) {
    if (e.getCause() instanceof GetEmissionByCichemIdException) {
        GetEmissionByCichemIdException cause = (GetEmissionByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<String>, GetEmissionByCichemIdError> result = client.async()
        .emission()
        .getEmissionByCichemIdAsResult(GetEmissionByCichemIdRequest.builder()
                .cichemId("DTXCID...")
                .projection(EmissionProjection.SUMMARY)
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[GetEmissionByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetEmissionByCichemIdError.kt)</code> holding <code>[GetEmissionByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetEmissionByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;String&gt;, [GetEmissionByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetEmissionByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncExposureCdrConsumerData

> Source: [AsyncExposureCdrConsumerData](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncExposureCdrConsumerData.kt)

<details>
<summary><code>CompletableFuture&lt;CdrConsumerDataFullSearchResponse&gt; searchCdrConsumerDataBatchByCichemId(SearchCdrConsumerDataBatchByCichemIdRequest request)</code></summary>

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
    CdrConsumerDataFullSearchResponse response = client.async()
            .exposureCdrConsumerData()
            .searchCdrConsumerDataBatchByCichemId(
                    SearchCdrConsumerDataBatchByCichemIdRequest.builder()
                            .body(CdrConsumerDataBatchRequest.builder().build())
                            .build())
            .join();
    // TODO: Handle 'response' of type CdrConsumerDataFullSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchCdrConsumerDataBatchByCichemIdException) {
        SearchCdrConsumerDataBatchByCichemIdException cause =
                (SearchCdrConsumerDataBatchByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CdrConsumerDataFullSearchResponse, SearchCdrConsumerDataBatchByCichemIdError> result =
        client.async()
                .exposureCdrConsumerData()
                .searchCdrConsumerDataBatchByCichemIdAsResult(
                        SearchCdrConsumerDataBatchByCichemIdRequest.builder()
                                .body(CdrConsumerDataBatchRequest.builder().build())
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchCdrConsumerDataBatchByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCdrConsumerDataBatchByCichemIdError.kt)</code> holding <code>[SearchCdrConsumerDataBatchByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCdrConsumerDataBatchByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[CdrConsumerDataFullSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/CdrConsumerDataFullSearchResponse.kt), [SearchCdrConsumerDataBatchByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCdrConsumerDataBatchByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;CdrConsumerDataResponse&gt; searchCdrConsumerDataByCichemId(SearchCdrConsumerDataByCichemIdRequest request)</code></summary>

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
    CdrConsumerDataResponse response = client.async()
            .exposureCdrConsumerData()
            .searchCdrConsumerDataByCichemId(SearchCdrConsumerDataByCichemIdRequest.builder()
                    .cichemId("CICHEM-12345")
                    .build())
            .join();
    // TODO: Handle 'response' of type CdrConsumerDataResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchCdrConsumerDataByCichemIdException) {
        SearchCdrConsumerDataByCichemIdException cause =
                (SearchCdrConsumerDataByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CdrConsumerDataResponse, SearchCdrConsumerDataByCichemIdError> result = client.async()
        .exposureCdrConsumerData()
        .searchCdrConsumerDataByCichemIdAsResult(SearchCdrConsumerDataByCichemIdRequest.builder()
                .cichemId("CICHEM-12345")
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchCdrConsumerDataByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCdrConsumerDataByCichemIdError.kt)</code> holding <code>[SearchCdrConsumerDataByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCdrConsumerDataByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[CdrConsumerDataResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/CdrConsumerDataResponse.kt), [SearchCdrConsumerDataByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCdrConsumerDataByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncExposureCdrConsumerSummary

> Source: [AsyncExposureCdrConsumerSummary](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncExposureCdrConsumerSummary.kt)

<details>
<summary><code>CompletableFuture&lt;CdrConsumerSummaryResponse&gt; searchCdrConsumerSummaryByCichemId(SearchCdrConsumerSummaryByCichemIdRequest request)</code></summary>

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
    CdrConsumerSummaryResponse response = client.async()
            .exposureCdrConsumerSummary()
            .searchCdrConsumerSummaryByCichemId(SearchCdrConsumerSummaryByCichemIdRequest.builder()
                    .cichemId("CICHEM-12345")
                    .build())
            .join();
    // TODO: Handle 'response' of type CdrConsumerSummaryResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchCdrConsumerSummaryByCichemIdException) {
        SearchCdrConsumerSummaryByCichemIdException cause =
                (SearchCdrConsumerSummaryByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CdrConsumerSummaryResponse, SearchCdrConsumerSummaryByCichemIdError> result =
        client.async()
                .exposureCdrConsumerSummary()
                .searchCdrConsumerSummaryByCichemIdAsResult(
                        SearchCdrConsumerSummaryByCichemIdRequest.builder()
                                .cichemId("CICHEM-12345")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchCdrConsumerSummaryByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCdrConsumerSummaryByCichemIdError.kt)</code> holding <code>[SearchCdrConsumerSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCdrConsumerSummaryByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[CdrConsumerSummaryResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/CdrConsumerSummaryResponse.kt), [SearchCdrConsumerSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCdrConsumerSummaryByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncExposureCdrIndustrialData

> Source: [AsyncExposureCdrIndustrialData](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncExposureCdrIndustrialData.kt)

<details>
<summary><code>CompletableFuture&lt;CdrIndustrialDataFullSearchResponse&gt; searchCdrIndustrialDataBatchByCichemId(SearchCdrIndustrialDataBatchByCichemIdRequest request)</code></summary>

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
    CdrIndustrialDataFullSearchResponse response = client.async()
            .exposureCdrIndustrialData()
            .searchCdrIndustrialDataBatchByCichemId(
                    SearchCdrIndustrialDataBatchByCichemIdRequest.builder()
                            .body(CdrIndustrialDataBatchRequest.builder().build())
                            .build())
            .join();
    // TODO: Handle 'response' of type CdrIndustrialDataFullSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchCdrIndustrialDataBatchByCichemIdException) {
        SearchCdrIndustrialDataBatchByCichemIdException cause =
                (SearchCdrIndustrialDataBatchByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CdrIndustrialDataFullSearchResponse, SearchCdrIndustrialDataBatchByCichemIdError> result =
        client.async()
                .exposureCdrIndustrialData()
                .searchCdrIndustrialDataBatchByCichemIdAsResult(
                        SearchCdrIndustrialDataBatchByCichemIdRequest.builder()
                                .body(CdrIndustrialDataBatchRequest.builder().build())
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchCdrIndustrialDataBatchByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCdrIndustrialDataBatchByCichemIdError.kt)</code> holding <code>[SearchCdrIndustrialDataBatchByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCdrIndustrialDataBatchByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[CdrIndustrialDataFullSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/CdrIndustrialDataFullSearchResponse.kt), [SearchCdrIndustrialDataBatchByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCdrIndustrialDataBatchByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;CdrIndustrialDataResponse&gt; searchCdrIndustrialDataByCichemId(SearchCdrIndustrialDataByCichemIdRequest request)</code></summary>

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
    CdrIndustrialDataResponse response = client.async()
            .exposureCdrIndustrialData()
            .searchCdrIndustrialDataByCichemId(SearchCdrIndustrialDataByCichemIdRequest.builder()
                    .cichemId("CICHEM-12345")
                    .build())
            .join();
    // TODO: Handle 'response' of type CdrIndustrialDataResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchCdrIndustrialDataByCichemIdException) {
        SearchCdrIndustrialDataByCichemIdException cause =
                (SearchCdrIndustrialDataByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CdrIndustrialDataResponse, SearchCdrIndustrialDataByCichemIdError> result = client.async()
        .exposureCdrIndustrialData()
        .searchCdrIndustrialDataByCichemIdAsResult(
                SearchCdrIndustrialDataByCichemIdRequest.builder().cichemId("CICHEM-12345").build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchCdrIndustrialDataByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCdrIndustrialDataByCichemIdError.kt)</code> holding <code>[SearchCdrIndustrialDataByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCdrIndustrialDataByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[CdrIndustrialDataResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/CdrIndustrialDataResponse.kt), [SearchCdrIndustrialDataByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCdrIndustrialDataByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncExposureCdrIndustrialSummary

> Source: [AsyncExposureCdrIndustrialSummary](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncExposureCdrIndustrialSummary.kt)

<details>
<summary><code>CompletableFuture&lt;CdrIndustrialSummaryResponse&gt; searchCdrIndustrialSummaryByCichemId(SearchCdrIndustrialSummaryByCichemIdRequest request)</code></summary>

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
    CdrIndustrialSummaryResponse response = client.async()
            .exposureCdrIndustrialSummary()
            .searchCdrIndustrialSummaryByCichemId(
                    SearchCdrIndustrialSummaryByCichemIdRequest.builder()
                            .cichemId("CICHEM-12345")
                            .build())
            .join();
    // TODO: Handle 'response' of type CdrIndustrialSummaryResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchCdrIndustrialSummaryByCichemIdException) {
        SearchCdrIndustrialSummaryByCichemIdException cause =
                (SearchCdrIndustrialSummaryByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CdrIndustrialSummaryResponse, SearchCdrIndustrialSummaryByCichemIdError> result =
        client.async()
                .exposureCdrIndustrialSummary()
                .searchCdrIndustrialSummaryByCichemIdAsResult(
                        SearchCdrIndustrialSummaryByCichemIdRequest.builder()
                                .cichemId("CICHEM-12345")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchCdrIndustrialSummaryByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCdrIndustrialSummaryByCichemIdError.kt)</code> holding <code>[SearchCdrIndustrialSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCdrIndustrialSummaryByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[CdrIndustrialSummaryResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/CdrIndustrialSummaryResponse.kt), [SearchCdrIndustrialSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCdrIndustrialSummaryByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncExposureCacheInfrastructure

> Source: [AsyncExposureCacheInfrastructure](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncExposureCacheInfrastructure.kt)

<details>
<summary><code>CompletableFuture&lt;List&lt;CacheStatusResponse&gt;&gt; getExposureCacheStatuses()</code></summary>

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
    List<CacheStatusResponse> response = client.async()
            .exposureCacheInfrastructure()
            .getExposureCacheStatuses()
            .join();
    // TODO: Handle 'response' of type List<CacheStatusResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof GetExposureCacheStatusesException) {
        GetExposureCacheStatusesException cause = (GetExposureCacheStatusesException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<CacheStatusResponse>, GetExposureCacheStatusesError> result = client.async()
        .exposureCacheInfrastructure()
        .getExposureCacheStatusesAsResult()
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[GetExposureCacheStatusesException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetExposureCacheStatusesError.kt)</code> holding <code>[GetExposureCacheStatusesError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetExposureCacheStatusesError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[CacheStatusResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/CacheStatusResponse.kt)&gt;, [GetExposureCacheStatusesError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetExposureCacheStatusesError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;ExposureCardResponse&gt;&gt; getExposureCardSnapshot()</code></summary>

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
    List<ExposureCardResponse> response = client.async()
            .exposureCacheInfrastructure()
            .getExposureCardSnapshot()
            .join();
    // TODO: Handle 'response' of type List<ExposureCardResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof GetExposureCardSnapshotException) {
        GetExposureCardSnapshotException cause = (GetExposureCardSnapshotException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<ExposureCardResponse>, GetExposureCardSnapshotError> result = client.async()
        .exposureCacheInfrastructure()
        .getExposureCardSnapshotAsResult()
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[GetExposureCardSnapshotException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetExposureCardSnapshotError.kt)</code> holding <code>[GetExposureCardSnapshotError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetExposureCardSnapshotError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[ExposureCardResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ExposureCardResponse.kt)&gt;, [GetExposureCardSnapshotError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetExposureCardSnapshotError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncExposureExposureInferences

> Source: [AsyncExposureExposureInferences](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncExposureExposureInferences.kt)

<details>
<summary><code>CompletableFuture&lt;List&lt;ExposureInferencesFullResponse&gt;&gt; getExposureInferencesByCichemId(GetExposureInferencesByCichemIdRequest request)</code></summary>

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
    List<ExposureInferencesFullResponse> response = client.async()
            .exposureExposureInferences()
            .getExposureInferencesByCichemId(GetExposureInferencesByCichemIdRequest.builder()
                    .cichemId("CICHEM000204420")
                    .build())
            .join();
    // TODO: Handle 'response' of type List<ExposureInferencesFullResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof GetExposureInferencesByCichemIdException) {
        GetExposureInferencesByCichemIdException cause =
                (GetExposureInferencesByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<ExposureInferencesFullResponse>, GetExposureInferencesByCichemIdError> result =
        client.async()
                .exposureExposureInferences()
                .getExposureInferencesByCichemIdAsResult(
                        GetExposureInferencesByCichemIdRequest.builder()
                                .cichemId("CICHEM000204420")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[GetExposureInferencesByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetExposureInferencesByCichemIdError.kt)</code> holding <code>[GetExposureInferencesByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetExposureInferencesByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[ExposureInferencesFullResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ExposureInferencesFullResponse.kt)&gt;, [GetExposureInferencesByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetExposureInferencesByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;ExposureInferencesFullResponse&gt;&gt; getExposureInferencesByCichemIds(GetExposureInferencesByCichemIdsRequest request)</code></summary>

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
    List<ExposureInferencesFullResponse> response = client.async()
            .exposureExposureInferences()
            .getExposureInferencesByCichemIds(GetExposureInferencesByCichemIdsRequest.builder()
                    .body(ExposureInferencesBatchRequest.builder().build())
                    .build())
            .join();
    // TODO: Handle 'response' of type List<ExposureInferencesFullResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof GetExposureInferencesByCichemIdsException) {
        GetExposureInferencesByCichemIdsException cause =
                (GetExposureInferencesByCichemIdsException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<ExposureInferencesFullResponse>, GetExposureInferencesByCichemIdsError> result =
        client.async()
                .exposureExposureInferences()
                .getExposureInferencesByCichemIdsAsResult(
                        GetExposureInferencesByCichemIdsRequest.builder()
                                .body(ExposureInferencesBatchRequest.builder().build())
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[GetExposureInferencesByCichemIdsException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetExposureInferencesByCichemIdsError.kt)</code> holding <code>[GetExposureInferencesByCichemIdsError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetExposureInferencesByCichemIdsError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[ExposureInferencesFullResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ExposureInferencesFullResponse.kt)&gt;, [GetExposureInferencesByCichemIdsError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetExposureInferencesByCichemIdsError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncExposureFunctionalUse

> Source: [AsyncExposureFunctionalUse](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncExposureFunctionalUse.kt)

<details>
<summary><code>CompletableFuture&lt;FunctionalUseFullSearchResponse&gt; searchCollectedFunctionalUseBatchByCichemId(SearchCollectedFunctionalUseBatchByCichemIdRequest request)</code></summary>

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
    FunctionalUseFullSearchResponse response = client.async()
            .exposureFunctionalUse()
            .searchCollectedFunctionalUseBatchByCichemId(
                    SearchCollectedFunctionalUseBatchByCichemIdRequest.builder()
                            .body(FunctionalUseBatchRequest.builder().build())
                            .build())
            .join();
    // TODO: Handle 'response' of type FunctionalUseFullSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchCollectedFunctionalUseBatchByCichemIdException) {
        SearchCollectedFunctionalUseBatchByCichemIdException cause =
                (SearchCollectedFunctionalUseBatchByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<FunctionalUseFullSearchResponse, SearchCollectedFunctionalUseBatchByCichemIdError> result =
        client.async()
                .exposureFunctionalUse()
                .searchCollectedFunctionalUseBatchByCichemIdAsResult(
                        SearchCollectedFunctionalUseBatchByCichemIdRequest.builder()
                                .body(FunctionalUseBatchRequest.builder().build())
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchCollectedFunctionalUseBatchByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCollectedFunctionalUseBatchByCichemIdError.kt)</code> holding <code>[SearchCollectedFunctionalUseBatchByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCollectedFunctionalUseBatchByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[FunctionalUseFullSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/FunctionalUseFullSearchResponse.kt), [SearchCollectedFunctionalUseBatchByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCollectedFunctionalUseBatchByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;FunctionalUseResponse&gt; searchCollectedFunctionalUseByCichemId(SearchCollectedFunctionalUseByCichemIdRequest request)</code></summary>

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
    FunctionalUseResponse response = client.async()
            .exposureFunctionalUse()
            .searchCollectedFunctionalUseByCichemId(
                    SearchCollectedFunctionalUseByCichemIdRequest.builder()
                            .cichemId("CICHEM-12345")
                            .build())
            .join();
    // TODO: Handle 'response' of type FunctionalUseResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchCollectedFunctionalUseByCichemIdException) {
        SearchCollectedFunctionalUseByCichemIdException cause =
                (SearchCollectedFunctionalUseByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<FunctionalUseResponse, SearchCollectedFunctionalUseByCichemIdError> result =
        client.async()
                .exposureFunctionalUse()
                .searchCollectedFunctionalUseByCichemIdAsResult(
                        SearchCollectedFunctionalUseByCichemIdRequest.builder()
                                .cichemId("CICHEM-12345")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchCollectedFunctionalUseByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCollectedFunctionalUseByCichemIdError.kt)</code> holding <code>[SearchCollectedFunctionalUseByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCollectedFunctionalUseByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[FunctionalUseResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/FunctionalUseResponse.kt), [SearchCollectedFunctionalUseByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCollectedFunctionalUseByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;PredictedFunctionalUseFullSearchResponse&gt; searchPredictedFunctionalUseBatchByCichemId(SearchPredictedFunctionalUseBatchByCichemIdRequest request)</code></summary>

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
    PredictedFunctionalUseFullSearchResponse response = client.async()
            .exposureFunctionalUse()
            .searchPredictedFunctionalUseBatchByCichemId(
                    SearchPredictedFunctionalUseBatchByCichemIdRequest.builder()
                            .body(PredictedFunctionalUseBatchRequest.builder().build())
                            .build())
            .join();
    // TODO: Handle 'response' of type PredictedFunctionalUseFullSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchPredictedFunctionalUseBatchByCichemIdException) {
        SearchPredictedFunctionalUseBatchByCichemIdException cause =
                (SearchPredictedFunctionalUseBatchByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<PredictedFunctionalUseFullSearchResponse, SearchPredictedFunctionalUseBatchByCichemIdError> result =
        client.async()
                .exposureFunctionalUse()
                .searchPredictedFunctionalUseBatchByCichemIdAsResult(
                        SearchPredictedFunctionalUseBatchByCichemIdRequest.builder()
                                .body(PredictedFunctionalUseBatchRequest.builder().build())
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchPredictedFunctionalUseBatchByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchPredictedFunctionalUseBatchByCichemIdError.kt)</code> holding <code>[SearchPredictedFunctionalUseBatchByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchPredictedFunctionalUseBatchByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[PredictedFunctionalUseFullSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/PredictedFunctionalUseFullSearchResponse.kt), [SearchPredictedFunctionalUseBatchByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchPredictedFunctionalUseBatchByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;PredictedFunctionalUseResponse&gt; searchPredictedFunctionalUseByCichemId(SearchPredictedFunctionalUseByCichemIdRequest request)</code></summary>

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
    PredictedFunctionalUseResponse response = client.async()
            .exposureFunctionalUse()
            .searchPredictedFunctionalUseByCichemId(
                    SearchPredictedFunctionalUseByCichemIdRequest.builder()
                            .cichemId("CICHEM-12345")
                            .build())
            .join();
    // TODO: Handle 'response' of type PredictedFunctionalUseResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchPredictedFunctionalUseByCichemIdException) {
        SearchPredictedFunctionalUseByCichemIdException cause =
                (SearchPredictedFunctionalUseByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<PredictedFunctionalUseResponse, SearchPredictedFunctionalUseByCichemIdError> result =
        client.async()
                .exposureFunctionalUse()
                .searchPredictedFunctionalUseByCichemIdAsResult(
                        SearchPredictedFunctionalUseByCichemIdRequest.builder()
                                .cichemId("CICHEM-12345")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchPredictedFunctionalUseByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchPredictedFunctionalUseByCichemIdError.kt)</code> holding <code>[SearchPredictedFunctionalUseByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchPredictedFunctionalUseByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[PredictedFunctionalUseResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/PredictedFunctionalUseResponse.kt), [SearchPredictedFunctionalUseByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchPredictedFunctionalUseByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncExposureIntakeExposurePathways

> Source: [AsyncExposureIntakeExposurePathways](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncExposureIntakeExposurePathways.kt)

<details>
<summary><code>CompletableFuture&lt;ExposurePathwaysFullSearchResponse&gt; searchExposurePathwaysBatchByCichemId(SearchExposurePathwaysBatchByCichemIdRequest request)</code></summary>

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
    ExposurePathwaysFullSearchResponse response = client.async()
            .exposureIntakeExposurePathways()
            .searchExposurePathwaysBatchByCichemId(
                    SearchExposurePathwaysBatchByCichemIdRequest.builder()
                            .body(ExposurePathwaysBatchRequest.builder().build())
                            .build())
            .join();
    // TODO: Handle 'response' of type ExposurePathwaysFullSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchExposurePathwaysBatchByCichemIdException) {
        SearchExposurePathwaysBatchByCichemIdException cause =
                (SearchExposurePathwaysBatchByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ExposurePathwaysFullSearchResponse, SearchExposurePathwaysBatchByCichemIdError> result =
        client.async()
                .exposureIntakeExposurePathways()
                .searchExposurePathwaysBatchByCichemIdAsResult(
                        SearchExposurePathwaysBatchByCichemIdRequest.builder()
                                .body(ExposurePathwaysBatchRequest.builder().build())
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchExposurePathwaysBatchByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchExposurePathwaysBatchByCichemIdError.kt)</code> holding <code>[SearchExposurePathwaysBatchByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchExposurePathwaysBatchByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[ExposurePathwaysFullSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ExposurePathwaysFullSearchResponse.kt), [SearchExposurePathwaysBatchByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchExposurePathwaysBatchByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;ExposurePathwaysFullSearchResponse&gt; searchExposurePathwaysByCichemId(SearchExposurePathwaysByCichemIdRequest request)</code></summary>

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
    ExposurePathwaysFullSearchResponse response = client.async()
            .exposureIntakeExposurePathways()
            .searchExposurePathwaysByCichemId(SearchExposurePathwaysByCichemIdRequest.builder()
                    .cichemId("CICHEM-001")
                    .build())
            .join();
    // TODO: Handle 'response' of type ExposurePathwaysFullSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchExposurePathwaysByCichemIdException) {
        SearchExposurePathwaysByCichemIdException cause =
                (SearchExposurePathwaysByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ExposurePathwaysFullSearchResponse, SearchExposurePathwaysByCichemIdError> result =
        client.async()
                .exposureIntakeExposurePathways()
                .searchExposurePathwaysByCichemIdAsResult(
                        SearchExposurePathwaysByCichemIdRequest.builder()
                                .cichemId("CICHEM-001")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchExposurePathwaysByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchExposurePathwaysByCichemIdError.kt)</code> holding <code>[SearchExposurePathwaysByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchExposurePathwaysByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[ExposurePathwaysFullSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ExposurePathwaysFullSearchResponse.kt), [SearchExposurePathwaysByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchExposurePathwaysByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncExposureIntakeSummary

> Source: [AsyncExposureIntakeSummary](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncExposureIntakeSummary.kt)

<details>
<summary><code>CompletableFuture&lt;List&lt;ExposureIntakeSummaryResponse&gt;&gt; getExposureIntakeSummaryByCichemId(GetExposureIntakeSummaryByCichemIdRequest request)</code></summary>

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
    List<ExposureIntakeSummaryResponse> response = client.async()
            .exposureIntakeSummary()
            .getExposureIntakeSummaryByCichemId(GetExposureIntakeSummaryByCichemIdRequest.builder()
                    .cichemId("CICHEM000225292")
                    .build())
            .join();
    // TODO: Handle 'response' of type List<ExposureIntakeSummaryResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof GetExposureIntakeSummaryByCichemIdException) {
        GetExposureIntakeSummaryByCichemIdException cause =
                (GetExposureIntakeSummaryByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<ExposureIntakeSummaryResponse>, GetExposureIntakeSummaryByCichemIdError> result =
        client.async()
                .exposureIntakeSummary()
                .getExposureIntakeSummaryByCichemIdAsResult(
                        GetExposureIntakeSummaryByCichemIdRequest.builder()
                                .cichemId("CICHEM000225292")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[GetExposureIntakeSummaryByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetExposureIntakeSummaryByCichemIdError.kt)</code> holding <code>[GetExposureIntakeSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetExposureIntakeSummaryByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[ExposureIntakeSummaryResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ExposureIntakeSummaryResponse.kt)&gt;, [GetExposureIntakeSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetExposureIntakeSummaryByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncExposureListPresence

> Source: [AsyncExposureListPresence](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncExposureListPresence.kt)

<details>
<summary><code>CompletableFuture&lt;ListPresenceResponse&gt; getListPresenceByCichemId(GetListPresenceByCichemIdRequest request)</code></summary>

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
    ListPresenceResponse response = client.async()
            .exposureListPresence()
            .getListPresenceByCichemId(GetListPresenceByCichemIdRequest.builder()
                    .cichemId("CICHEM-12345")
                    .build())
            .join();
    // TODO: Handle 'response' of type ListPresenceResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof GetListPresenceByCichemIdException) {
        GetListPresenceByCichemIdException cause =
                (GetListPresenceByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ListPresenceResponse, GetListPresenceByCichemIdError> result = client.async()
        .exposureListPresence()
        .getListPresenceByCichemIdAsResult(GetListPresenceByCichemIdRequest.builder()
                .cichemId("CICHEM-12345")
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[GetListPresenceByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetListPresenceByCichemIdError.kt)</code> holding <code>[GetListPresenceByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetListPresenceByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[ListPresenceResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ListPresenceResponse.kt), [GetListPresenceByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetListPresenceByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;ListPresenceFullSearchResponse&gt; searchListPresenceBatchByCichemId(SearchListPresenceBatchByCichemIdRequest request)</code></summary>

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
    ListPresenceFullSearchResponse response = client.async()
            .exposureListPresence()
            .searchListPresenceBatchByCichemId(SearchListPresenceBatchByCichemIdRequest.builder()
                    .body(ListPresenceBatchRequest.builder().build())
                    .build())
            .join();
    // TODO: Handle 'response' of type ListPresenceFullSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchListPresenceBatchByCichemIdException) {
        SearchListPresenceBatchByCichemIdException cause =
                (SearchListPresenceBatchByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ListPresenceFullSearchResponse, SearchListPresenceBatchByCichemIdError> result =
        client.async()
                .exposureListPresence()
                .searchListPresenceBatchByCichemIdAsResult(
                        SearchListPresenceBatchByCichemIdRequest.builder()
                                .body(ListPresenceBatchRequest.builder().build())
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchListPresenceBatchByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchListPresenceBatchByCichemIdError.kt)</code> holding <code>[SearchListPresenceBatchByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchListPresenceBatchByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[ListPresenceFullSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ListPresenceFullSearchResponse.kt), [SearchListPresenceBatchByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchListPresenceBatchByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncExposureMedia

> Source: [AsyncExposureMedia](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncExposureMedia.kt)

<details>
<summary><code>CompletableFuture&lt;List&lt;MediaResponse&gt;&gt; getAllMedia()</code></summary>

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
    List<MediaResponse> response = client.async().exposureMedia().getAllMedia().join();
    // TODO: Handle 'response' of type List<MediaResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof GetAllMediaException) {
        GetAllMediaException cause = (GetAllMediaException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<MediaResponse>, GetAllMediaError> result = client.async()
        .exposureMedia()
        .getAllMediaAsResult()
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[GetAllMediaException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetAllMediaError.kt)</code> holding <code>[GetAllMediaError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetAllMediaError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[MediaResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/MediaResponse.kt)&gt;, [GetAllMediaError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetAllMediaError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;MediaResponse&gt;&gt; getMediaByCichemId(GetMediaByCichemIdRequest request)</code></summary>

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
    List<MediaResponse> response = client.async()
            .exposureMedia()
            .getMediaByCichemId(GetMediaByCichemIdRequest.builder()
                    .cichemId("CICHEM000200063")
                    .build())
            .join();
    // TODO: Handle 'response' of type List<MediaResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof GetMediaByCichemIdException) {
        GetMediaByCichemIdException cause = (GetMediaByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<MediaResponse>, GetMediaByCichemIdError> result = client.async()
        .exposureMedia()
        .getMediaByCichemIdAsResult(GetMediaByCichemIdRequest.builder()
                .cichemId("CICHEM000200063")
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[GetMediaByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetMediaByCichemIdError.kt)</code> holding <code>[GetMediaByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetMediaByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[MediaResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/MediaResponse.kt)&gt;, [GetMediaByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetMediaByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncExposureProductCategories

> Source: [AsyncExposureProductCategories](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncExposureProductCategories.kt)

<details>
<summary><code>CompletableFuture&lt;ProductCategoryFullSearchResponse&gt; searchProductCategoriesBatchByCichemId(SearchProductCategoriesBatchByCichemIdRequest request)</code></summary>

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
    ProductCategoryFullSearchResponse response = client.async()
            .exposureProductCategories()
            .searchProductCategoriesBatchByCichemId(
                    SearchProductCategoriesBatchByCichemIdRequest.builder()
                            .body(ProductCategoryBatchRequest.builder().build())
                            .build())
            .join();
    // TODO: Handle 'response' of type ProductCategoryFullSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchProductCategoriesBatchByCichemIdException) {
        SearchProductCategoriesBatchByCichemIdException cause =
                (SearchProductCategoriesBatchByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ProductCategoryFullSearchResponse, SearchProductCategoriesBatchByCichemIdError> result =
        client.async()
                .exposureProductCategories()
                .searchProductCategoriesBatchByCichemIdAsResult(
                        SearchProductCategoriesBatchByCichemIdRequest.builder()
                                .body(ProductCategoryBatchRequest.builder().build())
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchProductCategoriesBatchByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchProductCategoriesBatchByCichemIdError.kt)</code> holding <code>[SearchProductCategoriesBatchByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchProductCategoriesBatchByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[ProductCategoryFullSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ProductCategoryFullSearchResponse.kt), [SearchProductCategoriesBatchByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchProductCategoriesBatchByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;ProductCategoryResponse&gt; searchProductCategoriesByCichemId(SearchProductCategoriesByCichemIdRequest request)</code></summary>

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
    ProductCategoryResponse response = client.async()
            .exposureProductCategories()
            .searchProductCategoriesByCichemId(SearchProductCategoriesByCichemIdRequest.builder()
                    .cichemId("CICHEM-12345")
                    .build())
            .join();
    // TODO: Handle 'response' of type ProductCategoryResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchProductCategoriesByCichemIdException) {
        SearchProductCategoriesByCichemIdException cause =
                (SearchProductCategoriesByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ProductCategoryResponse, SearchProductCategoriesByCichemIdError> result = client.async()
        .exposureProductCategories()
        .searchProductCategoriesByCichemIdAsResult(
                SearchProductCategoriesByCichemIdRequest.builder().cichemId("CICHEM-12345").build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchProductCategoriesByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchProductCategoriesByCichemIdError.kt)</code> holding <code>[SearchProductCategoriesByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchProductCategoriesByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[ProductCategoryResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ProductCategoryResponse.kt), [SearchProductCategoriesByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchProductCategoriesByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncExposureProductComposition

> Source: [AsyncExposureProductComposition](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncExposureProductComposition.kt)

<details>
<summary><code>CompletableFuture&lt;ProductCompositionFullSearchResponse&gt; searchProductCompositionsBatchByCichemId(SearchProductCompositionsBatchByCichemIdRequest request)</code></summary>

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
    ProductCompositionFullSearchResponse response = client.async()
            .exposureProductComposition()
            .searchProductCompositionsBatchByCichemId(
                    SearchProductCompositionsBatchByCichemIdRequest.builder()
                            .body(ProductCompositionBatchRequest.builder().build())
                            .build())
            .join();
    // TODO: Handle 'response' of type ProductCompositionFullSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchProductCompositionsBatchByCichemIdException) {
        SearchProductCompositionsBatchByCichemIdException cause =
                (SearchProductCompositionsBatchByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ProductCompositionFullSearchResponse, SearchProductCompositionsBatchByCichemIdError> result =
        client.async()
                .exposureProductComposition()
                .searchProductCompositionsBatchByCichemIdAsResult(
                        SearchProductCompositionsBatchByCichemIdRequest.builder()
                                .body(ProductCompositionBatchRequest.builder().build())
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchProductCompositionsBatchByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchProductCompositionsBatchByCichemIdError.kt)</code> holding <code>[SearchProductCompositionsBatchByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchProductCompositionsBatchByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[ProductCompositionFullSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ProductCompositionFullSearchResponse.kt), [SearchProductCompositionsBatchByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchProductCompositionsBatchByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;ProductCompositionResponse&gt; searchProductCompositionsByCichemId(SearchProductCompositionsByCichemIdRequest request)</code></summary>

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
    ProductCompositionResponse response = client.async()
            .exposureProductComposition()
            .searchProductCompositionsByCichemId(
                    SearchProductCompositionsByCichemIdRequest.builder()
                            .cichemId("CICHEM-12345")
                            .build())
            .join();
    // TODO: Handle 'response' of type ProductCompositionResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchProductCompositionsByCichemIdException) {
        SearchProductCompositionsByCichemIdException cause =
                (SearchProductCompositionsByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ProductCompositionResponse, SearchProductCompositionsByCichemIdError> result =
        client.async()
                .exposureProductComposition()
                .searchProductCompositionsByCichemIdAsResult(
                        SearchProductCompositionsByCichemIdRequest.builder()
                                .cichemId("CICHEM-12345")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchProductCompositionsByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchProductCompositionsByCichemIdError.kt)</code> holding <code>[SearchProductCompositionsByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchProductCompositionsByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[ProductCompositionResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ProductCompositionResponse.kt), [SearchProductCompositionsByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchProductCompositionsByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncExposureUseFunctionCategoryDefinitions

> Source: [AsyncExposureUseFunctionCategoryDefinitions](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncExposureUseFunctionCategoryDefinitions.kt)

<details>
<summary><code>CompletableFuture&lt;FunctionCategoryDefinitionDetailSearchResponse&gt; searchFunctionCategoryDefinitionsByFunctionCategory(SearchFunctionCategoryDefinitionsByFunctionCategoryRequest request)</code></summary>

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
    FunctionCategoryDefinitionDetailSearchResponse response = client.async()
            .exposureUseFunctionCategoryDefinitions()
            .searchFunctionCategoryDefinitionsByFunctionCategory(
                    SearchFunctionCategoryDefinitionsByFunctionCategoryRequest.builder()
                            .functionCategory("Adhesives and Sealants")
                            .build())
            .join();
    // TODO: Handle 'response' of type FunctionCategoryDefinitionDetailSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchFunctionCategoryDefinitionsByFunctionCategoryException) {
        SearchFunctionCategoryDefinitionsByFunctionCategoryException cause =
                (SearchFunctionCategoryDefinitionsByFunctionCategoryException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<FunctionCategoryDefinitionDetailSearchResponse, SearchFunctionCategoryDefinitionsByFunctionCategoryError> result =
        client.async()
                .exposureUseFunctionCategoryDefinitions()
                .searchFunctionCategoryDefinitionsByFunctionCategoryAsResult(
                        SearchFunctionCategoryDefinitionsByFunctionCategoryRequest.builder()
                                .functionCategory("Adhesives and Sealants")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchFunctionCategoryDefinitionsByFunctionCategoryException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchFunctionCategoryDefinitionsByFunctionCategoryError.kt)</code> holding <code>[SearchFunctionCategoryDefinitionsByFunctionCategoryError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchFunctionCategoryDefinitionsByFunctionCategoryError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[FunctionCategoryDefinitionDetailSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/FunctionCategoryDefinitionDetailSearchResponse.kt), [SearchFunctionCategoryDefinitionsByFunctionCategoryError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchFunctionCategoryDefinitionsByFunctionCategoryError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncExposureUseListPresenceKeywordDefinitions

> Source: [AsyncExposureUseListPresenceKeywordDefinitions](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncExposureUseListPresenceKeywordDefinitions.kt)

<details>
<summary><code>CompletableFuture&lt;ListPresenceKeywordDefinitionDetailSearchResponse&gt; searchListPresenceKeywordDefinitionsByKeyword(SearchListPresenceKeywordDefinitionsByKeywordRequest request)</code></summary>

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
    ListPresenceKeywordDefinitionDetailSearchResponse response = client.async()
            .exposureUseListPresenceKeywordDefinitions()
            .searchListPresenceKeywordDefinitionsByKeyword(
                    SearchListPresenceKeywordDefinitionsByKeywordRequest.builder()
                            .keyword("Cosmetics")
                            .build())
            .join();
    // TODO: Handle 'response' of type ListPresenceKeywordDefinitionDetailSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchListPresenceKeywordDefinitionsByKeywordException) {
        SearchListPresenceKeywordDefinitionsByKeywordException cause =
                (SearchListPresenceKeywordDefinitionsByKeywordException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ListPresenceKeywordDefinitionDetailSearchResponse, SearchListPresenceKeywordDefinitionsByKeywordError> result =
        client.async()
                .exposureUseListPresenceKeywordDefinitions()
                .searchListPresenceKeywordDefinitionsByKeywordAsResult(
                        SearchListPresenceKeywordDefinitionsByKeywordRequest.builder()
                                .keyword("Cosmetics")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchListPresenceKeywordDefinitionsByKeywordException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchListPresenceKeywordDefinitionsByKeywordError.kt)</code> holding <code>[SearchListPresenceKeywordDefinitionsByKeywordError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchListPresenceKeywordDefinitionsByKeywordError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[ListPresenceKeywordDefinitionDetailSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ListPresenceKeywordDefinitionDetailSearchResponse.kt), [SearchListPresenceKeywordDefinitionsByKeywordError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchListPresenceKeywordDefinitionsByKeywordError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncExposureUsePucDefinitions

> Source: [AsyncExposureUsePucDefinitions](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncExposureUsePucDefinitions.kt)

<details>
<summary><code>CompletableFuture&lt;PucDefinitionDetailSearchResponse&gt; searchPucDefinitionsByPucShort(SearchPucDefinitionsByPucShortRequest request)</code></summary>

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
    PucDefinitionDetailSearchResponse response = client.async()
            .exposureUsePucDefinitions()
            .searchPucDefinitionsByPucShort(SearchPucDefinitionsByPucShortRequest.builder()
                    .pucShort(
                            "Arts, Crafts, and Office Supplies_art and craft supplies_paints and finishes")
                    .build())
            .join();
    // TODO: Handle 'response' of type PucDefinitionDetailSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchPucDefinitionsByPucShortException) {
        SearchPucDefinitionsByPucShortException cause =
                (SearchPucDefinitionsByPucShortException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<PucDefinitionDetailSearchResponse, SearchPucDefinitionsByPucShortError> result =
        client.async()
                .exposureUsePucDefinitions()
                .searchPucDefinitionsByPucShortAsResult(
                        SearchPucDefinitionsByPucShortRequest.builder()
                                .pucShort(
                                        "Arts, Crafts, and Office Supplies_art and craft supplies_paints and finishes")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchPucDefinitionsByPucShortException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchPucDefinitionsByPucShortError.kt)</code> holding <code>[SearchPucDefinitionsByPucShortError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchPucDefinitionsByPucShortError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[PucDefinitionDetailSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/PucDefinitionDetailSearchResponse.kt), [SearchPucDefinitionsByPucShortError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchPucDefinitionsByPucShortError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncExposureUseCollections

> Source: [AsyncExposureUseCollections](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncExposureUseCollections.kt)

<details>
<summary><code>CompletableFuture&lt;List&lt;UseCollectionsCollectionResponse&gt;&gt; listUseCollections()</code></summary>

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
    List<UseCollectionsCollectionResponse> response = client.async()
            .exposureUseCollections()
            .listUseCollections()
            .join();
    // TODO: Handle 'response' of type List<UseCollectionsCollectionResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof ListUseCollectionsException) {
        ListUseCollectionsException cause = (ListUseCollectionsException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<UseCollectionsCollectionResponse>, ListUseCollectionsError> result = client.async()
        .exposureUseCollections()
        .listUseCollectionsAsResult()
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ListUseCollectionsException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/ListUseCollectionsError.kt)</code> holding <code>[ListUseCollectionsError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/ListUseCollectionsError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[UseCollectionsCollectionResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/UseCollectionsCollectionResponse.kt)&gt;, [ListUseCollectionsError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/ListUseCollectionsError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncExposureUseSummary

> Source: [AsyncExposureUseSummary](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncExposureUseSummary.kt)

<details>
<summary><code>CompletableFuture&lt;List&lt;ExposureUseSummaryResponse&gt;&gt; getExposureUseSummaryByCichemId(GetExposureUseSummaryByCichemIdRequest request)</code></summary>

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
    List<ExposureUseSummaryResponse> response = client.async()
            .exposureUseSummary()
            .getExposureUseSummaryByCichemId(GetExposureUseSummaryByCichemIdRequest.builder()
                    .cichemId("CICHEM000225292")
                    .build())
            .join();
    // TODO: Handle 'response' of type List<ExposureUseSummaryResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof GetExposureUseSummaryByCichemIdException) {
        GetExposureUseSummaryByCichemIdException cause =
                (GetExposureUseSummaryByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<ExposureUseSummaryResponse>, GetExposureUseSummaryByCichemIdError> result =
        client.async()
                .exposureUseSummary()
                .getExposureUseSummaryByCichemIdAsResult(
                        GetExposureUseSummaryByCichemIdRequest.builder()
                                .cichemId("CICHEM000225292")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[GetExposureUseSummaryByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetExposureUseSummaryByCichemIdError.kt)</code> holding <code>[GetExposureUseSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetExposureUseSummaryByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[ExposureUseSummaryResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ExposureUseSummaryResponse.kt)&gt;, [GetExposureUseSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetExposureUseSummaryByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncGridConfig

> Source: [AsyncGridConfig](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncGridConfig.kt)

<details>
<summary><code>CompletableFuture&lt;List&lt;GridColumnCreatedResponse&gt;&gt; createColumns(CreateColumnsRequest request)</code></summary>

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
    List<GridColumnCreatedResponse> response = client.async()
            .gridConfig()
            .createColumns(CreateColumnsRequest.builder()
                    .gridKey("study-results")
                    .body(Arrays.asList(GridColumnConfigRequest.builder().build()))
                    .build())
            .join();
    // TODO: Handle 'response' of type List<GridColumnCreatedResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof CreateColumnsException) {
        CreateColumnsException cause = (CreateColumnsException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<GridColumnCreatedResponse>, CreateColumnsError> result = client.async()
        .gridConfig()
        .createColumnsAsResult(CreateColumnsRequest.builder()
                .gridKey("study-results")
                .body(Arrays.asList(GridColumnConfigRequest.builder().build()))
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[CreateColumnsException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/CreateColumnsError.kt)</code> holding <code>[CreateColumnsError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/CreateColumnsError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[GridColumnCreatedResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/GridColumnCreatedResponse.kt)&gt;, [CreateColumnsError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/CreateColumnsError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;GridConfigResponse&gt; createGrid(CreateGridRequest request)</code></summary>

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
    GridConfigResponse response = client.async()
            .gridConfig()
            .createGrid(CreateGridRequest.builder()
                    .body(GridConfigRequest.builder().build())
                    .build())
            .join();
    // TODO: Handle 'response' of type GridConfigResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof CreateGridException) {
        CreateGridException cause = (CreateGridException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<GridConfigResponse, CreateGridError> result = client.async()
        .gridConfig()
        .createGridAsResult(CreateGridRequest.builder()
                .body(GridConfigRequest.builder().build())
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[CreateGridException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/CreateGridError.kt)</code> holding <code>[CreateGridError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/CreateGridError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[GridConfigResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/GridConfigResponse.kt), [CreateGridError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/CreateGridError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;GridConfigResponse&gt; getByGridKey(GetByGridKeyRequest request)</code></summary>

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
    GridConfigResponse response = client.async()
            .gridConfig()
            .getByGridKey(GetByGridKeyRequest.builder()
                    .gridKey("traditional-toxicity-results")
                    .build())
            .join();
    // TODO: Handle 'response' of type GridConfigResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof GetByGridKeyException) {
        GetByGridKeyException cause = (GetByGridKeyException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<GridConfigResponse, GetByGridKeyError> result = client.async()
        .gridConfig()
        .getByGridKeyAsResult(GetByGridKeyRequest.builder()
                .gridKey("traditional-toxicity-results")
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[GetByGridKeyException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByGridKeyError.kt)</code> holding <code>[GetByGridKeyError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByGridKeyError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[GridConfigResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/GridConfigResponse.kt), [GetByGridKeyError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByGridKeyError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncHtppCategorySummary

> Source: [AsyncHtppCategorySummary](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncHtppCategorySummary.kt)

<details>
<summary><code>CompletableFuture&lt;List&lt;HtppCategorySummaryResponse&gt;&gt; searchHtppCategoryBatchByCichemId(SearchHtppCategoryBatchByCichemIdRequest request)</code></summary>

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
    List<HtppCategorySummaryResponse> response = client.async()
            .htppCategorySummary()
            .searchHtppCategoryBatchByCichemId(SearchHtppCategoryBatchByCichemIdRequest.builder()
                    .body(HtppCategoryBatchRequest.builder().build())
                    .build())
            .join();
    // TODO: Handle 'response' of type List<HtppCategorySummaryResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchHtppCategoryBatchByCichemIdException) {
        SearchHtppCategoryBatchByCichemIdException cause =
                (SearchHtppCategoryBatchByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<HtppCategorySummaryResponse>, SearchHtppCategoryBatchByCichemIdError> result =
        client.async()
                .htppCategorySummary()
                .searchHtppCategoryBatchByCichemIdAsResult(
                        SearchHtppCategoryBatchByCichemIdRequest.builder()
                                .body(HtppCategoryBatchRequest.builder().build())
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchHtppCategoryBatchByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchHtppCategoryBatchByCichemIdError.kt)</code> holding <code>[SearchHtppCategoryBatchByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchHtppCategoryBatchByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[HtppCategorySummaryResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/HtppCategorySummaryResponse.kt)&gt;, [SearchHtppCategoryBatchByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchHtppCategoryBatchByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;HtppCategorySummaryResponse&gt;&gt; searchHtppCategoryByCichemId(SearchHtppCategoryByCichemIdRequest request)</code></summary>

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
    List<HtppCategorySummaryResponse> response = client.async()
            .htppCategorySummary()
            .searchHtppCategoryByCichemId(SearchHtppCategoryByCichemIdRequest.builder()
                    .cichemId("CICHEM010365120")
                    .build())
            .join();
    // TODO: Handle 'response' of type List<HtppCategorySummaryResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchHtppCategoryByCichemIdException) {
        SearchHtppCategoryByCichemIdException cause =
                (SearchHtppCategoryByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<HtppCategorySummaryResponse>, SearchHtppCategoryByCichemIdError> result =
        client.async()
                .htppCategorySummary()
                .searchHtppCategoryByCichemIdAsResult(SearchHtppCategoryByCichemIdRequest.builder()
                        .cichemId("CICHEM010365120")
                        .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchHtppCategoryByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchHtppCategoryByCichemIdError.kt)</code> holding <code>[SearchHtppCategoryByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchHtppCategoryByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[HtppCategorySummaryResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/HtppCategorySummaryResponse.kt)&gt;, [SearchHtppCategoryByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchHtppCategoryByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncHazardCarcinogenicClassification

> Source: [AsyncHazardCarcinogenicClassification](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncHazardCarcinogenicClassification.kt)

<details>
<summary><code>CompletableFuture&lt;CarcinogenicClassificationSearchResponse&gt; searchCarcinogenicClassificationBatchByCichemId(SearchCarcinogenicClassificationBatchByCichemIdRequest request)</code></summary>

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
    CarcinogenicClassificationSearchResponse response = client.async()
            .hazardCarcinogenicClassification()
            .searchCarcinogenicClassificationBatchByCichemId(
                    SearchCarcinogenicClassificationBatchByCichemIdRequest.builder()
                            .body(CarcinogenicClassificationBatchByCichemIdRequest.builder()
                                    .cichemIds(Arrays.asList("some example string"))
                                    .build())
                            .build())
            .join();
    // TODO: Handle 'response' of type CarcinogenicClassificationSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchCarcinogenicClassificationBatchByCichemIdException) {
        SearchCarcinogenicClassificationBatchByCichemIdException cause =
                (SearchCarcinogenicClassificationBatchByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CarcinogenicClassificationSearchResponse, SearchCarcinogenicClassificationBatchByCichemIdError> result =
        client.async()
                .hazardCarcinogenicClassification()
                .searchCarcinogenicClassificationBatchByCichemIdAsResult(
                        SearchCarcinogenicClassificationBatchByCichemIdRequest.builder()
                                .body(CarcinogenicClassificationBatchByCichemIdRequest.builder()
                                        .cichemIds(Arrays.asList("some example string"))
                                        .build())
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchCarcinogenicClassificationBatchByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCarcinogenicClassificationBatchByCichemIdError.kt)</code> holding <code>[SearchCarcinogenicClassificationBatchByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCarcinogenicClassificationBatchByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[CarcinogenicClassificationSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/CarcinogenicClassificationSearchResponse.kt), [SearchCarcinogenicClassificationBatchByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCarcinogenicClassificationBatchByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;CarcinogenicClassificationSearchResponse&gt; searchCarcinogenicClassificationByCichemId(SearchCarcinogenicClassificationByCichemIdRequest request)</code></summary>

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
    CarcinogenicClassificationSearchResponse response = client.async()
            .hazardCarcinogenicClassification()
            .searchCarcinogenicClassificationByCichemId(
                    SearchCarcinogenicClassificationByCichemIdRequest.builder()
                            .cichemId("CICHEM000215970")
                            .build())
            .join();
    // TODO: Handle 'response' of type CarcinogenicClassificationSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchCarcinogenicClassificationByCichemIdException) {
        SearchCarcinogenicClassificationByCichemIdException cause =
                (SearchCarcinogenicClassificationByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CarcinogenicClassificationSearchResponse, SearchCarcinogenicClassificationByCichemIdError> result =
        client.async()
                .hazardCarcinogenicClassification()
                .searchCarcinogenicClassificationByCichemIdAsResult(
                        SearchCarcinogenicClassificationByCichemIdRequest.builder()
                                .cichemId("CICHEM000215970")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchCarcinogenicClassificationByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCarcinogenicClassificationByCichemIdError.kt)</code> holding <code>[SearchCarcinogenicClassificationByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCarcinogenicClassificationByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[CarcinogenicClassificationSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/CarcinogenicClassificationSearchResponse.kt), [SearchCarcinogenicClassificationByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchCarcinogenicClassificationByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncHazardSkinSensitization

> Source: [AsyncHazardSkinSensitization](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncHazardSkinSensitization.kt)

<details>
<summary><code>CompletableFuture&lt;SkinSensitizationSummarySearchResponse&gt; searchSkinSensitization(SearchSkinSensitizationRequest request)</code></summary>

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
    SkinSensitizationSummarySearchResponse response = client.async()
            .hazardSkinSensitization()
            .searchSkinSensitization(SearchSkinSensitizationRequest.builder()
                    .cichemId("CICHEM000278713")
                    .build())
            .join();
    // TODO: Handle 'response' of type SkinSensitizationSummarySearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchSkinSensitizationException) {
        SearchSkinSensitizationException cause = (SearchSkinSensitizationException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<SkinSensitizationSummarySearchResponse, SearchSkinSensitizationError> result =
        client.async()
                .hazardSkinSensitization()
                .searchSkinSensitizationAsResult(SearchSkinSensitizationRequest.builder()
                        .cichemId("CICHEM000278713")
                        .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchSkinSensitizationException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchSkinSensitizationError.kt)</code> holding <code>[SearchSkinSensitizationError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchSkinSensitizationError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[SkinSensitizationSummarySearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/SkinSensitizationSummarySearchResponse.kt), [SearchSkinSensitizationError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchSkinSensitizationError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;SkinSensitizationSummarySearchResponse&gt; searchSkinSensitizationBatchByCichemId(SearchSkinSensitizationBatchByCichemIdRequest request)</code></summary>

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
    SkinSensitizationSummarySearchResponse response = client.async()
            .hazardSkinSensitization()
            .searchSkinSensitizationBatchByCichemId(
                    SearchSkinSensitizationBatchByCichemIdRequest.builder()
                            .body(SkinSensitizationByCichemIdBatchRequest.builder()
                                    .cichemIds(Arrays.asList("some example string"))
                                    .build())
                            .build())
            .join();
    // TODO: Handle 'response' of type SkinSensitizationSummarySearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchSkinSensitizationBatchByCichemIdException) {
        SearchSkinSensitizationBatchByCichemIdException cause =
                (SearchSkinSensitizationBatchByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<SkinSensitizationSummarySearchResponse, SearchSkinSensitizationBatchByCichemIdError> result =
        client.async()
                .hazardSkinSensitization()
                .searchSkinSensitizationBatchByCichemIdAsResult(
                        SearchSkinSensitizationBatchByCichemIdRequest.builder()
                                .body(SkinSensitizationByCichemIdBatchRequest.builder()
                                        .cichemIds(Arrays.asList("some example string"))
                                        .build())
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchSkinSensitizationBatchByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchSkinSensitizationBatchByCichemIdError.kt)</code> holding <code>[SearchSkinSensitizationBatchByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchSkinSensitizationBatchByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[SkinSensitizationSummarySearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/SkinSensitizationSummarySearchResponse.kt), [SearchSkinSensitizationBatchByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchSkinSensitizationBatchByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;SkinSensitizationSummarySearchResponse&gt; searchSkinSensitizationByCichemId(SearchSkinSensitizationByCichemIdRequest request)</code></summary>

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
    SkinSensitizationSummarySearchResponse response = client.async()
            .hazardSkinSensitization()
            .searchSkinSensitizationByCichemId(SearchSkinSensitizationByCichemIdRequest.builder()
                    .cichemId("CICHEM000278713")
                    .build())
            .join();
    // TODO: Handle 'response' of type SkinSensitizationSummarySearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchSkinSensitizationByCichemIdException) {
        SearchSkinSensitizationByCichemIdException cause =
                (SearchSkinSensitizationByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<SkinSensitizationSummarySearchResponse, SearchSkinSensitizationByCichemIdError> result =
        client.async()
                .hazardSkinSensitization()
                .searchSkinSensitizationByCichemIdAsResult(
                        SearchSkinSensitizationByCichemIdRequest.builder()
                                .cichemId("CICHEM000278713")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchSkinSensitizationByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchSkinSensitizationByCichemIdError.kt)</code> holding <code>[SearchSkinSensitizationByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchSkinSensitizationByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[SkinSensitizationSummarySearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/SkinSensitizationSummarySearchResponse.kt), [SearchSkinSensitizationByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchSkinSensitizationByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncHazardTargetedAssaysAssayAnnotation

> Source: [AsyncHazardTargetedAssaysAssayAnnotation](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncHazardTargetedAssaysAssayAnnotation.kt)

<details>
<summary><code>CompletableFuture&lt;AssayAnnotationsSearchResponse&gt; searchAssayAnnotationsByAeid(SearchAssayAnnotationsByAeidRequest request)</code></summary>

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
    AssayAnnotationsSearchResponse response = client.async()
            .hazardTargetedAssaysAssayAnnotation()
            .searchAssayAnnotationsByAeid(SearchAssayAnnotationsByAeidRequest.builder()
                    .aeid(1)
                    .build())
            .join();
    // TODO: Handle 'response' of type AssayAnnotationsSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchAssayAnnotationsByAeidException) {
        SearchAssayAnnotationsByAeidException cause =
                (SearchAssayAnnotationsByAeidException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<AssayAnnotationsSearchResponse, SearchAssayAnnotationsByAeidError> result = client.async()
        .hazardTargetedAssaysAssayAnnotation()
        .searchAssayAnnotationsByAeidAsResult(SearchAssayAnnotationsByAeidRequest.builder()
                .aeid(1)
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchAssayAnnotationsByAeidException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayAnnotationsByAeidError.kt)</code> holding <code>[SearchAssayAnnotationsByAeidError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayAnnotationsByAeidError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[AssayAnnotationsSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/AssayAnnotationsSearchResponse.kt), [SearchAssayAnnotationsByAeidError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayAnnotationsByAeidError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;AssayAnnotationsSearchResponse&gt; searchAssayAnnotationsByAssayName(SearchAssayAnnotationsByAssayNameRequest request)</code></summary>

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
    AssayAnnotationsSearchResponse response = client.async()
            .hazardTargetedAssaysAssayAnnotation()
            .searchAssayAnnotationsByAssayName(SearchAssayAnnotationsByAssayNameRequest.builder()
                    .assayName("some example string")
                    .build())
            .join();
    // TODO: Handle 'response' of type AssayAnnotationsSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchAssayAnnotationsByAssayNameException) {
        SearchAssayAnnotationsByAssayNameException cause =
                (SearchAssayAnnotationsByAssayNameException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<AssayAnnotationsSearchResponse, SearchAssayAnnotationsByAssayNameError> result =
        client.async()
                .hazardTargetedAssaysAssayAnnotation()
                .searchAssayAnnotationsByAssayNameAsResult(
                        SearchAssayAnnotationsByAssayNameRequest.builder()
                                .assayName("some example string")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchAssayAnnotationsByAssayNameException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayAnnotationsByAssayNameError.kt)</code> holding <code>[SearchAssayAnnotationsByAssayNameError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayAnnotationsByAssayNameError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[AssayAnnotationsSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/AssayAnnotationsSearchResponse.kt), [SearchAssayAnnotationsByAssayNameError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayAnnotationsByAssayNameError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;AssayAnnotationsSearchResponse&gt; searchAssayAnnotationsByNcbiTaxonId(SearchAssayAnnotationsByNcbiTaxonIdRequest request)</code></summary>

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
    AssayAnnotationsSearchResponse response = client.async()
            .hazardTargetedAssaysAssayAnnotation()
            .searchAssayAnnotationsByNcbiTaxonId(
                    SearchAssayAnnotationsByNcbiTaxonIdRequest.builder().ncbiTaxonId(9606).build())
            .join();
    // TODO: Handle 'response' of type AssayAnnotationsSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchAssayAnnotationsByNcbiTaxonIdException) {
        SearchAssayAnnotationsByNcbiTaxonIdException cause =
                (SearchAssayAnnotationsByNcbiTaxonIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<AssayAnnotationsSearchResponse, SearchAssayAnnotationsByNcbiTaxonIdError> result =
        client.async()
                .hazardTargetedAssaysAssayAnnotation()
                .searchAssayAnnotationsByNcbiTaxonIdAsResult(
                        SearchAssayAnnotationsByNcbiTaxonIdRequest.builder()
                                .ncbiTaxonId(9606)
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchAssayAnnotationsByNcbiTaxonIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayAnnotationsByNcbiTaxonIdError.kt)</code> holding <code>[SearchAssayAnnotationsByNcbiTaxonIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayAnnotationsByNcbiTaxonIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[AssayAnnotationsSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/AssayAnnotationsSearchResponse.kt), [SearchAssayAnnotationsByNcbiTaxonIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayAnnotationsByNcbiTaxonIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;AssayAnnotationsSearchResponse&gt; searchAssayAnnotationsByOfficialSymbol(SearchAssayAnnotationsByOfficialSymbolRequest request)</code></summary>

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
    AssayAnnotationsSearchResponse response = client.async()
            .hazardTargetedAssaysAssayAnnotation()
            .searchAssayAnnotationsByOfficialSymbol(
                    SearchAssayAnnotationsByOfficialSymbolRequest.builder()
                            .symbol("some example string")
                            .build())
            .join();
    // TODO: Handle 'response' of type AssayAnnotationsSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchAssayAnnotationsByOfficialSymbolException) {
        SearchAssayAnnotationsByOfficialSymbolException cause =
                (SearchAssayAnnotationsByOfficialSymbolException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<AssayAnnotationsSearchResponse, SearchAssayAnnotationsByOfficialSymbolError> result =
        client.async()
                .hazardTargetedAssaysAssayAnnotation()
                .searchAssayAnnotationsByOfficialSymbolAsResult(
                        SearchAssayAnnotationsByOfficialSymbolRequest.builder()
                                .symbol("some example string")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchAssayAnnotationsByOfficialSymbolException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayAnnotationsByOfficialSymbolError.kt)</code> holding <code>[SearchAssayAnnotationsByOfficialSymbolError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayAnnotationsByOfficialSymbolError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[AssayAnnotationsSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/AssayAnnotationsSearchResponse.kt), [SearchAssayAnnotationsByOfficialSymbolError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayAnnotationsByOfficialSymbolError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;AssayAnnotationsSearchResponse&gt; searchAssayAnnotationsByTissue(SearchAssayAnnotationsByTissueRequest request)</code></summary>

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
    AssayAnnotationsSearchResponse response = client.async()
            .hazardTargetedAssaysAssayAnnotation()
            .searchAssayAnnotationsByTissue(SearchAssayAnnotationsByTissueRequest.builder()
                    .tissue("some example string")
                    .build())
            .join();
    // TODO: Handle 'response' of type AssayAnnotationsSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchAssayAnnotationsByTissueException) {
        SearchAssayAnnotationsByTissueException cause =
                (SearchAssayAnnotationsByTissueException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<AssayAnnotationsSearchResponse, SearchAssayAnnotationsByTissueError> result =
        client.async()
                .hazardTargetedAssaysAssayAnnotation()
                .searchAssayAnnotationsByTissueAsResult(
                        SearchAssayAnnotationsByTissueRequest.builder()
                                .tissue("some example string")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchAssayAnnotationsByTissueException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayAnnotationsByTissueError.kt)</code> holding <code>[SearchAssayAnnotationsByTissueError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayAnnotationsByTissueError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[AssayAnnotationsSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/AssayAnnotationsSearchResponse.kt), [SearchAssayAnnotationsByTissueError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayAnnotationsByTissueError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncHazardTargetedAssaysAssayLists

> Source: [AsyncHazardTargetedAssaysAssayLists](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncHazardTargetedAssaysAssayLists.kt)

<details>
<summary><code>CompletableFuture&lt;AssayListsSearchResponse&gt; searchAssayListsByAeid(SearchAssayListsByAeidRequest request)</code></summary>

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
    AssayListsSearchResponse response = client.async()
            .hazardTargetedAssaysAssayLists()
            .searchAssayListsByAeid(SearchAssayListsByAeidRequest.builder().aeid(1).build())
            .join();
    // TODO: Handle 'response' of type AssayListsSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchAssayListsByAeidException) {
        SearchAssayListsByAeidException cause = (SearchAssayListsByAeidException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<AssayListsSearchResponse, SearchAssayListsByAeidError> result = client.async()
        .hazardTargetedAssaysAssayLists()
        .searchAssayListsByAeidAsResult(SearchAssayListsByAeidRequest.builder().aeid(1).build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchAssayListsByAeidException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayListsByAeidError.kt)</code> holding <code>[SearchAssayListsByAeidError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayListsByAeidError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[AssayListsSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/AssayListsSearchResponse.kt), [SearchAssayListsByAeidError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayListsByAeidError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;AssayListsSearchResponse&gt; searchAssayListsByName(SearchAssayListsByNameRequest request)</code></summary>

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
    AssayListsSearchResponse response = client.async()
            .hazardTargetedAssaysAssayLists()
            .searchAssayListsByName(SearchAssayListsByNameRequest.builder()
                    .name("some example string")
                    .build())
            .join();
    // TODO: Handle 'response' of type AssayListsSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchAssayListsByNameException) {
        SearchAssayListsByNameException cause = (SearchAssayListsByNameException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<AssayListsSearchResponse, SearchAssayListsByNameError> result = client.async()
        .hazardTargetedAssaysAssayLists()
        .searchAssayListsByNameAsResult(SearchAssayListsByNameRequest.builder()
                .name("some example string")
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchAssayListsByNameException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayListsByNameError.kt)</code> holding <code>[SearchAssayListsByNameError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayListsByNameError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[AssayListsSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/AssayListsSearchResponse.kt), [SearchAssayListsByNameError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchAssayListsByNameError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncHazardTargetedAssaysBioactivity

> Source: [AsyncHazardTargetedAssaysBioactivity](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncHazardTargetedAssaysBioactivity.kt)

<details>
<summary><code>CompletableFuture&lt;BioactivitySearchResponse&gt; searchBioactivityByAeid(SearchBioactivityByAeidRequest request)</code></summary>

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
    BioactivitySearchResponse response = client.async()
            .hazardTargetedAssaysBioactivity()
            .searchBioactivityByAeid(SearchBioactivityByAeidRequest.builder().aeid(1L).build())
            .join();
    // TODO: Handle 'response' of type BioactivitySearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchBioactivityByAeidException) {
        SearchBioactivityByAeidException cause = (SearchBioactivityByAeidException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<BioactivitySearchResponse, SearchBioactivityByAeidError> result = client.async()
        .hazardTargetedAssaysBioactivity()
        .searchBioactivityByAeidAsResult(SearchBioactivityByAeidRequest.builder().aeid(1L).build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchBioactivityByAeidException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchBioactivityByAeidError.kt)</code> holding <code>[SearchBioactivityByAeidError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchBioactivityByAeidError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[BioactivitySearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/BioactivitySearchResponse.kt), [SearchBioactivityByAeidError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchBioactivityByAeidError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncHazardTargetedAssaysMcAllData

> Source: [AsyncHazardTargetedAssaysMcAllData](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncHazardTargetedAssaysMcAllData.kt)

<details>
<summary><code>CompletableFuture&lt;McAllDataSearchResponse&gt; searchMcAllDataByAeid(SearchMcAllDataByAeidRequest request)</code></summary>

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
    McAllDataSearchResponse response = client.async()
            .hazardTargetedAssaysMcAllData()
            .searchMcAllDataByAeid(SearchMcAllDataByAeidRequest.builder().aeid(1L).build())
            .join();
    // TODO: Handle 'response' of type McAllDataSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchMcAllDataByAeidException) {
        SearchMcAllDataByAeidException cause = (SearchMcAllDataByAeidException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<McAllDataSearchResponse, SearchMcAllDataByAeidError> result = client.async()
        .hazardTargetedAssaysMcAllData()
        .searchMcAllDataByAeidAsResult(SearchMcAllDataByAeidRequest.builder().aeid(1L).build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchMcAllDataByAeidException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcAllDataByAeidError.kt)</code> holding <code>[SearchMcAllDataByAeidError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcAllDataByAeidError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[McAllDataSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/McAllDataSearchResponse.kt), [SearchMcAllDataByAeidError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcAllDataByAeidError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;McAllDataSearchResponse&gt; searchMcAllDataByCichemId(SearchMcAllDataByCichemIdRequest request)</code></summary>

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
    McAllDataSearchResponse response = client.async()
            .hazardTargetedAssaysMcAllData()
            .searchMcAllDataByCichemId(SearchMcAllDataByCichemIdRequest.builder()
                    .cichemId("some example string")
                    .build())
            .join();
    // TODO: Handle 'response' of type McAllDataSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchMcAllDataByCichemIdException) {
        SearchMcAllDataByCichemIdException cause =
                (SearchMcAllDataByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<McAllDataSearchResponse, SearchMcAllDataByCichemIdError> result = client.async()
        .hazardTargetedAssaysMcAllData()
        .searchMcAllDataByCichemIdAsResult(SearchMcAllDataByCichemIdRequest.builder()
                .cichemId("some example string")
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchMcAllDataByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcAllDataByCichemIdError.kt)</code> holding <code>[SearchMcAllDataByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcAllDataByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[McAllDataSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/McAllDataSearchResponse.kt), [SearchMcAllDataByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcAllDataByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncHazardTargetedAssaysMcBioactivitySummary

> Source: [AsyncHazardTargetedAssaysMcBioactivitySummary](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncHazardTargetedAssaysMcBioactivitySummary.kt)

<details>
<summary><code>CompletableFuture&lt;McBioactivitySummarySearchResponse&gt; searchMcBioactivitySummaryByCichemId(SearchMcBioactivitySummaryByCichemIdRequest request)</code></summary>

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
    McBioactivitySummarySearchResponse response = client.async()
            .hazardTargetedAssaysMcBioactivitySummary()
            .searchMcBioactivitySummaryByCichemId(
                    SearchMcBioactivitySummaryByCichemIdRequest.builder()
                            .cichemId("some example string")
                            .build())
            .join();
    // TODO: Handle 'response' of type McBioactivitySummarySearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchMcBioactivitySummaryByCichemIdException) {
        SearchMcBioactivitySummaryByCichemIdException cause =
                (SearchMcBioactivitySummaryByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<McBioactivitySummarySearchResponse, SearchMcBioactivitySummaryByCichemIdError> result =
        client.async()
                .hazardTargetedAssaysMcBioactivitySummary()
                .searchMcBioactivitySummaryByCichemIdAsResult(
                        SearchMcBioactivitySummaryByCichemIdRequest.builder()
                                .cichemId("some example string")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchMcBioactivitySummaryByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcBioactivitySummaryByCichemIdError.kt)</code> holding <code>[SearchMcBioactivitySummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcBioactivitySummaryByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[McBioactivitySummarySearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/McBioactivitySummarySearchResponse.kt), [SearchMcBioactivitySummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcBioactivitySummaryByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncHazardTargetedAssaysMcBioactivitySummaryByAssayList

> Source: [AsyncHazardTargetedAssaysMcBioactivitySummaryByAssayList](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncHazardTargetedAssaysMcBioactivitySummaryByAssayList.kt)

<details>
<summary><code>CompletableFuture&lt;McBioactivitySummaryByAssayListSearchResponse&gt; searchMcBioactivitySummaryByAssayListByAssayListId(SearchMcBioactivitySummaryByAssayListByAssayListIdRequest request)</code></summary>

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
    McBioactivitySummaryByAssayListSearchResponse response = client.async()
            .hazardTargetedAssaysMcBioactivitySummaryByAssayList()
            .searchMcBioactivitySummaryByAssayListByAssayListId(
                    SearchMcBioactivitySummaryByAssayListByAssayListIdRequest.builder()
                            .assayListId(1)
                            .build())
            .join();
    // TODO: Handle 'response' of type McBioactivitySummaryByAssayListSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchMcBioactivitySummaryByAssayListByAssayListIdException) {
        SearchMcBioactivitySummaryByAssayListByAssayListIdException cause =
                (SearchMcBioactivitySummaryByAssayListByAssayListIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<McBioactivitySummaryByAssayListSearchResponse, SearchMcBioactivitySummaryByAssayListByAssayListIdError> result =
        client.async()
                .hazardTargetedAssaysMcBioactivitySummaryByAssayList()
                .searchMcBioactivitySummaryByAssayListByAssayListIdAsResult(
                        SearchMcBioactivitySummaryByAssayListByAssayListIdRequest.builder()
                                .assayListId(1)
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchMcBioactivitySummaryByAssayListByAssayListIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcBioactivitySummaryByAssayListByAssayListIdError.kt)</code> holding <code>[SearchMcBioactivitySummaryByAssayListByAssayListIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcBioactivitySummaryByAssayListByAssayListIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[McBioactivitySummaryByAssayListSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/McBioactivitySummaryByAssayListSearchResponse.kt), [SearchMcBioactivitySummaryByAssayListByAssayListIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcBioactivitySummaryByAssayListByAssayListIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;McBioactivitySummaryByAssayListSearchResponse&gt; searchMcBioactivitySummaryByAssayListByAssayListName(SearchMcBioactivitySummaryByAssayListByAssayListNameRequest request)</code></summary>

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
    McBioactivitySummaryByAssayListSearchResponse response = client.async()
            .hazardTargetedAssaysMcBioactivitySummaryByAssayList()
            .searchMcBioactivitySummaryByAssayListByAssayListName(
                    SearchMcBioactivitySummaryByAssayListByAssayListNameRequest.builder()
                            .assayListName("some example string")
                            .build())
            .join();
    // TODO: Handle 'response' of type McBioactivitySummaryByAssayListSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchMcBioactivitySummaryByAssayListByAssayListNameException) {
        SearchMcBioactivitySummaryByAssayListByAssayListNameException cause =
                (SearchMcBioactivitySummaryByAssayListByAssayListNameException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<McBioactivitySummaryByAssayListSearchResponse, SearchMcBioactivitySummaryByAssayListByAssayListNameError> result =
        client.async()
                .hazardTargetedAssaysMcBioactivitySummaryByAssayList()
                .searchMcBioactivitySummaryByAssayListByAssayListNameAsResult(
                        SearchMcBioactivitySummaryByAssayListByAssayListNameRequest.builder()
                                .assayListName("some example string")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchMcBioactivitySummaryByAssayListByAssayListNameException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcBioactivitySummaryByAssayListByAssayListNameError.kt)</code> holding <code>[SearchMcBioactivitySummaryByAssayListByAssayListNameError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcBioactivitySummaryByAssayListByAssayListNameError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[McBioactivitySummaryByAssayListSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/McBioactivitySummaryByAssayListSearchResponse.kt), [SearchMcBioactivitySummaryByAssayListByAssayListNameError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcBioactivitySummaryByAssayListByAssayListNameError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;McBioactivitySummaryByAssayListSearchResponse&gt; searchMcBioactivitySummaryByAssayListByCichemId(SearchMcBioactivitySummaryByAssayListByCichemIdRequest request)</code></summary>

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
    McBioactivitySummaryByAssayListSearchResponse response = client.async()
            .hazardTargetedAssaysMcBioactivitySummaryByAssayList()
            .searchMcBioactivitySummaryByAssayListByCichemId(
                    SearchMcBioactivitySummaryByAssayListByCichemIdRequest.builder()
                            .cichemId("some example string")
                            .build())
            .join();
    // TODO: Handle 'response' of type McBioactivitySummaryByAssayListSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchMcBioactivitySummaryByAssayListByCichemIdException) {
        SearchMcBioactivitySummaryByAssayListByCichemIdException cause =
                (SearchMcBioactivitySummaryByAssayListByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<McBioactivitySummaryByAssayListSearchResponse, SearchMcBioactivitySummaryByAssayListByCichemIdError> result =
        client.async()
                .hazardTargetedAssaysMcBioactivitySummaryByAssayList()
                .searchMcBioactivitySummaryByAssayListByCichemIdAsResult(
                        SearchMcBioactivitySummaryByAssayListByCichemIdRequest.builder()
                                .cichemId("some example string")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchMcBioactivitySummaryByAssayListByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcBioactivitySummaryByAssayListByCichemIdError.kt)</code> holding <code>[SearchMcBioactivitySummaryByAssayListByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcBioactivitySummaryByAssayListByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[McBioactivitySummaryByAssayListSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/McBioactivitySummaryByAssayListSearchResponse.kt), [SearchMcBioactivitySummaryByAssayListByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcBioactivitySummaryByAssayListByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncHazardTargetedAssaysMcRepresentativeSample

> Source: [AsyncHazardTargetedAssaysMcRepresentativeSample](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncHazardTargetedAssaysMcRepresentativeSample.kt)

<details>
<summary><code>CompletableFuture&lt;McRepresentativeSampleSearchResponse&gt; searchMcRepresentativeSampleByAeid(SearchMcRepresentativeSampleByAeidRequest request)</code></summary>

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
    McRepresentativeSampleSearchResponse response = client.async()
            .hazardTargetedAssaysMcRepresentativeSample()
            .searchMcRepresentativeSampleByAeid(SearchMcRepresentativeSampleByAeidRequest.builder()
                    .aeid(1L)
                    .build())
            .join();
    // TODO: Handle 'response' of type McRepresentativeSampleSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchMcRepresentativeSampleByAeidException) {
        SearchMcRepresentativeSampleByAeidException cause =
                (SearchMcRepresentativeSampleByAeidException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<McRepresentativeSampleSearchResponse, SearchMcRepresentativeSampleByAeidError> result =
        client.async()
                .hazardTargetedAssaysMcRepresentativeSample()
                .searchMcRepresentativeSampleByAeidAsResult(
                        SearchMcRepresentativeSampleByAeidRequest.builder().aeid(1L).build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchMcRepresentativeSampleByAeidException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcRepresentativeSampleByAeidError.kt)</code> holding <code>[SearchMcRepresentativeSampleByAeidError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcRepresentativeSampleByAeidError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[McRepresentativeSampleSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/McRepresentativeSampleSearchResponse.kt), [SearchMcRepresentativeSampleByAeidError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMcRepresentativeSampleByAeidError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncHazardTargetedAssaysMinimumBioactivity

> Source: [AsyncHazardTargetedAssaysMinimumBioactivity](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncHazardTargetedAssaysMinimumBioactivity.kt)

<details>
<summary><code>CompletableFuture&lt;MinimumBioactivitySearchResponse&gt; searchMinimumBioactivityByCichemId(SearchMinimumBioactivityByCichemIdRequest request)</code></summary>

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
    MinimumBioactivitySearchResponse response = client.async()
            .hazardTargetedAssaysMinimumBioactivity()
            .searchMinimumBioactivityByCichemId(SearchMinimumBioactivityByCichemIdRequest.builder()
                    .cichemId("some example string")
                    .build())
            .join();
    // TODO: Handle 'response' of type MinimumBioactivitySearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchMinimumBioactivityByCichemIdException) {
        SearchMinimumBioactivityByCichemIdException cause =
                (SearchMinimumBioactivityByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<MinimumBioactivitySearchResponse, SearchMinimumBioactivityByCichemIdError> result =
        client.async()
                .hazardTargetedAssaysMinimumBioactivity()
                .searchMinimumBioactivityByCichemIdAsResult(
                        SearchMinimumBioactivityByCichemIdRequest.builder()
                                .cichemId("some example string")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchMinimumBioactivityByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMinimumBioactivityByCichemIdError.kt)</code> holding <code>[SearchMinimumBioactivityByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMinimumBioactivityByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[MinimumBioactivitySearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/MinimumBioactivitySearchResponse.kt), [SearchMinimumBioactivityByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchMinimumBioactivityByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncHazardTargetedAssaysScAllData

> Source: [AsyncHazardTargetedAssaysScAllData](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncHazardTargetedAssaysScAllData.kt)

<details>
<summary><code>CompletableFuture&lt;ScAllDataSearchResponse&gt; searchScAllDataByAeid(SearchScAllDataByAeidRequest request)</code></summary>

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
    ScAllDataSearchResponse response = client.async()
            .hazardTargetedAssaysScAllData()
            .searchScAllDataByAeid(SearchScAllDataByAeidRequest.builder().aeid(1L).build())
            .join();
    // TODO: Handle 'response' of type ScAllDataSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchScAllDataByAeidException) {
        SearchScAllDataByAeidException cause = (SearchScAllDataByAeidException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ScAllDataSearchResponse, SearchScAllDataByAeidError> result = client.async()
        .hazardTargetedAssaysScAllData()
        .searchScAllDataByAeidAsResult(SearchScAllDataByAeidRequest.builder().aeid(1L).build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchScAllDataByAeidException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScAllDataByAeidError.kt)</code> holding <code>[SearchScAllDataByAeidError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScAllDataByAeidError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[ScAllDataSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ScAllDataSearchResponse.kt), [SearchScAllDataByAeidError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScAllDataByAeidError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;ScAllDataSearchResponse&gt; searchScAllDataByCichemId(SearchScAllDataByCichemIdRequest request)</code></summary>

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
    ScAllDataSearchResponse response = client.async()
            .hazardTargetedAssaysScAllData()
            .searchScAllDataByCichemId(SearchScAllDataByCichemIdRequest.builder()
                    .cichemId("some example string")
                    .build())
            .join();
    // TODO: Handle 'response' of type ScAllDataSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchScAllDataByCichemIdException) {
        SearchScAllDataByCichemIdException cause =
                (SearchScAllDataByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ScAllDataSearchResponse, SearchScAllDataByCichemIdError> result = client.async()
        .hazardTargetedAssaysScAllData()
        .searchScAllDataByCichemIdAsResult(SearchScAllDataByCichemIdRequest.builder()
                .cichemId("some example string")
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchScAllDataByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScAllDataByCichemIdError.kt)</code> holding <code>[SearchScAllDataByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScAllDataByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[ScAllDataSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ScAllDataSearchResponse.kt), [SearchScAllDataByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScAllDataByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncHazardTargetedAssaysScBioactivitySummary

> Source: [AsyncHazardTargetedAssaysScBioactivitySummary](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncHazardTargetedAssaysScBioactivitySummary.kt)

<details>
<summary><code>CompletableFuture&lt;ScBioactivitySummarySearchResponse&gt; searchScBioactivitySummaryByCichemId(SearchScBioactivitySummaryByCichemIdRequest request)</code></summary>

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
    ScBioactivitySummarySearchResponse response = client.async()
            .hazardTargetedAssaysScBioactivitySummary()
            .searchScBioactivitySummaryByCichemId(
                    SearchScBioactivitySummaryByCichemIdRequest.builder()
                            .cichemId("some example string")
                            .build())
            .join();
    // TODO: Handle 'response' of type ScBioactivitySummarySearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchScBioactivitySummaryByCichemIdException) {
        SearchScBioactivitySummaryByCichemIdException cause =
                (SearchScBioactivitySummaryByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ScBioactivitySummarySearchResponse, SearchScBioactivitySummaryByCichemIdError> result =
        client.async()
                .hazardTargetedAssaysScBioactivitySummary()
                .searchScBioactivitySummaryByCichemIdAsResult(
                        SearchScBioactivitySummaryByCichemIdRequest.builder()
                                .cichemId("some example string")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchScBioactivitySummaryByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScBioactivitySummaryByCichemIdError.kt)</code> holding <code>[SearchScBioactivitySummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScBioactivitySummaryByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[ScBioactivitySummarySearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ScBioactivitySummarySearchResponse.kt), [SearchScBioactivitySummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScBioactivitySummaryByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncHazardTargetedAssaysScBioactivitySummaryByAssayList

> Source: [AsyncHazardTargetedAssaysScBioactivitySummaryByAssayList](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncHazardTargetedAssaysScBioactivitySummaryByAssayList.kt)

<details>
<summary><code>CompletableFuture&lt;ScBioactivitySummaryByAssayListSearchResponse&gt; searchScBioactivitySummaryByAssayListByAssayListId(SearchScBioactivitySummaryByAssayListByAssayListIdRequest request)</code></summary>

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
    ScBioactivitySummaryByAssayListSearchResponse response = client.async()
            .hazardTargetedAssaysScBioactivitySummaryByAssayList()
            .searchScBioactivitySummaryByAssayListByAssayListId(
                    SearchScBioactivitySummaryByAssayListByAssayListIdRequest.builder()
                            .assayListId(1)
                            .build())
            .join();
    // TODO: Handle 'response' of type ScBioactivitySummaryByAssayListSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchScBioactivitySummaryByAssayListByAssayListIdException) {
        SearchScBioactivitySummaryByAssayListByAssayListIdException cause =
                (SearchScBioactivitySummaryByAssayListByAssayListIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ScBioactivitySummaryByAssayListSearchResponse, SearchScBioactivitySummaryByAssayListByAssayListIdError> result =
        client.async()
                .hazardTargetedAssaysScBioactivitySummaryByAssayList()
                .searchScBioactivitySummaryByAssayListByAssayListIdAsResult(
                        SearchScBioactivitySummaryByAssayListByAssayListIdRequest.builder()
                                .assayListId(1)
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchScBioactivitySummaryByAssayListByAssayListIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScBioactivitySummaryByAssayListByAssayListIdError.kt)</code> holding <code>[SearchScBioactivitySummaryByAssayListByAssayListIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScBioactivitySummaryByAssayListByAssayListIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[ScBioactivitySummaryByAssayListSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ScBioactivitySummaryByAssayListSearchResponse.kt), [SearchScBioactivitySummaryByAssayListByAssayListIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScBioactivitySummaryByAssayListByAssayListIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;ScBioactivitySummaryByAssayListSearchResponse&gt; searchScBioactivitySummaryByAssayListByAssayListName(SearchScBioactivitySummaryByAssayListByAssayListNameRequest request)</code></summary>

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
    ScBioactivitySummaryByAssayListSearchResponse response = client.async()
            .hazardTargetedAssaysScBioactivitySummaryByAssayList()
            .searchScBioactivitySummaryByAssayListByAssayListName(
                    SearchScBioactivitySummaryByAssayListByAssayListNameRequest.builder()
                            .assayListName("some example string")
                            .build())
            .join();
    // TODO: Handle 'response' of type ScBioactivitySummaryByAssayListSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchScBioactivitySummaryByAssayListByAssayListNameException) {
        SearchScBioactivitySummaryByAssayListByAssayListNameException cause =
                (SearchScBioactivitySummaryByAssayListByAssayListNameException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ScBioactivitySummaryByAssayListSearchResponse, SearchScBioactivitySummaryByAssayListByAssayListNameError> result =
        client.async()
                .hazardTargetedAssaysScBioactivitySummaryByAssayList()
                .searchScBioactivitySummaryByAssayListByAssayListNameAsResult(
                        SearchScBioactivitySummaryByAssayListByAssayListNameRequest.builder()
                                .assayListName("some example string")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchScBioactivitySummaryByAssayListByAssayListNameException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScBioactivitySummaryByAssayListByAssayListNameError.kt)</code> holding <code>[SearchScBioactivitySummaryByAssayListByAssayListNameError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScBioactivitySummaryByAssayListByAssayListNameError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[ScBioactivitySummaryByAssayListSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ScBioactivitySummaryByAssayListSearchResponse.kt), [SearchScBioactivitySummaryByAssayListByAssayListNameError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScBioactivitySummaryByAssayListByAssayListNameError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;ScBioactivitySummaryByAssayListSearchResponse&gt; searchScBioactivitySummaryByAssayListByCichemId(SearchScBioactivitySummaryByAssayListByCichemIdRequest request)</code></summary>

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
    ScBioactivitySummaryByAssayListSearchResponse response = client.async()
            .hazardTargetedAssaysScBioactivitySummaryByAssayList()
            .searchScBioactivitySummaryByAssayListByCichemId(
                    SearchScBioactivitySummaryByAssayListByCichemIdRequest.builder()
                            .cichemId("some example string")
                            .build())
            .join();
    // TODO: Handle 'response' of type ScBioactivitySummaryByAssayListSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchScBioactivitySummaryByAssayListByCichemIdException) {
        SearchScBioactivitySummaryByAssayListByCichemIdException cause =
                (SearchScBioactivitySummaryByAssayListByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ScBioactivitySummaryByAssayListSearchResponse, SearchScBioactivitySummaryByAssayListByCichemIdError> result =
        client.async()
                .hazardTargetedAssaysScBioactivitySummaryByAssayList()
                .searchScBioactivitySummaryByAssayListByCichemIdAsResult(
                        SearchScBioactivitySummaryByAssayListByCichemIdRequest.builder()
                                .cichemId("some example string")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchScBioactivitySummaryByAssayListByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScBioactivitySummaryByAssayListByCichemIdError.kt)</code> holding <code>[SearchScBioactivitySummaryByAssayListByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScBioactivitySummaryByAssayListByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[ScBioactivitySummaryByAssayListSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ScBioactivitySummaryByAssayListSearchResponse.kt), [SearchScBioactivitySummaryByAssayListByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScBioactivitySummaryByAssayListByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncHazardTargetedAssaysScRepresentativeSample

> Source: [AsyncHazardTargetedAssaysScRepresentativeSample](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncHazardTargetedAssaysScRepresentativeSample.kt)

<details>
<summary><code>CompletableFuture&lt;ScRepresentativeSampleSearchResponse&gt; searchScRepresentativeSampleByAeid(SearchScRepresentativeSampleByAeidRequest request)</code></summary>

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
    ScRepresentativeSampleSearchResponse response = client.async()
            .hazardTargetedAssaysScRepresentativeSample()
            .searchScRepresentativeSampleByAeid(SearchScRepresentativeSampleByAeidRequest.builder()
                    .aeid(1L)
                    .build())
            .join();
    // TODO: Handle 'response' of type ScRepresentativeSampleSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchScRepresentativeSampleByAeidException) {
        SearchScRepresentativeSampleByAeidException cause =
                (SearchScRepresentativeSampleByAeidException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ScRepresentativeSampleSearchResponse, SearchScRepresentativeSampleByAeidError> result =
        client.async()
                .hazardTargetedAssaysScRepresentativeSample()
                .searchScRepresentativeSampleByAeidAsResult(
                        SearchScRepresentativeSampleByAeidRequest.builder().aeid(1L).build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchScRepresentativeSampleByAeidException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScRepresentativeSampleByAeidError.kt)</code> holding <code>[SearchScRepresentativeSampleByAeidError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScRepresentativeSampleByAeidError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[ScRepresentativeSampleSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ScRepresentativeSampleSearchResponse.kt), [SearchScRepresentativeSampleByAeidError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScRepresentativeSampleByAeidError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;ScRepresentativeSampleSearchResponse&gt; searchScRepresentativeSampleByCichemId(SearchScRepresentativeSampleByCichemIdRequest request)</code></summary>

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
    ScRepresentativeSampleSearchResponse response = client.async()
            .hazardTargetedAssaysScRepresentativeSample()
            .searchScRepresentativeSampleByCichemId(
                    SearchScRepresentativeSampleByCichemIdRequest.builder()
                            .cichemId("some example string")
                            .build())
            .join();
    // TODO: Handle 'response' of type ScRepresentativeSampleSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchScRepresentativeSampleByCichemIdException) {
        SearchScRepresentativeSampleByCichemIdException cause =
                (SearchScRepresentativeSampleByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ScRepresentativeSampleSearchResponse, SearchScRepresentativeSampleByCichemIdError> result =
        client.async()
                .hazardTargetedAssaysScRepresentativeSample()
                .searchScRepresentativeSampleByCichemIdAsResult(
                        SearchScRepresentativeSampleByCichemIdRequest.builder()
                                .cichemId("some example string")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchScRepresentativeSampleByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScRepresentativeSampleByCichemIdError.kt)</code> holding <code>[SearchScRepresentativeSampleByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScRepresentativeSampleByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;[ScRepresentativeSampleSearchResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/ScRepresentativeSampleSearchResponse.kt), [SearchScRepresentativeSampleByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/SearchScRepresentativeSampleByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncHazardModelsExecutiveSummary

> Source: [AsyncHazardModelsExecutiveSummary](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncHazardModelsExecutiveSummary.kt)

<details>
<summary><code>CompletableFuture&lt;List&lt;HazardModelsExecSummaryResponse&gt;&gt; getByCichemId2(GetByCichemId2Request request)</code></summary>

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
    List<HazardModelsExecSummaryResponse> response = client.async()
            .hazardModelsExecutiveSummary()
            .getByCichemId2(GetByCichemId2Request.builder().cichemId("CICHEM000249409").build())
            .join();
    // TODO: Handle 'response' of type List<HazardModelsExecSummaryResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof GetByCichemId2Exception) {
        GetByCichemId2Exception cause = (GetByCichemId2Exception) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<HazardModelsExecSummaryResponse>, GetByCichemId2Error> result = client.async()
        .hazardModelsExecutiveSummary()
        .getByCichemId2AsResult(GetByCichemId2Request.builder().cichemId("CICHEM000249409").build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[GetByCichemId2Exception](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByCichemId2Error.kt)</code> holding <code>[GetByCichemId2Error](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByCichemId2Error.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[HazardModelsExecSummaryResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/HazardModelsExecSummaryResponse.kt)&gt;, [GetByCichemId2Error](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByCichemId2Error.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncHelpContent

> Source: [AsyncHelpContent](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncHelpContent.kt)

<details>
<summary><code>CompletableFuture&lt;List&lt;HelpContentResponse&gt;&gt; getAllHelpContent()</code></summary>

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
    List<HelpContentResponse> response = client.async().helpContent().getAllHelpContent().join();
    // TODO: Handle 'response' of type List<HelpContentResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof GetAllHelpContentException) {
        GetAllHelpContentException cause = (GetAllHelpContentException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<HelpContentResponse>, GetAllHelpContentError> result = client.async()
        .helpContent()
        .getAllHelpContentAsResult()
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[GetAllHelpContentException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetAllHelpContentError.kt)</code> holding <code>[GetAllHelpContentError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetAllHelpContentError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[HelpContentResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/HelpContentResponse.kt)&gt;, [GetAllHelpContentError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetAllHelpContentError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncHttk

> Source: [AsyncHttk](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncHttk.kt)

<details>
<summary><code>CompletableFuture&lt;List&lt;HttkFullResponse&gt;&gt; batchSearchByCichemIds3(BatchSearchByCichemIds3Request request)</code></summary>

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
    List<HttkFullResponse> response = client.async()
            .httk()
            .batchSearchByCichemIds3(BatchSearchByCichemIds3Request.builder()
                    .body(HttkBatchRequest.builder()
                            .cichemIds(Arrays.asList("CICHEM000255695", "CICHEM000201822"))
                            .build())
                    .build())
            .join();
    // TODO: Handle 'response' of type List<HttkFullResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof BatchSearchByCichemIds3Exception) {
        BatchSearchByCichemIds3Exception cause = (BatchSearchByCichemIds3Exception) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<HttkFullResponse>, BatchSearchByCichemIds3Error> result = client.async()
        .httk()
        .batchSearchByCichemIds3AsResult(BatchSearchByCichemIds3Request.builder()
                .body(HttkBatchRequest.builder()
                        .cichemIds(Arrays.asList("CICHEM000255695", "CICHEM000201822"))
                        .build())
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[BatchSearchByCichemIds3Exception](src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchSearchByCichemIds3Error.kt)</code> holding <code>[BatchSearchByCichemIds3Error](src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchSearchByCichemIds3Error.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[HttkFullResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/HttkFullResponse.kt)&gt;, [BatchSearchByCichemIds3Error](src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchSearchByCichemIds3Error.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;HttkFullResponse&gt;&gt; getByCichemId9(GetByCichemId9Request request)</code></summary>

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
    List<HttkFullResponse> response = client.async()
            .httk()
            .getByCichemId9(GetByCichemId9Request.builder().cichemId("CICHEM000255695").build())
            .join();
    // TODO: Handle 'response' of type List<HttkFullResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof GetByCichemId9Exception) {
        GetByCichemId9Exception cause = (GetByCichemId9Exception) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<HttkFullResponse>, GetByCichemId9Error> result = client.async()
        .httk()
        .getByCichemId9AsResult(GetByCichemId9Request.builder().cichemId("CICHEM000255695").build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[GetByCichemId9Exception](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByCichemId9Error.kt)</code> holding <code>[GetByCichemId9Error](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByCichemId9Error.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[HttkFullResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/HttkFullResponse.kt)&gt;, [GetByCichemId9Error](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByCichemId9Error.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncIdentifierTypes

> Source: [AsyncIdentifierTypes](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncIdentifierTypes.kt)

<details>
<summary><code>CompletableFuture&lt;List&lt;IdentifierTypeResponse&gt;&gt; getAll1()</code></summary>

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
    List<IdentifierTypeResponse> response = client.async().identifierTypes().getAll1().join();
    // TODO: Handle 'response' of type List<IdentifierTypeResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof RawErrorException) {
        RawErrorException cause = (RawErrorException) e.getCause();
        RawError error = cause.getError();
        // TODO: Handle 'error' of type RawError
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<IdentifierTypeResponse>, RawError> result = client.async()
        .identifierTypes()
        .getAll1AsResult()
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[RawErrorException](src/main/kotlin/com/chemicalinsightsapisciapi/core/exceptions/RawErrorException.kt)</code> holding <code>[RawError](src/main/kotlin/com/chemicalinsightsapisciapi/core/errorresponse/RawError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[IdentifierTypeResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/IdentifierTypeResponse.kt)&gt;, [RawError](src/main/kotlin/com/chemicalinsightsapisciapi/core/errorresponse/RawError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncInvitrotk

> Source: [AsyncInvitrotk](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncInvitrotk.kt)

<details>
<summary><code>CompletableFuture&lt;List&lt;InvitrotkFullResponse&gt;&gt; batchSearchByCichemIds2(BatchSearchByCichemIds2Request request)</code></summary>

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
    List<InvitrotkFullResponse> response = client.async()
            .invitrotk()
            .batchSearchByCichemIds2(BatchSearchByCichemIds2Request.builder()
                    .body(InvitrotkBatchRequest.builder()
                            .cichemIds(Arrays.asList("CICHEM000255695", "CICHEM000201822"))
                            .build())
                    .build())
            .join();
    // TODO: Handle 'response' of type List<InvitrotkFullResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof BatchSearchByCichemIds2Exception) {
        BatchSearchByCichemIds2Exception cause = (BatchSearchByCichemIds2Exception) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<InvitrotkFullResponse>, BatchSearchByCichemIds2Error> result = client.async()
        .invitrotk()
        .batchSearchByCichemIds2AsResult(BatchSearchByCichemIds2Request.builder()
                .body(InvitrotkBatchRequest.builder()
                        .cichemIds(Arrays.asList("CICHEM000255695", "CICHEM000201822"))
                        .build())
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[BatchSearchByCichemIds2Exception](src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchSearchByCichemIds2Error.kt)</code> holding <code>[BatchSearchByCichemIds2Error](src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchSearchByCichemIds2Error.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[InvitrotkFullResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/InvitrotkFullResponse.kt)&gt;, [BatchSearchByCichemIds2Error](src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchSearchByCichemIds2Error.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;InvitrotkFullResponse&gt;&gt; getByCichemId8(GetByCichemId8Request request)</code></summary>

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
    List<InvitrotkFullResponse> response = client.async()
            .invitrotk()
            .getByCichemId8(GetByCichemId8Request.builder().cichemId("CICHEM000255695").build())
            .join();
    // TODO: Handle 'response' of type List<InvitrotkFullResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof GetByCichemId8Exception) {
        GetByCichemId8Exception cause = (GetByCichemId8Exception) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<InvitrotkFullResponse>, GetByCichemId8Error> result = client.async()
        .invitrotk()
        .getByCichemId8AsResult(GetByCichemId8Request.builder().cichemId("CICHEM000255695").build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[GetByCichemId8Exception](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByCichemId8Error.kt)</code> holding <code>[GetByCichemId8Error](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByCichemId8Error.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[InvitrotkFullResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/InvitrotkFullResponse.kt)&gt;, [GetByCichemId8Error](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByCichemId8Error.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncInvivo

> Source: [AsyncInvivo](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncInvivo.kt)

<details>
<summary><code>CompletableFuture&lt;List&lt;InvivoFullResponse&gt;&gt; batchSearchByCichemIds1(BatchSearchByCichemIds1Request request)</code></summary>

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
    List<InvivoFullResponse> response = client.async()
            .invivo()
            .batchSearchByCichemIds1(BatchSearchByCichemIds1Request.builder()
                    .body(InvivoBatchRequest.builder()
                            .cichemIds(Arrays.asList("CICHEM000255695", "CICHEM000201822"))
                            .build())
                    .build())
            .join();
    // TODO: Handle 'response' of type List<InvivoFullResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof BatchSearchByCichemIds1Exception) {
        BatchSearchByCichemIds1Exception cause = (BatchSearchByCichemIds1Exception) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<InvivoFullResponse>, BatchSearchByCichemIds1Error> result = client.async()
        .invivo()
        .batchSearchByCichemIds1AsResult(BatchSearchByCichemIds1Request.builder()
                .body(InvivoBatchRequest.builder()
                        .cichemIds(Arrays.asList("CICHEM000255695", "CICHEM000201822"))
                        .build())
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[BatchSearchByCichemIds1Exception](src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchSearchByCichemIds1Error.kt)</code> holding <code>[BatchSearchByCichemIds1Error](src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchSearchByCichemIds1Error.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[InvivoFullResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/InvivoFullResponse.kt)&gt;, [BatchSearchByCichemIds1Error](src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchSearchByCichemIds1Error.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;InvivoFullResponse&gt;&gt; getByCichemId7(GetByCichemId7Request request)</code></summary>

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
    List<InvivoFullResponse> response = client.async()
            .invivo()
            .getByCichemId7(GetByCichemId7Request.builder().cichemId("CICHEM000255695").build())
            .join();
    // TODO: Handle 'response' of type List<InvivoFullResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof GetByCichemId7Exception) {
        GetByCichemId7Exception cause = (GetByCichemId7Exception) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<InvivoFullResponse>, GetByCichemId7Error> result = client.async()
        .invivo()
        .getByCichemId7AsResult(GetByCichemId7Request.builder().cichemId("CICHEM000255695").build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[GetByCichemId7Exception](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByCichemId7Error.kt)</code> holding <code>[GetByCichemId7Error](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByCichemId7Error.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[InvivoFullResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/InvivoFullResponse.kt)&gt;, [GetByCichemId7Error](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByCichemId7Error.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncIvive

> Source: [AsyncIvive](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncIvive.kt)

<details>
<summary><code>CompletableFuture&lt;List&lt;IviveFullResponse&gt;&gt; batchSearchByCichemIds(BatchSearchByCichemIdsRequest request)</code></summary>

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
    List<IviveFullResponse> response = client.async()
            .ivive()
            .batchSearchByCichemIds(BatchSearchByCichemIdsRequest.builder()
                    .body(IviveBatchRequest.builder()
                            .cichemIds(Arrays.asList("CICHEM000255695", "CICHEM000201822"))
                            .build())
                    .build())
            .join();
    // TODO: Handle 'response' of type List<IviveFullResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof BatchSearchByCichemIdsException) {
        BatchSearchByCichemIdsException cause = (BatchSearchByCichemIdsException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<IviveFullResponse>, BatchSearchByCichemIdsError> result = client.async()
        .ivive()
        .batchSearchByCichemIdsAsResult(BatchSearchByCichemIdsRequest.builder()
                .body(IviveBatchRequest.builder()
                        .cichemIds(Arrays.asList("CICHEM000255695", "CICHEM000201822"))
                        .build())
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[BatchSearchByCichemIdsException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchSearchByCichemIdsError.kt)</code> holding <code>[BatchSearchByCichemIdsError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchSearchByCichemIdsError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[IviveFullResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/IviveFullResponse.kt)&gt;, [BatchSearchByCichemIdsError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchSearchByCichemIdsError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;IviveFullResponse&gt;&gt; getByCichemId6(GetByCichemId6Request request)</code></summary>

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
    List<IviveFullResponse> response = client.async()
            .ivive()
            .getByCichemId6(GetByCichemId6Request.builder().cichemId("CICHEM000255695").build())
            .join();
    // TODO: Handle 'response' of type List<IviveFullResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof GetByCichemId6Exception) {
        GetByCichemId6Exception cause = (GetByCichemId6Exception) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<IviveFullResponse>, GetByCichemId6Error> result = client.async()
        .ivive()
        .getByCichemId6AsResult(GetByCichemId6Request.builder().cichemId("CICHEM000255695").build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[GetByCichemId6Exception](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByCichemId6Error.kt)</code> holding <code>[GetByCichemId6Error](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByCichemId6Error.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[IviveFullResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/IviveFullResponse.kt)&gt;, [GetByCichemId6Error](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByCichemId6Error.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncLinkSpecs

> Source: [AsyncLinkSpecs](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncLinkSpecs.kt)

<details>
<summary><code>CompletableFuture&lt;List&lt;LinkSpecResponse&gt;&gt; getAllLinkSpecs()</code></summary>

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
    List<LinkSpecResponse> response = client.async().linkSpecs().getAllLinkSpecs().join();
    // TODO: Handle 'response' of type List<LinkSpecResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof GetAllLinkSpecsException) {
        GetAllLinkSpecsException cause = (GetAllLinkSpecsException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<LinkSpecResponse>, GetAllLinkSpecsError> result = client.async()
        .linkSpecs()
        .getAllLinkSpecsAsResult()
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[GetAllLinkSpecsException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetAllLinkSpecsError.kt)</code> holding <code>[GetAllLinkSpecsError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetAllLinkSpecsError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[LinkSpecResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/LinkSpecResponse.kt)&gt;, [GetAllLinkSpecsError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetAllLinkSpecsError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncPredictedEmission

> Source: [AsyncPredictedEmission](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncPredictedEmission.kt)

<details>
<summary><code>CompletableFuture&lt;List&lt;String&gt;&gt; batchPredictedEmissionByCichemId(BatchPredictedEmissionByCichemIdRequest request)</code></summary>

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
    List<String> response = client.async()
            .predictedEmission()
            .batchPredictedEmissionByCichemId(BatchPredictedEmissionByCichemIdRequest.builder()
                    .body(EmissionCichemIdBatchRequest.builder()
                            .cichemIds(Arrays.asList("DTXCID...", "DTXCID..."))
                            .projection(EmissionBatchProjectionEmissionCichemIdBatchRequest.SUMMARY)
                            .build())
                    .build())
            .join();
    // TODO: Handle 'response' of type List<String>
} catch (CompletionException e) {
    if (e.getCause() instanceof BatchPredictedEmissionByCichemIdException) {
        BatchPredictedEmissionByCichemIdException cause =
                (BatchPredictedEmissionByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<String>, BatchPredictedEmissionByCichemIdError> result = client.async()
        .predictedEmission()
        .batchPredictedEmissionByCichemIdAsResult(BatchPredictedEmissionByCichemIdRequest.builder()
                .body(EmissionCichemIdBatchRequest.builder()
                        .cichemIds(Arrays.asList("DTXCID...", "DTXCID..."))
                        .projection(EmissionBatchProjectionEmissionCichemIdBatchRequest.SUMMARY)
                        .build())
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[BatchPredictedEmissionByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchPredictedEmissionByCichemIdError.kt)</code> holding <code>[BatchPredictedEmissionByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchPredictedEmissionByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;String&gt;, [BatchPredictedEmissionByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchPredictedEmissionByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;String&gt;&gt; getPredictedEmissionByCichemId(GetPredictedEmissionByCichemIdRequest request)</code></summary>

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
    List<String> response = client.async()
            .predictedEmission()
            .getPredictedEmissionByCichemId(GetPredictedEmissionByCichemIdRequest.builder()
                    .cichemId("DTXCID...")
                    .projection(EmissionProjection.SUMMARY)
                    .build())
            .join();
    // TODO: Handle 'response' of type List<String>
} catch (CompletionException e) {
    if (e.getCause() instanceof GetPredictedEmissionByCichemIdException) {
        GetPredictedEmissionByCichemIdException cause =
                (GetPredictedEmissionByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<String>, GetPredictedEmissionByCichemIdError> result = client.async()
        .predictedEmission()
        .getPredictedEmissionByCichemIdAsResult(GetPredictedEmissionByCichemIdRequest.builder()
                .cichemId("DTXCID...")
                .projection(EmissionProjection.SUMMARY)
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[GetPredictedEmissionByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetPredictedEmissionByCichemIdError.kt)</code> holding <code>[GetPredictedEmissionByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetPredictedEmissionByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;String&gt;, [GetPredictedEmissionByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetPredictedEmissionByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncProductionUse

> Source: [AsyncProductionUse](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncProductionUse.kt)

<details>
<summary><code>CompletableFuture&lt;List&lt;String&gt;&gt; batchProductionUseByCichemId(BatchProductionUseByCichemIdRequest request)</code></summary>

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
    List<String> response = client.async()
            .productionUse()
            .batchProductionUseByCichemId(BatchProductionUseByCichemIdRequest.builder()
                    .body(EmissionCichemIdBatchRequest.builder()
                            .cichemIds(Arrays.asList("DTXCID...", "DTXCID..."))
                            .projection(EmissionBatchProjectionEmissionCichemIdBatchRequest.SUMMARY)
                            .build())
                    .build())
            .join();
    // TODO: Handle 'response' of type List<String>
} catch (CompletionException e) {
    if (e.getCause() instanceof BatchProductionUseByCichemIdException) {
        BatchProductionUseByCichemIdException cause =
                (BatchProductionUseByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<String>, BatchProductionUseByCichemIdError> result = client.async()
        .productionUse()
        .batchProductionUseByCichemIdAsResult(BatchProductionUseByCichemIdRequest.builder()
                .body(EmissionCichemIdBatchRequest.builder()
                        .cichemIds(Arrays.asList("DTXCID...", "DTXCID..."))
                        .projection(EmissionBatchProjectionEmissionCichemIdBatchRequest.SUMMARY)
                        .build())
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[BatchProductionUseByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchProductionUseByCichemIdError.kt)</code> holding <code>[BatchProductionUseByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchProductionUseByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;String&gt;, [BatchProductionUseByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/BatchProductionUseByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;String&gt;&gt; getProductionUseByCichemId(GetProductionUseByCichemIdRequest request)</code></summary>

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
    List<String> response = client.async()
            .productionUse()
            .getProductionUseByCichemId(GetProductionUseByCichemIdRequest.builder()
                    .cichemId("DTXCID...")
                    .projection(ProductionUseProjection.SUMMARY)
                    .build())
            .join();
    // TODO: Handle 'response' of type List<String>
} catch (CompletionException e) {
    if (e.getCause() instanceof GetProductionUseByCichemIdException) {
        GetProductionUseByCichemIdException cause =
                (GetProductionUseByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<String>, GetProductionUseByCichemIdError> result = client.async()
        .productionUse()
        .getProductionUseByCichemIdAsResult(GetProductionUseByCichemIdRequest.builder()
                .cichemId("DTXCID...")
                .projection(ProductionUseProjection.SUMMARY)
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[GetProductionUseByCichemIdException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetProductionUseByCichemIdError.kt)</code> holding <code>[GetProductionUseByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetProductionUseByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;String&gt;, [GetProductionUseByCichemIdError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetProductionUseByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncQcLevels

> Source: [AsyncQcLevels](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncQcLevels.kt)

<details>
<summary><code>CompletableFuture&lt;List&lt;QcLevelResponse&gt;&gt; getAll()</code></summary>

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
    List<QcLevelResponse> response = client.async().qcLevels().getAll().join();
    // TODO: Handle 'response' of type List<QcLevelResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof RawErrorException) {
        RawErrorException cause = (RawErrorException) e.getCause();
        RawError error = cause.getError();
        // TODO: Handle 'error' of type RawError
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<QcLevelResponse>, RawError> result = client.async()
        .qcLevels()
        .getAllAsResult()
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[RawErrorException](src/main/kotlin/com/chemicalinsightsapisciapi/core/exceptions/RawErrorException.kt)</code> holding <code>[RawError](src/main/kotlin/com/chemicalinsightsapisciapi/core/errorresponse/RawError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[QcLevelResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/QcLevelResponse.kt)&gt;, [RawError](src/main/kotlin/com/chemicalinsightsapisciapi/core/errorresponse/RawError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncTk

> Source: [AsyncTk](src/main/kotlin/com/chemicalinsightsapisciapi/api/async/AsyncTk.kt)

<details>
<summary><code>CompletableFuture&lt;List&lt;TkExecSummaryResponse&gt;&gt; getByCichemId5(GetByCichemId5Request request)</code></summary>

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
    List<TkExecSummaryResponse> response = client.async()
            .tk()
            .getByCichemId5(GetByCichemId5Request.builder().cichemId("CICHEM000255273").build())
            .join();
    // TODO: Handle 'response' of type List<TkExecSummaryResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof GetByCichemId5Exception) {
        GetByCichemId5Exception cause = (GetByCichemId5Exception) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<TkExecSummaryResponse>, GetByCichemId5Error> result = client.async()
        .tk()
        .getByCichemId5AsResult(GetByCichemId5Request.builder().cichemId("CICHEM000255273").build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[GetByCichemId5Exception](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByCichemId5Error.kt)</code> holding <code>[GetByCichemId5Error](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByCichemId5Error.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[TkExecSummaryResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/TkExecSummaryResponse.kt)&gt;, [GetByCichemId5Error](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetByCichemId5Error.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;HttkMetricsResponse&gt;&gt; getMetrics()</code></summary>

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
    List<HttkMetricsResponse> response = client.async().tk().getMetrics().join();
    // TODO: Handle 'response' of type List<HttkMetricsResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof GetMetricsException) {
        GetMetricsException cause = (GetMetricsException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<HttkMetricsResponse>, GetMetricsError> result = client.async()
        .tk()
        .getMetricsAsResult()
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[GetMetricsException](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetMetricsError.kt)</code> holding <code>[GetMetricsError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetMetricsError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt)&lt;List&lt;[HttkMetricsResponse](src/main/kotlin/com/chemicalinsightsapisciapi/models/HttkMetricsResponse.kt)&gt;, [GetMetricsError](src/main/kotlin/com/chemicalinsightsapisciapi/errors/GetMetricsError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

