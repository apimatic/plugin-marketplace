# PayPal Server SDK

[![Built with APIMatic][apimatic-badge]][apimatic-url] [![License: MIT][license-badge]][license-url]

The PayPal Server SDK SDK for Java provides access to the PayPal Server SDK REST APIs from Java applications.

> [!TIP]
> **Looking for a specific signature, model, enum, or error type?** This SDK ships a generated, machine-readable **[SDK map](sdk-map.md)** — a lookup index of the SDK's entire Java surface. Consult it **before** grepping or scanning the source tree; it answers most contract questions directly and, when a source file is genuinely needed, names the exact one to open. Details under [SDK map](#sdk-map).

You can use billing plans and subscriptions to create subscriptions that process recurring PayPal payments for physical or digital goods, or services. A plan includes pricing and billing cycle information that defines the amount and frequency of charge for a subscription. You can also define a fixed plan, such as a $5 basic plan or a volume- or graduated-based plan with pricing tiers based on the quantity purchased. For more information, see Subscriptions Overview.

---

## Installation

The SDK runs on Java 8 and later.

The SDK is not published to a repository. Install it into your local Maven repository from the SDK's folder:

```bash
sh gradlew publishToMavenLocal
```

On Windows, run `gradlew.bat` in place of `sh gradlew`.

Then depend on it. In a Gradle build, with `mavenLocal()` among the repositories:

```kotlin
implementation("com.paypalserversdk:pay-pal-server-sdk-sdk:1.11")
```

In a Maven build:

```xml
<dependency>
    <groupId>com.paypalserversdk</groupId>
    <artifactId>pay-pal-server-sdk-sdk</artifactId>
    <version>1.11</version>
</dependency>
```

The SDK depends on OkHttp, kotlinx.serialization and the Kotlin standard library; Gradle and Maven resolve them with it.

---

## Building from source

```bash
sh gradlew build
```

On Windows, run `gradlew.bat` in place of `sh gradlew`.

The build compiles the SDK and checks its formatting. Gradle builds with a JDK 21 toolchain, and the classes it produces target Java 8.

---

## Quick Start

Build one `PayPalServerSdkClient` and reuse it for every call. Everything it can be given is a setter on its builder, in [PayPalServerSdkClient](src/main/kotlin/com/paypalserversdk/PayPalServerSdkClient.kt):

```java
PayPalServerSdkClient client = PayPalServerSdkClient.builder()
        .oauth2(OAuth2ClientCredentials.builder("<client-id>", "<client-secret>").build())
        .build();
```

`PayPalServerSdkClient` is in the `com.paypalserversdk` package; the [SDK map](sdk-map.md) lists the package of every other type.

### Credentials, tokens and 401s

Every credential is a setter on the builder.

An OAuth 2.0 credential is the whole credential object. The SDK requests the token on the first call that needs it, keeps it for later calls and replaces it shortly before it expires.

When a server answers `401 Unauthorized`:

- For an OAuth 2.0 scheme, the SDK discards the token that request carried and sends the request once more with a new one. That one re-send is not counted as a retry, and it is skipped for a request whose body is a `BinaryContent` or a form with a file part, which the SDK never sends twice.

### Required and optional auth

An operation sends only the credentials the API declares for it. If a required credential is not configured, the call fails before anything is sent with an `AuthException` that names the scheme (`… requires the Oauth2 scheme, which is not configured.`). A credential that is set but blank counts as configured and is sent as it is: the SDK checks presence, never content.

### Credentials from environment variables

A credential that is not set on the builder is read from an environment variable when the client is built:

| Option | Environment variables |
| --- | --- |
| `oauth2` | `PAY_PAL_SERVER_SDK_OAUTH2_CLIENT_ID`, `PAY_PAL_SERVER_SDK_OAUTH2_CLIENT_SECRET`; `PAY_PAL_SERVER_SDK_OAUTH2_SCOPE` is optional |

Rules:

- A value set on the builder wins over the environment, the placeholders of the Quick Start sample included; remove the line of a credential you supply through its variable.
- A variable that is unset, empty or only whitespace counts as not configured.
- A credential with several members is used only when every required variable is set. Otherwise it stays unset, building the client still succeeds, and a call that needs it fails before anything is sent.
- Variables are read once, when the client is built. Changing them afterwards does not affect an existing client.

---

## Usage

An operation is a method on the client, or on a group the client returns (`client.orders()`):

```java
OrderAuthorizeResponse response = client.orders().authorizeOrder(
        AuthorizeOrderRequest.builder().id("some example string").build());
// TODO: Handle 'response' of type OrderAuthorizeResponse
```

Every operation has two forms. The method named after the operation returns the response and throws on an error status; its `…AsResult` sibling returns an `ApiResult` that holds the response or the error. Each reference lists both forms of every operation, with a sample:

| Client | How to get it | Reference |
| --- | --- | --- |
| `PayPalServerSdkClient` | `PayPalServerSdkClient client = PayPalServerSdkClient.builder().build();` | [api-reference.md](api-reference.md) |
| `PayPalServerSdkAsyncClient` | `PayPalServerSdkAsyncClient asyncClient = client.async();` | [async-api-reference.md](async-api-reference.md) |

---

## Models and builders

**Objects.** A model such as [`ActivateSubscriptionRequest`](src/main/kotlin/com/paypalserversdk/models/ActivateSubscriptionRequest.kt) has no public constructor. `ActivateSubscriptionRequest.builder()` asks for the required properties that have no default first, one setter after another in a fixed order, so leaving one out does not compile; the rest and `build()` follow. A request class is built the same way. `toBuilder()` returns a builder holding a copy, for changing a value without touching the original, and each property is read through a method of its own name (`reason()`).

**Enums.** An enum such as [`AvsCode`](src/main/kotlin/com/paypalserversdk/models/enums/AvsCode.kt) is a class with a constant for each value (`AvsCode.A`), not a Java `enum`, so a value the API adds later still deserializes. `known()` returns a Java `enum` to `switch` on, whose `_UNKNOWN` member stands for such a value, and `value()` is the value as it is sent.

---

## SDK map

This SDK ships a generated **SDK map** — [`sdk-map.md`](sdk-map.md) plus the pages under [`map/operations/`](map/operations/) — a deterministic, lookup-oriented table of contents of the SDK's Java surface, generated by APIMatic alongside this SDK.

**Read it before scanning the source.** Whether you are an AI coding assistant or searching by hand, the map answers "what is the exact …" by lookup for every call-level contract, and for anything it does not carry it names the one file that does — so you never have to search the source tree:

- **[`sdk-map.md`](sdk-map.md)** — the index: client construction and the builder's setters, the retry settings, the error-handling model, the SDK-wide defaults the operation blocks rely on, models and packages, servers and auth, and a link table into [`map/operations/`](map/operations/).
- **[`map/operations/`](map/operations/)** — one page per group: each operation's HTTP verb and route, its Java signature, the request's builder setters, the `…AsResult` twin, and the error type with its typed accessors and statuses — plus, per operation, a **Type sources** table naming the file that declares every type that operation mentions.

Model shapes — properties with their JSON wire names, enum constants and wire values, oneOf and anyOf members — are **not** duplicated in the map. Take the path from the operation's Type sources table and read the declaring file; it is the single source of truth and cannot go stale against the code.

**Each operation block states what is specific to that operation.** The SDK-wide defaults are stated once in [`sdk-map.md`](sdk-map.md) — two forms of every operation, the same operations on `client.async()`, no pagination, `RawErrorException` holding `RawError` for an operation without an error type, the `default_` server — and a block departs from one only where it says so.

An endpoint's **behavioural prose** lives on the method, as its KDoc in the source file named at the top of its operations page, and as its description in the API reference. Read it there when something needs it, such as a rule about what you must pass.

**Workflow:** look the fact up in the map → where the map leaves something ambiguous, open the **one** source file the block names → the compiler is the backstop (a name that isn't in the map won't build). Don't scan or grep the tree to find things — the map is the locator.

### Which one to reach for

The map and the API references answer different questions, and the map is generated from this SDK's source so it stays in lockstep with the code it describes.

| Use | For |
| --- | --- |
| **[`sdk-map.md`](sdk-map.md) + [`map/operations/`](map/operations/)** | Traversing the SDK and working out its surface — locating the operation you need (this SDK exposes **40 operations**), its exact signature and request builder, the error type it throws and how to read it, and the source file behind any of it. This is the index to consume the SDK from, and the one to reach for first. |
| **[`api-reference.md`](api-reference.md)** and **[`async-api-reference.md`](async-api-reference.md)** | Usage guidance for a single operation once you know which one you want — a code sample for each form, a link to its request class, and its response and error types. |

---

## Retries and Timeouts

The SDK retries a failed request itself, with a growing wait, and limits every attempt with a timeout. Both are set through `retry(RetryConfiguration)` on the client's builder, where `idleTimeout` is a setter of its own:

| Setting | Default | Meaning |
| --- | --- | --- |
| `timeout` | 100 s | Time **each attempt** may take until the response headers arrive, not the time for the whole call |
| `idleTimeout`, on the client's builder | 10 minutes | Longest wait for data from the server, the response headers included |
| `maxRetries` | 3 | Retries after the first attempt; `0` sends each request once |
| `delay` | 1 s | Wait before the first retry |
| `backoffFactor` | 2 | Each wait, before the jitter, is the previous one multiplied by this; `1` keeps it at `delay` |
| `useExponentialBackoff` | `true` | `false` makes every wait `delay` plus the jitter |
| `maxJitter` | 500 ms | Upper bound of the random time added to each wait |
| `statusCodesToRetry` | 408, 429, 500, 502, 503, 504 | The statuses that are retried |
| `httpMethodsToRetry` | `GET`, `HEAD`, `PUT`, `OPTIONS` | The methods that are retried |

```java
PayPalServerSdkClient client = PayPalServerSdkClient.builder()
        .retry(RetryConfiguration.builder().maxRetries(5).timeout(Duration.ofSeconds(30)).build())
        .build();
```

What is retried:

- A response whose status is in `statusCodesToRetry`, and a request that got no response (a connection failure or a timed-out attempt), is sent again only when its method is in `httpMethodsToRetry`. `POST`, `PATCH` and `DELETE` are not retried by default, a `429` or a `503` included; add them only when the API treats a repeated request as one.
- A request whose body is a `BinaryContent`, whether built from a file, a stream or a `byte[]`, or a form with a file part, is never retried: the SDK reads that content once.
- A `401` on an OAuth 2.0 call is sent once more with a new token, whatever its method. That re-send is not counted as a retry; see [Credentials, tokens and 401s](#credentials-tokens-and-401s).

Before retry *n* the SDK waits `delay × backoffFactor^(n−1)` plus the jitter, and never more than one minute. When the response carries a `Retry-After` header, in seconds or as an HTTP date, the SDK waits that long instead, without jitter and again for at most one minute.

`RetryConfiguration.disabled()` turns the retries off and keeps the default timeout and the re-send after a `401`; for another timeout, build one with `maxRetries(0)` and `timeout(…)`. `build()` throws `IllegalArgumentException` for a negative `maxRetries`, `delay` or `maxJitter`, a `timeout` that is not positive, or a `backoffFactor` below 1.

Timeouts:

- `timeout` applies to each attempt, so a call with three retries can take up to four timeouts plus the waits between them. A timed-out attempt is retried like a connection failure; when no retry is left, the call throws `SdkTimeoutException`, whose `getTimeout()` is the limit that ran out.
- `idleTimeout` limits each wait for data from the server, the response headers included, and every byte received restarts it; once the headers have arrived it is the only limit. `Duration.ZERO` removes the limit, and a negative value throws `IllegalArgumentException` when the client is built. When it runs out before the headers arrive, the attempt fails as a connection failure does, is retried like one, and ends in `SdkConnectionException`, so keep it above `timeout`, as the defaults are. When it runs out while the SDK reads a body, the call throws `SdkTimeoutException`.
- Neither timeout limits a whole call, and there is no per-call setting: retries and timeouts are set once, on the client.
- An `okhttp3.OkHttpClient` passed to `httpClient(…)` keeps its own read timeout, so `idleTimeout` does not apply to it; `timeout` still does. A custom `HttpClient` gets neither, and its own timeouts are the only ones. See [HTTP client](#http-client).

### Cancelling a call

- Cancelling the `CompletableFuture` an operation on `client.async()` returns stops the call: the request in flight is cancelled, a wait before a retry ends, and no further attempt starts. On Java 8 only that future stops it; from Java 9 a future derived from it, such as the one `thenApply` returns, does too.
- A synchronous call has no cancel handle, so interrupt its thread: the call is not retried and throws `SdkConnectionException`, or `AuthException` when the interrupt came while the SDK was obtaining an OAuth 2.0 token, and the thread's interrupt flag stays set.

---

## Error Handling

Every exception an operation throws is unchecked. An error status throws the operation's own exception, whose `getError()` is the error type the API declares for that operation, or `RawErrorException` when it declares none:

```java
try {
    OrderAuthorizeResponse response = client.orders().authorizeOrder(
            AuthorizeOrderRequest.builder().id("some example string").build());
    // TODO: Handle 'response' of type OrderAuthorizeResponse
} catch (AuthorizeOrderException e) {
    e.getError().error().ifPresent(error -> {
        // TODO: Handle 'error' of type Error
    });
} catch (SdkException e) {
    // TODO: Handle a call that got no usable response; 'e.getMessage()' names the call
}
```

The `…AsResult` form of an operation returns `ApiResult<T, E>` for a success and for an error status alike, so it needs no `catch` for one: `isSuccess()`, `getResponse()`, `getError()`, `getStatusCode()` and `getHeaders()` read it. It still throws the exceptions below that are not about an error status.

| Exception | Thrown when | Extra members |
| --- | --- | --- |
| The operation's own, such as `AuthorizeOrderException` | The server answered with an error status and the API declares an error type for the operation. | `getError()`, which returns that error type, plus the `ApiException` members |
| `RawErrorException` | The server answered with an error status and the API declares no error type for the operation. | `getError()`, which returns `RawError` (the status code and the raw body), plus the `ApiException` members |
| `ApiErrorException` | The base of the exceptions above, for a `catch` that takes an error status from any operation. | `getError()` and `errorAs(Class)`, plus the `ApiException` members |
| `ResponseDeserializationException` | The response body did not match the type the API documents. | Only the `ApiException` members |
| `ApiException` | The base of the exceptions above. | `getStatusCode()` and `getHeaders()`, of the response |
| `AuthException` | A required credential is not configured, or one could not be applied, for example when the OAuth 2.0 token endpoint refused it. | `getSchemeFailures()` |
| `SdkTimeoutException` | `timeout` ran out before the response headers arrived, or `idleTimeout` while the SDK read the rest of the response. | `getTimeout()`, the limit that ran out |
| `SdkConnectionException` | The request produced no response: the connection failed or was dropped. `SdkTimeoutException` derives from it. |  |
| `SdkException` | The base of every exception above. | `getMethod()` and `getRequestUri()`, of the failed call |

Write the `catch` clauses from the most specific exception to `SdkException`. On the asynchronous client the same exception is the cause of the `CompletionException` that `join()` throws.

---

## Async

`client.async()` returns `PayPalServerSdkAsyncClient`, which has the same operations and groups. Each operation returns a `CompletableFuture` and sends the request without blocking the calling thread:

```java
CompletableFuture<OrderAuthorizeResponse> future = client.async().orders().authorizeOrder(
        AuthorizeOrderRequest.builder().id("some example string").build());
```

A failed call completes the future exceptionally, so `join()` throws `CompletionException` with the SDK's exception as its cause. Every operation is shown in [async-api-reference.md](async-api-reference.md).

---

## Configuration

### Server URL

Each server the API declares has its own configuration. Replace a base URL to send its calls through a proxy, a mock or another host; what is not set keeps the value from the API description:

```java
PayPalServerSdkClient client = PayPalServerSdkClient.builder()
        .serverConfiguration(ServerConfiguration.builder()
                .default_(DefaultServerConfiguration.builder()
                        .baseUrl("https://proxy.example.com")
                        .build())
                .build())
        .build();
```

### HTTP client

The SDK sends through an OkHttp client that it builds, and closes when the client is closed. To add a proxy, an interceptor or TLS settings of your own, pass an `okhttp3.OkHttpClient`. In this sample `okHttpClient` stands for yours:

```java
PayPalServerSdkClient client = PayPalServerSdkClient.builder().httpClient(okHttpClient).build();
```

The SDK sends through a copy of it that shares its connection pool and dispatcher and has OkHttp's own connection retries turned off, and it never closes a client you pass. `httpClient(…)` also takes an implementation of the SDK's `HttpClient` interface, for a transport other than OkHttp.

### Clock

`clock(Clock)` replaces the clock the SDK reads the time from, `Clock.systemUTC()` by default. The expiry of an OAuth 2.0 token and the date form of a `Retry-After` header are measured against it.

---

## Best Practices

> [!TIP]
> **Share one client.** Build it once and reuse it across threads: it owns the connection pool and the OAuth 2.0 tokens. It is `AutoCloseable`, so close it when the application stops, or open it in a try-with-resources block in a short program.

> [!TIP]
> **Let the SDK own timeouts.** `timeout` on `RetryConfiguration` limits **each attempt** (default 100 s), and a timed-out attempt is retried before it surfaces as `SdkTimeoutException`; `idleTimeout` on the client's builder limits each wait for data from the server (default 10 minutes). An `okhttp3.OkHttpClient` you pass keeps its own read timeout in place of `idleTimeout`, so set it there. See [Retries and Timeouts](#retries-and-timeouts).

> [!TIP]
> **Test time through the clock.** The SDK reads the current time only through `clock(Clock)` (default `Clock.systemUTC()`): OAuth 2.0 token expiry and the date form of `Retry-After` follow it. The waits themselves, before a retry and under both timeouts, run on real time, so a fixed or offset `Clock` does not shorten them.

---

## License

This SDK is distributed under the [MIT License](LICENSE).

---

## Support

The [API reference](api-reference.md) lists every operation with code samples.

---

[license-url]: https://opensource.org/licenses/MIT
[license-badge]: https://img.shields.io/badge/License-MIT-blue.svg
[apimatic-url]: https://www.apimatic.io
[apimatic-badge]: https://img.shields.io/badge/Built%20with-APIMatic-blue.svg
