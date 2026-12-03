<!-- Generated file — do not edit; regenerated with the SDK. -->

# SDK map — Chemical Insights APIs - CI-API (Java)

> A generated table of contents for this SDK. Consult this map and its sub-pages to learn signatures, error types, and server/auth wiring **by lookup**. Model shapes and enum values are *not* duplicated here — the map names the file declaring each type; read the shape there. The compiler is the backstop: a wrong name fails to build.

|  |  |
| --- | --- |
| SDK display name | Chemical Insights APIs - CI-API |
| Root package | `com.chemicalinsightsapisciapi` |
| Maven coordinates | `com.chemicalinsightsapisciapi:chemical-insights-apis-ci-api-sdk:1.0.0` — not published; install it with `sh gradlew publishToMavenLocal` ([README → Installation](README.md#installation)) |
| Java | 8 and later — the SDK is Kotlin compiled for Java 8, with a Java-facing API |
| Generator | APIMatic |

Staleness check: the version in the Maven coordinates is the API spec version, and it changes when the SDK is regenerated from a new spec. If a lookup here fails to compile, trust the compiler and re-read the source file named in the row.

All `Source` paths on this map and its sub-pages are relative to the **SDK root** — the directory holding this file — never to the page that carries them; the build file is `build.gradle.kts`. Open them as-is from the SDK root, from any page; if the SDK sits under a subdirectory of a larger repo, prefix that subdirectory. Each is a Kotlin file; the signatures on these pages are what Java code sees.

---

## Getting a client

```java
ChemicalInsightsApIsCiApiClient client = ChemicalInsightsApIsCiApiClient.builder().build();
```

Every operation is a method on the client, or on a group the client returns (`client.{group}()`). Source: `src/main/kotlin/com/chemicalinsightsapisciapi/ChemicalInsightsApIsCiApiClient.kt`. The client is built only through `ChemicalInsightsApIsCiApiClient.builder()` and is `AutoCloseable`: build one, share it across threads, and close it when the application stops.

Builder setters — each returns the builder, and `build()` ends the chain:

| Setter | Parameter type |
| --- | --- |
| `serverConfiguration` | `ServerConfiguration` |
| `httpClient` | `HttpClient` |
| `httpClient` | `okhttp3.OkHttpClient` |
| `clock` | `Clock` |
| `retry` | `RetryConfiguration` |
| `idleTimeout` | `Duration` |

`client.async()` returns `ChemicalInsightsApIsCiApiAsyncClient` (`src/main/kotlin/com/chemicalinsightsapisciapi/ChemicalInsightsApIsCiApiAsyncClient.kt`): the same groups and operations, each returning a `CompletableFuture`. `join()` throws `CompletionException`, whose cause is the exception the synchronous method throws.

`retry(RetryConfiguration)` sets the retries and the per-attempt timeout. `RetryConfiguration.builder()` setters (package `com.chemicalinsightsapisciapi.core.retry`; source: `src/main/kotlin/com/chemicalinsightsapisciapi/core/retry/RetryConfiguration.kt`; every setter has a default, so set only what you change, and `RetryConfiguration.disabled()` turns retries off):

| Setter | Parameter type | Default |
| --- | --- | --- |
| `statusCodesToRetry` | `Collection<Integer>` | 408, 429, 500, 502, 503, 504 |
| `httpMethodsToRetry` | `Collection<HttpMethod>` | `GET`, `HEAD`, `PUT`, `OPTIONS` |
| `maxRetries` | `int` | 3 |
| `delay` | `Duration` | 1 s |
| `timeout` | `Duration` | 100 s |
| `backoffFactor` | `double` | 2 |
| `useExponentialBackoff` | `boolean` | `true` |
| `maxJitter` | `Duration` | 500 ms |

`HttpMethod` is in package `com.chemicalinsightsapisciapi.core.http` (`src/main/kotlin/com/chemicalinsightsapisciapi/core/http/HttpMethod.kt`).

[README → Retries and Timeouts](README.md#retries-and-timeouts) says what is retried and how the timeouts apply.

---

## Error-handling model (read once — applies to every operation)

Every operation has two forms. The method named after the operation **throws** on an error status; its `…AsResult` twin returns `ApiResult<T, E>` holding the response or the error, and never throws for an error status. The thrown exception's `getError()` and the result's `getError()` hold the same error, of one of two kinds:

- **Case A — typed error.** The operation throws its own `{Operation}Exception`, declared in the file of its `{Operation}Error` class (`src/main/kotlin/com/chemicalinsightsapisciapi/errors/`). `getError()` returns that class: one `Optional` accessor per error shape the operation declares, each present only for its statuses, plus `rawError()` for a status the operation does not declare. The operation blocks name the accessors and the statuses each maps to.
- **Case B — raw error.** The operation throws `RawErrorException`, whose `getError()` returns `RawError`: the status code and the raw body.

Both derive from `ApiErrorException`, so one `catch` of it takes an error status from any operation. It is one leaf of the `SdkException` family: a request that produced no usable response surfaces as `SdkConnectionException` or `SdkTimeoutException`, a body that does not match its declared type as `ResponseDeserializationException`, and a required credential that is not configured, or one that could not be applied, as `AuthException`. Every one is unchecked and names the failed call. The full table is in [README → Error Handling](README.md#error-handling).

Core types — public members as Java sees them:

| Type | Public members | Source |
| --- | --- | --- |
| `ApiResult<T, E>` | `boolean isSuccess()` · `boolean isFailure()` · `Optional<T> getResponse()` · `Optional<E> getError()` · `int getStatusCode()` · `Map<String, List<String>> getHeaders()` · `T responseOrThrow()` | `src/main/kotlin/com/chemicalinsightsapisciapi/core/models/ApiResult.kt` |
| `RawErrorException` | `RawError getError()` · `int getStatusCode()` · `Map<String, List<String>> getHeaders()` | `src/main/kotlin/com/chemicalinsightsapisciapi/core/exceptions/RawErrorException.kt` |
| `RawError` | `int getStatusCode()` · `String string()` · `ByteBuffer bytes()` | `src/main/kotlin/com/chemicalinsightsapisciapi/core/errorresponse/RawError.kt` |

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

Of **91 operations**, **89 are Case A (typed)** and **2 are Case B (raw)**.

---

## Operations — by group (52 groups, 91 operations)

Each links to a sub-page with one block per operation: its HTTP verb and route, the Java signature, the request's builder setters, the `…AsResult` twin, and the error type with its typed accessors and the statuses each maps to — plus its server when the SDK declares several, and its credential when it needs one. Each operation also carries a **Type sources** table — every type it names, with the file that declares it — so resolving a request, response, or error payload to its source is a lookup, never a search. `RawError` and `ApiResult` are excluded there (their members and paths are above); an operation with no table names nothing but primitives.

**Each block states what is specific to its operation. Everything below holds for EVERY operation unless that operation's block says otherwise, so a block silent on one of these points is telling you the default here applies — take it and move on rather than opening the source to confirm it.**

| Applies to every operation | Stated where | A block departs from it only when |
| --- | --- | --- |
| **Two forms** — `op(…)` returns the response and throws on an error status; `opAsResult(…)` takes the same parameters and returns `ApiResult<T, E>` | this page, Error-handling model | never — every operation has both; the block's **Result** line spells the twin |
| **An async twin** — `client.async()` has the same groups and operations, each returning `CompletableFuture<T>` | here | never — each page names its async accessor and source |
| **No pagination** — every operation returns a single response | here | never — this SDK has no paginated operations |
| **Case B is always `RawErrorException` holding `RawError`** — members above | the `RawError` row above | never — a Case A block lists its own typed accessors |
| **2 servers** — each block names the server its operation calls in a **Server** bullet; base URLs per Servers & auth below | the operation's block | never — every block carries one |
| **Inputs are one request object** — an operation that takes input takes a single request object as its only parameter, built with its staged builder: the **builder** line lists the setters the builder asks for, in the order it asks for them, and the **optional** line the setters you may add before `build()` | the operation's block | never — it always holds |
| **No credentials** — an operation sends none | here | never — the spec declares no security schemes |

**The endpoint's behavioural prose lives on the method**, as the KDoc in the source file named at the top of its operations page, and as its description in [api-reference.md](api-reference.md). Blocks here give you the contract — names, types, shapes, errors. Where an operation's *semantics* decide what you must pass — a parameter whose value changes server-side behaviour, an ordering or exclusivity rule between fields — that is what the description settles; read it there rather than filling it in from memory.

| Group | Ops | Page |
| --- | --- | --- |
| `client.chemicalDetails()` | 1 | [map/operations/ChemicalDetails.md](map/operations/ChemicalDetails.md) |
| `client.chemicalImage()` | 1 | [map/operations/ChemicalImage.md](map/operations/ChemicalImage.md) |
| `client.chemicalProperties()` | 1 | [map/operations/ChemicalProperties.md](map/operations/ChemicalProperties.md) |
| `client.chemicalSearch()` | 1 | [map/operations/ChemicalSearch.md](map/operations/ChemicalSearch.md) |
| `client.collectionChemicals()` | 2 | [map/operations/CollectionChemicals.md](map/operations/CollectionChemicals.md) |
| `client.emission()` | 2 | [map/operations/Emission.md](map/operations/Emission.md) |
| `client.exposureCdrConsumerData()` | 2 | [map/operations/ExposureCdrConsumerData.md](map/operations/ExposureCdrConsumerData.md) |
| `client.exposureCdrConsumerSummary()` | 1 | [map/operations/ExposureCdrConsumerSummary.md](map/operations/ExposureCdrConsumerSummary.md) |
| `client.exposureCdrIndustrialData()` | 2 | [map/operations/ExposureCdrIndustrialData.md](map/operations/ExposureCdrIndustrialData.md) |
| `client.exposureCdrIndustrialSummary()` | 1 | [map/operations/ExposureCdrIndustrialSummary.md](map/operations/ExposureCdrIndustrialSummary.md) |
| `client.exposureCacheInfrastructure()` | 2 | [map/operations/ExposureCacheInfrastructure.md](map/operations/ExposureCacheInfrastructure.md) |
| `client.exposureExposureInferences()` | 2 | [map/operations/ExposureExposureInferences.md](map/operations/ExposureExposureInferences.md) |
| `client.exposureFunctionalUse()` | 4 | [map/operations/ExposureFunctionalUse.md](map/operations/ExposureFunctionalUse.md) |
| `client.exposureIntakeExposurePathways()` | 2 | [map/operations/ExposureIntakeExposurePathways.md](map/operations/ExposureIntakeExposurePathways.md) |
| `client.exposureIntakeSummary()` | 1 | [map/operations/ExposureIntakeSummary.md](map/operations/ExposureIntakeSummary.md) |
| `client.exposureListPresence()` | 2 | [map/operations/ExposureListPresence.md](map/operations/ExposureListPresence.md) |
| `client.exposureMedia()` | 2 | [map/operations/ExposureMedia.md](map/operations/ExposureMedia.md) |
| `client.exposureProductCategories()` | 2 | [map/operations/ExposureProductCategories.md](map/operations/ExposureProductCategories.md) |
| `client.exposureProductComposition()` | 2 | [map/operations/ExposureProductComposition.md](map/operations/ExposureProductComposition.md) |
| `client.exposureUseFunctionCategoryDefinitions()` | 1 | [map/operations/ExposureUseFunctionCategoryDefinitions.md](map/operations/ExposureUseFunctionCategoryDefinitions.md) |
| `client.exposureUseListPresenceKeywordDefinitions()` | 1 | [map/operations/ExposureUseListPresenceKeywordDefinitions.md](map/operations/ExposureUseListPresenceKeywordDefinitions.md) |
| `client.exposureUsePucDefinitions()` | 1 | [map/operations/ExposureUsePucDefinitions.md](map/operations/ExposureUsePucDefinitions.md) |
| `client.exposureUseCollections()` | 1 | [map/operations/ExposureUseCollections.md](map/operations/ExposureUseCollections.md) |
| `client.exposureUseSummary()` | 1 | [map/operations/ExposureUseSummary.md](map/operations/ExposureUseSummary.md) |
| `client.gridConfig()` | 3 | [map/operations/GridConfig.md](map/operations/GridConfig.md) |
| `client.htppCategorySummary()` | 2 | [map/operations/HtppCategorySummary.md](map/operations/HtppCategorySummary.md) |
| `client.hazardCarcinogenicClassification()` | 2 | [map/operations/HazardCarcinogenicClassification.md](map/operations/HazardCarcinogenicClassification.md) |
| `client.hazardSkinSensitization()` | 3 | [map/operations/HazardSkinSensitization.md](map/operations/HazardSkinSensitization.md) |
| `client.hazardTargetedAssaysAssayAnnotation()` | 5 | [map/operations/HazardTargetedAssaysAssayAnnotation.md](map/operations/HazardTargetedAssaysAssayAnnotation.md) |
| `client.hazardTargetedAssaysAssayLists()` | 2 | [map/operations/HazardTargetedAssaysAssayLists.md](map/operations/HazardTargetedAssaysAssayLists.md) |
| `client.hazardTargetedAssaysBioactivity()` | 1 | [map/operations/HazardTargetedAssaysBioactivity.md](map/operations/HazardTargetedAssaysBioactivity.md) |
| `client.hazardTargetedAssaysMcAllData()` | 2 | [map/operations/HazardTargetedAssaysMcAllData.md](map/operations/HazardTargetedAssaysMcAllData.md) |
| `client.hazardTargetedAssaysMcBioactivitySummary()` | 1 | [map/operations/HazardTargetedAssaysMcBioactivitySummary.md](map/operations/HazardTargetedAssaysMcBioactivitySummary.md) |
| `client.hazardTargetedAssaysMcBioactivitySummaryByAssayList()` | 3 | [map/operations/HazardTargetedAssaysMcBioactivitySummaryByAssayList.md](map/operations/HazardTargetedAssaysMcBioactivitySummaryByAssayList.md) |
| `client.hazardTargetedAssaysMcRepresentativeSample()` | 1 | [map/operations/HazardTargetedAssaysMcRepresentativeSample.md](map/operations/HazardTargetedAssaysMcRepresentativeSample.md) |
| `client.hazardTargetedAssaysMinimumBioactivity()` | 1 | [map/operations/HazardTargetedAssaysMinimumBioactivity.md](map/operations/HazardTargetedAssaysMinimumBioactivity.md) |
| `client.hazardTargetedAssaysScAllData()` | 2 | [map/operations/HazardTargetedAssaysScAllData.md](map/operations/HazardTargetedAssaysScAllData.md) |
| `client.hazardTargetedAssaysScBioactivitySummary()` | 1 | [map/operations/HazardTargetedAssaysScBioactivitySummary.md](map/operations/HazardTargetedAssaysScBioactivitySummary.md) |
| `client.hazardTargetedAssaysScBioactivitySummaryByAssayList()` | 3 | [map/operations/HazardTargetedAssaysScBioactivitySummaryByAssayList.md](map/operations/HazardTargetedAssaysScBioactivitySummaryByAssayList.md) |
| `client.hazardTargetedAssaysScRepresentativeSample()` | 2 | [map/operations/HazardTargetedAssaysScRepresentativeSample.md](map/operations/HazardTargetedAssaysScRepresentativeSample.md) |
| `client.hazardModelsExecutiveSummary()` | 1 | [map/operations/HazardModelsExecutiveSummary.md](map/operations/HazardModelsExecutiveSummary.md) |
| `client.helpContent()` | 1 | [map/operations/HelpContent.md](map/operations/HelpContent.md) |
| `client.httk()` | 2 | [map/operations/Httk.md](map/operations/Httk.md) |
| `client.identifierTypes()` | 1 | [map/operations/IdentifierTypes.md](map/operations/IdentifierTypes.md) |
| `client.invitrotk()` | 2 | [map/operations/Invitrotk.md](map/operations/Invitrotk.md) |
| `client.invivo()` | 2 | [map/operations/Invivo.md](map/operations/Invivo.md) |
| `client.ivive()` | 2 | [map/operations/Ivive.md](map/operations/Ivive.md) |
| `client.linkSpecs()` | 1 | [map/operations/LinkSpecs.md](map/operations/LinkSpecs.md) |
| `client.predictedEmission()` | 2 | [map/operations/PredictedEmission.md](map/operations/PredictedEmission.md) |
| `client.productionUse()` | 2 | [map/operations/ProductionUse.md](map/operations/ProductionUse.md) |
| `client.qcLevels()` | 1 | [map/operations/QcLevels.md](map/operations/QcLevels.md) |
| `client.tk()` | 2 | [map/operations/Tk.md](map/operations/Tk.md) |

---

## Models — where they live, how to build them

**Shapes live only in the source.** Every file under `src/main/kotlin/com/chemicalinsightsapisciapi/models/`, `src/main/kotlin/com/chemicalinsightsapisciapi/errors/`, `src/main/kotlin/com/chemicalinsightsapisciapi/requests/` and the directories below them declares one public type, named after the file — an error's file also declares the exception its operation throws — and no two share a name, so a type name *is* its path. Take it from the operation's **Type sources** table, or build it from the kind's directory below. Never grep for a type.

| Group | Count | Directory (file = `<TypeName>.kt`) |
| --- | --- | --- |
| Classes (immutable, with a staged builder) | 108 | `src/main/kotlin/com/chemicalinsightsapisciapi/models/` |
| Enums (open: a constant per value) | 8 | `src/main/kotlin/com/chemicalinsightsapisciapi/models/enums/` |
| Typed error classes, each with the exception its operation throws | 89 | `src/main/kotlin/com/chemicalinsightsapisciapi/errors/` |
| Request classes (one per operation that takes input; never serialized) | 82 | `src/main/kotlin/com/chemicalinsightsapisciapi/requests/` |

Conventions: a class has no public constructor. `{Type}.builder()` asks for the required properties that have no default first, one setter after another in a fixed order, so leaving one out does not compile; the optional ones and `build()` follow, and `toBuilder()` returns a builder holding a copy. Each property is read through a method of its own name, which returns `null` for an optional property the value lacks. A field's wire name is its `@SerialName` and often differs from the Java name — read it off the property, don't derive it. A oneOf or anyOf holds one of its member types: create it with a member's factory (`{Union}.of{Member}(…)`), and read it with that member's `Optional` accessor, its `is{Member}()` test, or `accept(visitor)`, whose `Visitor` has one method per member. Enums are **not** Java `enum`s — use the constants (`{Enum}.{CONSTANT}`); `value()` is the wire value, `known()` returns a Java `enum` to `switch` on whose `_UNKNOWN` member stands for a value the SDK does not declare, and `lookup(value)` returns the constant for a wire value as an `Optional`.

Packages by content (add an `import` accordingly):

| Contents | Package |
| --- | --- |
| The client and its configuration classes (root) | `com.chemicalinsightsapisciapi` |
| Operation groups | `com.chemicalinsightsapisciapi.api` — their async twins in `com.chemicalinsightsapisciapi.api.async` |
| Classes (immutable, with a staged builder) | `com.chemicalinsightsapisciapi.models` |
| Enums (open: a constant per value) | `com.chemicalinsightsapisciapi.models.enums` |
| Typed error classes, each with the exception its operation throws | `com.chemicalinsightsapisciapi.errors` |
| Request classes (one per operation that takes input; never serialized) | `com.chemicalinsightsapisciapi.requests` |
| Servers and environments | `com.chemicalinsightsapisciapi.servers` |
| Core runtime (`ApiResult`, `RawError`, the exceptions, the credential classes) | `com.chemicalinsightsapisciapi.core.…` — each file's own package; open the file the row names |

---

## Servers & auth

**Auth — none.** The spec declares no security schemes; the client sends no credentials.

**2 servers.** Base URLs, and the configuration class that overrides them through `serverConfiguration(ServerConfiguration)` on the builder (`src/main/kotlin/com/chemicalinsightsapisciapi/ServerConfiguration.kt`):

| Server | Base URL | Configuration class |
| --- | --- | --- |
| `default_` | `http://localhost:9300` | `DefaultServerConfiguration` (`src/main/kotlin/com/chemicalinsightsapisciapi/servers/DefaultServerConfiguration.kt`) |
| `secondary` | `https://ulri-ci-api-dev-01.azurewebsites.net` | `SecondaryServerConfiguration` (`src/main/kotlin/com/chemicalinsightsapisciapi/servers/SecondaryServerConfiguration.kt`) |

