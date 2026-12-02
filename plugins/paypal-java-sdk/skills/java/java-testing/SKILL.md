---
name: java-testing
description: Load before writing tests for code that calls an APIMatic Java SDK — the HttpClient stub seam, error, retry and OAuth paths, faking the clock, getting an SDK exception to test with, asserting the outgoing request, and MockWebServer for tests that need real HTTP.
---

# Testing code that uses an APIMatic Java SDK

The client's builder takes the transport it sends through, which is the seam for testing: pass
`httpClient(…)` an implementation of the SDK's own `HttpClient` interface (`{RootPackage}.core.http`) that
answers from memory, so no network call happens. The SDK ships no mocking helpers — the interface has two
methods, and the request and response it passes are plain public classes.

**Match the project's existing test stack — don't impose one.** Check the build file and the existing
tests, then mirror both its **test framework** (JUnit 5, JUnit 4, TestNG) and its **assertion style**: if it
uses an assertion library such as AssertJ, Hamcrest or Truth, write assertions that way (e.g.
`assertThat(e.getStatusCode()).isEqualTo(422)`) rather than the framework's built-in asserts. The samples
below use JUnit 5 `@Test` and `Assertions` **purely for reference** — they show the SDK testing seam and
*what* to assert, not a mandated framework or assertion library.

This applies to **any** APIMatic-generated Java SDK. Replace placeholders with the real names from the
SDK you are using:

- `{Api}Client` — the client; `{RootPackage}` — the SDK's root package (e.g. `com.example`).
- `{group}` / `{operation}` — a group accessor and an operation method; `request` is its `{Op}Request`.
- `{Op}Error` / `{Op}Exception` — an operation's typed error and the exception that carries it;
  `{errorShape}` — one of the error's `Optional` accessors.
- `{Model}` / `{property}` — the type an operation returns and one of its properties.
- `{credential}` — a credential setter on the client builder (`bearerAuth`, `apiKeyHeader`, …).
- `{Server}` / `{server}`, `{Environment}` / `{environment}` — a server's configuration class and its
  builder setter, and an environment's nested class and setter.

## A reusable stub transport

```java
import {RootPackage}.core.http.HttpClient;
import {RootPackage}.core.http.HttpRequest;
import {RootPackage}.core.http.HttpResponse;

final class StubHttpClient implements HttpClient {

    /** Answers one request; throw an IOException to fake a connection failure. */
    interface Responder {
        HttpResponse respond(HttpRequest request) throws IOException;
    }

    private final Responder responder;

    // Every request, in order — retries, the OAuth 2.0 401 re-send and token requests append, so this is what you count.
    final List<HttpRequest> requests = Collections.synchronizedList(new ArrayList<HttpRequest>());
    // The serialized body of each request, captured as it is sent.
    final List<String> bodies = Collections.synchronizedList(new ArrayList<String>());

    StubHttpClient(Responder responder) { this.responder = responder; }

    HttpRequest lastRequest() { return requests.get(requests.size() - 1); }

    String lastBody() { return bodies.get(bodies.size() - 1); }

    @Override
    public HttpResponse execute(HttpRequest request) throws IOException {
        requests.add(request);
        // Write the body out NOW — a file or stream body can be written only once.
        String body = null;
        if (request.getBody() != null) {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            request.getBody().writeTo(out);
            body = new String(out.toByteArray(), StandardCharsets.UTF_8);
        }
        bodies.add(body);
        return responder.respond(request);
    }

    // The async client sends through this one.
    @Override
    public CompletableFuture<HttpResponse> executeAsync(HttpRequest request) {
        CompletableFuture<HttpResponse> future = new CompletableFuture<>();
        try {
            future.complete(execute(request));
        } catch (IOException e) {
            future.completeExceptionally(e);
        }
        return future;
    }

    /** A fresh response per call: the SDK reads and closes each one. */
    static HttpResponse json(int status, String json) {
        return new HttpResponse(
                status,
                Collections.singletonMap("Content-Type", Collections.singletonList("application/json")),
                new ByteArrayInputStream(json.getBytes(StandardCharsets.UTF_8)));
    }
}
```

```java
static {Api}Client clientWith(StubHttpClient stub) {
    return {Api}Client.builder()
            .httpClient(stub)
            .{credential}("test-token")   // one per credential the operations under test require
            .retry(RetryConfiguration.builder()
                    .delay(Duration.ZERO)     // retries still happen, without real waits
                    .maxJitter(Duration.ZERO)
                    .build())
            .build();
}
```

**Set every credential the operations under test require, even against a stub.** An unset required
credential throws `AuthException` before the stub sees a request. A value set in code also shields the test
from any `{API}_*` environment variable on the machine — `{API}` being the SDK name in upper snake case —
which the builder reads for a credential it was not given. For an OAuth 2.0 scheme, see *Test a client with
OAuth credentials*: the stub's first request is then the token `POST`.

**Zero the backoff.** The waits between retries run on real time — no clock you pass shortens them (*Fake
the clock*) — so a test that exercises a retry with the default `delay` sleeps for it. A stubbed
`Retry-After` header is honoured too, for up to a minute; leave it out, or send `0`.

## Test a success path

```java
@Test
void returnsDeserializedBody() {
    StubHttpClient stub = new StubHttpClient(req -> StubHttpClient.json(200, "{\"id\": 123}"));

    {Model} response = clientWith(stub).{group}().{operation}(request);

    assertEquals(123L, response.{property}());
}
```

## Test an error path

An operation throws on an error status — its own `{Op}Exception`, holding `{Op}Error` (**Case A**), or
`RawErrorException`, holding `RawError` (**Case B**); see `java-error-handling` — so assert the type that
matches your operation. Both are unchecked, and carry `getStatusCode()`, `getHeaders()`, `getMethod()` and
`getRequestUri()`.

**Case A — typed `{Op}Error`:**

```java
@Test
void throwsTheTypedError() {
    StubHttpClient stub = new StubHttpClient(req -> StubHttpClient.json(422, "{\"errors\": [\"bad input\"]}"));

    {Op}Exception e = assertThrows({Op}Exception.class, () -> clientWith(stub).{group}().{operation}(request));

    assertEquals(422, e.getStatusCode());
    // Assert the accessor for this status (name from the contract sheet); rawError() is empty here.
    assertTrue(e.getError().{errorShape}().isPresent());
}
```

**Case B — `RawErrorException`.** Here `getError()` *is* the `RawError` — there are no shape accessors;
read it directly:

```java
RawErrorException e = assertThrows(RawErrorException.class, () -> clientWith(stub).{group}().{operation}(request));

assertEquals(422, e.getStatusCode());            // same value as e.getError().getStatusCode()
assertTrue(e.getError().string().contains("bad input"));   // the raw body; bytes() for binary
```

**A body that does not match the model is a third outcome.** A 2xx whose JSON does not fit the response
type, or an error body that does not fit `{Op}Error`, throws `ResponseDeserializationException` (see
`java-error-handling`); its `getStatusCode()` says which, and its `getCause()` is the parse failure. Lock it
down for any operation whose provider is known to drift:

```java
StubHttpClient stub = new StubHttpClient(req -> StubHttpClient.json(200, "{\"id\": \"not-a-number\"}"));

ResponseDeserializationException e = assertThrows(ResponseDeserializationException.class,
        () -> clientWith(stub).{group}().{operation}(request));

assertEquals(200, e.getStatusCode());
```

## Test the result-style (`ApiResult`) variant

Every operation has an `…AsResult` twin (see `java-error-handling`): there is nothing to catch for an error
status — assert on the returned `ApiResult<T, E>`; status and headers are on both outcomes:

```java
@Test
void resultVariantReportsFailureWithoutThrowing() {
    StubHttpClient stub = new StubHttpClient(req -> StubHttpClient.json(422, "{\"errors\": [\"bad input\"]}"));

    ApiResult<{Model}, RawError> result = clientWith(stub).{group}().{operation}AsResult(request);

    assertFalse(result.isSuccess());
    assertFalse(result.getResponse().isPresent());
    assertEquals(422, result.getStatusCode());
    RawError error = result.getError().get();   // the same error the throwing form's getError() holds
    // For a Case A operation the second type argument is {Op}Error — assert its accessors instead.
}
```

## Test a client with OAuth credentials

With OAuth 2.0 credentials set, the first request your stub sees is the token `POST` (to the token endpoint's
server — the map's **Servers & auth** names it). A responder that answers every request alike will not do:
answer from a queue, a token response such as
`{"access_token": "t", "token_type": "Bearer", "expires_in": 3600}` first. The token is cached, so two calls
make three requests:

```java
Deque<HttpResponse> responses = new ArrayDeque<>(Arrays.asList(
        StubHttpClient.json(200, "{\"access_token\": \"t\", \"token_type\": \"Bearer\", \"expires_in\": 3600}"),
        StubHttpClient.json(200, "{\"id\": 1}"),
        StubHttpClient.json(200, "{\"id\": 2}")));
StubHttpClient stub = new StubHttpClient(req -> responses.removeFirst());
{Api}Client client = {Api}Client.builder()
        .httpClient(stub)
        .{credential}(OAuth2ClientCredentials.builder("client-id", "client-secret").build())
        .build();

client.{group}().{operation}(request);
client.{group}().{operation}(request);

assertEquals(3, stub.requests.size());
assertEquals("Bearer t", stub.requests.get(1).getHeaders().get("Authorization").get(0));
```

An authorization-code client also needs an `AuthorizationCodePrompt` that returns a fixed code
(`url -> "test-code"`). A `401` on an authenticated call makes the SDK drop the token, fetch a new one and
re-send once, so a stub that answers `401` sees a second token request and a second call before the `401`
reaches the test. For a bad-credentials test, answer the token request with a 4xx and assert `AuthException`
— its `getCause()` is the `RawErrorException` the token endpoint produced; for a missing credential, leave
the setter out (and its `{API}_*` environment variable unset) and assert `AuthException` before any request
reaches the stub.

## Fake the clock

The SDK reads the time through exactly one seam — `clock(Clock)` on the builder (default
`Clock.systemUTC()`) — and only for **OAuth 2.0 token expiry** and the **HTTP-date form of `Retry-After`**.
The retry waits and both timeouts run on real time, so a fake clock never skips them: keep retry tests fast
with a zero `delay` and `maxJitter` instead (*A reusable stub transport*). Java 8 has no adjustable clock;
a small one does:

```java
final class MutableClock extends Clock {
    private volatile Instant now;

    MutableClock(Instant start) { this.now = start; }

    void advance(Duration by) { now = now.plus(by); }

    @Override public Instant instant() { return now; }

    @Override public ZoneId getZone() { return ZoneOffset.UTC; }

    @Override public Clock withZone(ZoneId zone) { return this; }
}
```

Build the OAuth client above with `.clock(clock)` added and a second token response queued before the
second call's, then advance the clock between the calls — it is read when needed, and nothing waits on it:

```java
client.{group}().{operation}(request);
clock.advance(Duration.ofHours(1));          // past expires_in — the SDK renews 30 s early
client.{group}().{operation}(request);

assertEquals(4, stub.requests.size());       // a second token request
```

## Get an SDK exception to test with

When the code under test takes the SDK's exception as *input* — an error-mapping boundary, a retry policy of
your own — you cannot build one: every SDK exception's constructor is internal to the SDK, and neither
`RawError` nor an `{Op}Error` has a constructor you can call. (Java's compiler does not enforce Kotlin's
`internal`, so such a call may compile; it is still not API, takes SDK-internal types and can change in any
release.) Produce the real one through the stub and hand it on:

| To get | Make the stub |
| --- | --- |
| `{Op}Exception` / `RawErrorException` | answer the error status — for Case A with a body that fits `{Op}Error` |
| `ResponseDeserializationException` | answer a 2xx with a body that does not fit |
| `SdkConnectionException` | throw an `IOException`; it becomes `getCause()` (after the retries, on a listed method) |
| `AuthException` | leave a required credential unset, or answer the token request with a 4xx |
| `SdkTimeoutException` | not possible: only the SDK's own OkHttp transport times an attempt — use MockWebServer with a short `timeout` (below) |

```java
static SdkConnectionException connectionFailure() {
    StubHttpClient stub = new StubHttpClient(req -> {
        throw new IOException("connection reset");
    });
    try ({Api}Client client = clientWith(stub)) {
        client.{group}().{operation}(request);
        throw new AssertionError("expected a connection failure");
    } catch (SdkConnectionException e) {
        return e;   // e.getMethod(), e.getRequestUri() and the message name the call, as in production
    }
}
```

## Assert the outgoing request

The stub sees each request after the SDK has authenticated it, so you can assert the method, the URI, the
headers — credentials included — and the body:

```java
StubHttpClient stub = new StubHttpClient(req -> StubHttpClient.json(200, "{}"));

clientWith(stub).{group}().{operation}(request);

HttpRequest sent = stub.lastRequest();
assertEquals(HttpMethod.POST, sent.getMethod());
assertEquals("/expected/path", sent.getUri().getPath());
assertTrue(sent.getUri().getRawQuery().contains("per_page=20"));   // the wire name, not the Java setter
assertEquals("abc", sent.getHeaders().get("X-Trace-Id").get(0));   // header names match in any case
assertTrue(stub.lastBody().contains("\"expected_field\""));         // the wire name, not the Java property
```

## Test with real HTTP — MockWebServer

The stub replaces OkHttp, so nothing below the SDK runs: no attempt `timeout`, no `idleTimeout`, no dropped
connection, none of OkHttp's own behaviour. For those, point the client at OkHttp's `MockWebServer` — the
`mockwebserver3` artifact at the same version as the OkHttp the SDK depends on:

```kotlin
testImplementation("com.squareup.okhttp3:mockwebserver3:<the SDK's OkHttp version>")
```

Route the server the operation calls to it through `serverConfiguration(…)`, on the environment the client
uses (see **java-configuration-resilience** § *Servers and environments*):

```java
@Test
void timesOutWhenTheHeadersAreLate() throws IOException, InterruptedException {
    try (MockWebServer server = new MockWebServer()) {
        server.start();
        server.enqueue(new MockResponse.Builder().headersDelay(2, TimeUnit.SECONDS).body("{}").build());

        {Api}Client client = {Api}Client.builder()
                .serverConfiguration(ServerConfiguration.builder()
                        .{server}({Server}ServerConfiguration.builder()
                                .{environment}({Server}ServerConfiguration.{Environment}.builder()
                                        .baseUrl(server.url("/").toString())
                                        .build())
                                .build())
                        .build())
                .retry(RetryConfiguration.builder().maxRetries(0).timeout(Duration.ofMillis(300)).build())
                .build();

        SdkTimeoutException e = assertThrows(SdkTimeoutException.class,
                () -> client.{group}().{operation}(request));
        assertEquals(Duration.ofMillis(300), e.getTimeout());

        RecordedRequest recorded = server.takeRequest();   // the request as OkHttp wrote it
        assertEquals("/expected/path", recorded.getUrl().encodedPath());
    }
}
```

Other shapes worth a test: `bodyDelay(…)` or `throttleBody(…)` with a short `idleTimeout(…)` for a body that
stalls (`SdkTimeoutException`, never retried); `onResponseStart(SocketEffect.ShutdownConnection.INSTANCE)`
for a dropped connection (`SdkConnectionException`); and `recorded.getBody().utf8()` for the body as it went
on the wire.

## Notes

- **Capture the request body inside the stub.** A JSON, form or text body can be written again later, but
  a `BinaryContent` body — a file, a stream, a `byte[]` — and a multipart form with a file part can be written
  only once, by whoever sends it. Method, URI and headers on a captured `HttpRequest` can be asserted any time.
- Mocking libraries work too — `HttpClient` is an interface, so `mock(HttpClient.class)` needs nothing special.
  Answer with a fresh `HttpResponse` per call (`thenAnswer`, not `thenReturn`): the SDK reads and closes each
  body, so a reused one is empty on the retry. Prefer this seam over mocking `{Api}Client` or its groups
  (final classes) or wrapping the SDK in your own interface, unless you need that abstraction anyway.
- **Retries run before the call returns.** A stubbed `408`/`429`/`500`/`502`/`503`/`504` (not every `5xx`) on
  `GET`/`HEAD`/`PUT`/`OPTIONS` is retried — stub `503` then `200` and count requests. A `POST`, `PATCH` or
  `DELETE` is not retried at all, on any status, and an OAuth 2.0 `401` is re-sent once on every method (see
  `java-configuration-resilience`). Status and transport faults are separate triggers, so a `503` stub proves
  nothing about a connection failure — and the one-send `POST` is worth a test, since adding `POST` to
  `httpMethodsToRetry` silently removes it. To test one call without retries, build the client with
  `retry(RetryConfiguration.disabled())`. A thrown `IOException` surfaces as `SdkConnectionException` with
  that exception as `getCause()`:
  ```java
  // Transport fault: the stub throws instead of answering, then we count what the server actually received.
  StubHttpClient stub = new StubHttpClient(req -> {
      throw new IOException("connection reset");
  });

  SdkConnectionException e = assertThrows(SdkConnectionException.class,
          () -> clientWith(stub).{group}().{operation}(request));

  assertTrue(e.getCause() instanceof IOException);
  assertEquals(1, stub.requests.size());   // a POST: no resend
  ```
- **The async client fails its future instead of throwing.** `join()` throws `CompletionException` whose
  `getCause()` is the exception the synchronous method throws, so assert on the cause:
  `assertTrue(assertThrows(CompletionException.class, () -> future.join()).getCause() instanceof RawErrorException)`.
- **Your own cancellation is not always an `SdkException`.** A cancelled async future throws
  `CancellationException` from `join()` — assert that type, and expect a `catch (SdkException)` in the code
  under test *not* to fire. An interrupted synchronous call is the opposite: it throws `SdkConnectionException`
  (or `AuthException` while it was obtaining a token) with the interrupt flag still set, so a
  `catch (SdkException)` *does* fire — test that the code under test keeps the flag.
- To look up an operation's signature, its request class, or an `{Op}Error`'s accessor names, take them
  from the contract sheet (grounded from the SDK map/source) — not a decompiled or reflected view of the
  installed artifact, and not memory.
