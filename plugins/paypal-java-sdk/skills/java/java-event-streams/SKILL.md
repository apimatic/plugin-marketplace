---
name: java-event-streams
description: Load before writing the loop over an APIMatic-generated Java SDK operation that returns a server-sent-events (text/event-stream) stream, together with `java-calling-endpoints`. Covers what EventStream<T> yields, closing it with try-with-resources so the connection is released, narrowing oneOf events, what throws from the loop, bounding the wait with idleTimeout, and the async client.
---

# Event streams on an APIMatic Java SDK

This applies to **any** APIMatic-generated Java SDK. Replace placeholders with the real names from the
SDK you are using: `{Api}Client` (the client), `{RootPackage}` (its root package, e.g. `com.example`),
`{group}` (the accessor of the operation's API group), `{operation}`, `{Op}Request`, `{Op}Exception`
and `{Event}`, the type of the stream's events. The operation's page under the SDK map's
`map/operations/` names each one.

An operation whose success response is `text/event-stream` returns `EventStream<{Event}>` rather than a
value, and `CompletableFuture<EventStream<{Event}>>` on the async client. `EventStream` lives in
`{RootPackage}.core.models`. When the call returns, the request has gone out and the response headers
have arrived; what is deferred is the **body**, and the stream holds its connection until it is closed.

`EventStream<T>` is an `Iterable<T>` and a `Closeable`. Iterating yields each event's decoded `data`
and nothing else: the `event:`, `id:` and `retry:` fields and `:` comment lines are read and dropped,
an event with no `data` line yields nothing, and several `data` lines in one event are joined with
`\n`. There is no frame object. Where the operation declares a terminating sentinel (such as
`[DONE]`), the SDK consumes it, closes the stream and never yields it or anything after it.

## Start here

**Open the stream in try-with-resources and loop over it with for-each.** Reaching the end closes the
connection, but a `break`, a `return` or an exception out of the loop body does not — the `try` does:

```java
try (EventStream<{Event}> events = client.{group}().{operation}(request)) {
    for ({Event} event : events) {
        if (done(event)) {
            break; // the try closes the stream
        }
        handle(event);
    }
}
```

When you want every event and no early exit, `client.{group}().{operation}(request).forEach(…)` needs
no `try`: `forEach` closes the stream itself when it returns or throws.

## How the iteration ends

| You want | Write | Releases |
|---|---|---|
| the whole stream | for-each inside try-with-resources, or `forEach(…)` | the end of the stream |
| to stop at a condition | `break` / `return` inside try-with-resources | the `try` |
| to stop from another thread, or at a deadline | `events.close()` from that thread | `close()` — the waiting loop ends without an exception |
| — | **a for-each with no `try`, left early** | nothing — the connection stays held |

The loop ends cleanly, with no exception, when the sentinel arrives, when the server closes the body or
when `close()` is called. An event the server did not finish — no blank line after it before the body
ended — is dropped. The SDK never reconnects, and the `id:` lines a resume would need are dropped; where
the API declares a `Last-Event-ID` header, it is an ordinary request field whose value is yours to track.

`close()` is idempotent and never throws. A stream is **single-use**: a second for-each over the same
`EventStream` throws `IllegalStateException` ("An event stream can be iterated only once") at the `for`
statement, and the first one over a stream you already closed throws it too ("The event stream is
closed").

## What the loop yields

| The event schema is | You get | Narrow with |
|---|---|---|
| a string | `EventStream<String>` — the data verbatim | nothing — it is the value |
| a number, boolean, UUID, date or date-time | `EventStream<Integer>`, `<Long>`, `<Double>`, `<BigDecimal>`, `<Boolean>`, `<UUID>`, `<LocalDate>`, `<OffsetDateTime>` — the data trimmed and parsed | nothing |
| an object schema | `EventStream<{Model}>` | nothing — it is the model |
| an array or a map | `EventStream<List<{Model}>>`, `EventStream<Map<String, {Model}>>` — one batch per event | nothing |
| a `oneOf` with a discriminator | `EventStream<{Event}>` | `accept(visitor)`, or a member's `is…()` test and `Optional` accessor (`java-models`) |

A oneOf arrives **already routed** by its discriminator, so narrowing is a call on the Java type, never
a check on a `type` string. An error the API reports *inside* the stream, where the spec declares it as
a member, is an event like any other: the loop yields it, and the stream goes on unless you `break`.

⚠️ **The oneOf is closed.** An event whose discriminator names no member the SDK knows — an event type
the API added after the SDK was generated — throws `ResponseDeserializationException` from the loop and
ends the stream. There is no unknown member to skip it with, and the events after it are lost; a newer
SDK is the fix.

## What can go wrong

| What failed | Throwing form | `…AsResult` form |
|---|---|---|
| an error status (the headers) | throws `{Op}Exception`, or `RawErrorException` when the operation declares no error type, at the call | returns a failed `ApiResult` — no throw |
| a required credential is not configured | throws `AuthException` at the call | same |
| no response headers within `timeout` | throws `SdkTimeoutException` at the call, after any retries | same |
| an event the event type rejects | throws `ResponseDeserializationException` from the loop, after the stream closed; the parse failure on `getCause()` | same |
| the server sends nothing for `idleTimeout` | throws `SdkTimeoutException` from the loop; `getTimeout()` is the idle limit | same |
| the connection drops mid-stream | throws `SdkConnectionException` from the loop; the `IOException` on `getCause()` | same |
| **the body is not an event stream** | **nothing — the loop ends with zero events** | same |

**There is no SSE-specific exception class.** Every exception is unchecked and derives from
`SdkException` (`java-error-handling`), so one `catch (SdkException e)` covers the loop;
`ResponseDeserializationException` is an `ApiException` whose `getStatusCode()` is the stream's 2xx.
Put the `try` around the **loop**, not only the call — the call returns as soon as the headers arrive:

```java
try (EventStream<{Event}> events = client.{group}().{operation}(request)) {
    for ({Event} event : events) {
        handle(event);
    }
} catch ({Op}Exception e) {
    // an error status: no event was read
} catch (SdkTimeoutException e) {
    // no headers within timeout, or a silence longer than idleTimeout
} catch (SdkException e) {
    // a dropped connection, an unreadable event, a missing credential
}
```

The last row of the table is a known gap: the SDK does not check `Content-Type`, so a 2xx carrying a
proxy's HTML page or a JSON body parses as a stream of zero events and ends quietly. If a stream yields
nothing, read the headers off the `…AsResult` form's `getHeaders()` before suspecting the parser.

## Bounding the wait

`idleTimeout`, on the client's builder (default 10 minutes), limits **each wait for data**: any bytes
reset it, a `:` heartbeat comment included, and the time your loop body spends on an event never
counts. So it bounds the gap *between* events, not the stream's length. `Duration.ZERO` removes the
limit. It is set once per client, with no per-call setting, and `RetryConfiguration`'s `timeout` stops
at the response headers, so it never cuts a stream short (`java-configuration-resilience`):

```java
{Api}Client client = {Api}Client.builder().idleTimeout(Duration.ofMinutes(30)).build();
```

⚠️ An `okhttp3.OkHttpClient` passed to `httpClient(…)` keeps its own read timeout in place of
`idleTimeout` — OkHttp's default is 10 seconds, so a stream quiet for longer than that throws
`SdkTimeoutException`. Set `readTimeout` on that client. A custom `HttpClient` gets no idle limit from
the SDK at all.

For a total budget, close the stream from another thread when it runs out — inside the `try`,
`scheduler.schedule(events::close, 5, TimeUnit.MINUTES)` on a `ScheduledExecutorService` of yours.
The loop then ends without an exception.

## The async client

`client.async().{group}().{operation}(request)` completes its future when the headers arrive, with the
same blocking `EventStream`; `join()` it into the try-with-resources of **Start here**.

- **Iterating blocks the thread it runs on.** Do not loop inside a plain `thenAccept`: that callback can
  run on the HTTP client's own thread, which the loop would then hold for the life of the stream. Pass
  an executor of yours to `thenAcceptAsync`, or `join()` on a thread you own:

  ```java
  client.async().{group}().{operation}(request).thenAcceptAsync(stream -> {
      try (EventStream<{Event}> events = stream) {
          for ({Event} event : events) {
              handle(event);
          }
      }
  }, executor);
  ```

- **A failure at the call completes the future exceptionally**, so `join()` throws `CompletionException`
  with the SDK's exception as its cause. A failure from the **loop** is thrown as itself, unwrapped.
- **Cancelling the future before it completes stops the call**, and the SDK closes a stream that arrives
  after that. Once the future has completed, cancelling it does nothing: close the stream.

## Testing an event stream

Stub the transport (`java-testing`): give the client's `httpClient(…)` an implementation of
`{RootPackage}.core.http.HttpClient` whose response body is event frames — `data: {...}\n\n`, one
blank line ending each event — such as
`new EventStreamStub("data: {\"id\":\"1\"}\n\ndata: [DONE]\n\n")`:

```java
final class EventStreamStub implements HttpClient {
    private final String frames;

    EventStreamStub(String frames) {
        this.frames = frames;
    }

    @Override
    public HttpResponse execute(HttpRequest request) {
        Map<String, List<String>> headers = Collections.singletonMap(
                "Content-Type", Collections.singletonList("text/event-stream"));
        return new HttpResponse(200, headers,
                new ByteArrayInputStream(frames.getBytes(StandardCharsets.UTF_8)));
    }

    @Override
    public CompletableFuture<HttpResponse> executeAsync(HttpRequest request) {
        return CompletableFuture.completedFuture(execute(request));
    }
}
```

- An operation that requires a credential still needs one configured on the stubbed client, or the call
  throws `AuthException` before it reaches the stub.
- Wrap the body in an `InputStream` whose `close()` you record to prove that a `break` inside
  try-with-resources released the connection.
- A stub body that throws `java.net.SocketTimeoutException` reaches the loop as `SdkConnectionException`,
  not `SdkTimeoutException`: only the SDK's OkHttp transport reports an idle timeout, so test that
  branch against a server that stops sending, such as OkHttp's `MockWebServer`.
