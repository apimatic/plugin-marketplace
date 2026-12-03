---
name: java-configuration-resilience
description: Load before building or tuning an APIMatic Java SDK client — retries and backoff, timeouts and cancellation, base-URL/server selection, the clock, and the OkHttp client it sends through (proxies, interceptors, TLS, logging). Load it even when the setter names look obvious; they don't show which calls retry or what a timeout bounds.
---

# Configuration & resilience for an APIMatic Java SDK

This applies to **any** APIMatic-generated Java SDK. Replace placeholders with the real names from the
SDK you are using:

- `{Api}Client` — the client; `client.async()` returns its asynchronous twin, `{Api}AsyncClient`.
- `{RootPackage}` — the SDK's root package (e.g. `com.example`).
- `{group}` / `{operation}` — a group accessor and an operation method (`client.{group}().{operation}(request)`);
  `{lookupOperation}` — an operation that reads a write back.
- `{Op}Request` — an operation's request class; `{Model}` — the type an operation returns.
- `{Server}` / `{server}`, `{Environment}` / `{environment}` / `{ENVIRONMENT}` — a server's configuration
  class and its builder setter, and an environment's nested class, setter and `ServerEnvironment` constant;
  `{variable}` — a template variable's setter.

> **One skill, every shape.** This file covers every configuration surface the SDK can have. Which
> ones YOUR SDK uses — its environments and servers, their template variables, any idempotency-key
> member on a request — is in the contract sheet or the map: **apply only the guidance that matches**.

Everything here is a setter on `{Api}Client.builder()`, read once by `build()`: a built client never
changes, and there are **no per-call options**. `RetryConfiguration` lives in `{RootPackage}.core.retry`,
`HttpMethod` and the `HttpClient` interface in `{RootPackage}.core.http`, the exceptions (see
**java-error-handling**) in `{RootPackage}.core.exceptions`, `ServerConfiguration` in `{RootPackage}`, and
`ServerEnvironment` with the per-server configuration classes in `{RootPackage}.servers`.

## Servers and environments

When the API declares environments, `environment(ServerEnvironment.{ENVIRONMENT})` selects one; the map
names the default. `serverConfiguration(ServerConfiguration)` overrides what the SDK substitutes into each
server's URL: it holds one `{Server}ServerConfiguration` per server the API defines, and each of those one
nested class per environment (`{Server}ServerConfiguration.{Environment}`) carrying the **`baseUrl`**
template — always present — plus a setter for each template variable the API declares there (a port, a
region, a subdomain — names vary, and many servers have none). With a single environment there is no
`environment(…)` and no nested class: `baseUrl(…)` and the variables sit on `{Server}ServerConfiguration.builder()`.

```java
import {RootPackage}.ServerConfiguration;
import {RootPackage}.servers.ServerEnvironment;
import {RootPackage}.servers.{Server}ServerConfiguration;

{Api}Client client = {Api}Client.builder()
        .environment(ServerEnvironment.{ENVIRONMENT})
        .serverConfiguration(ServerConfiguration.builder()
                .{server}({Server}ServerConfiguration.builder()
                        .{environment}({Server}ServerConfiguration.{Environment}.builder()
                                // Override the base URL outright — a mock server, a proxy, a gateway.
                                // A URL with no {placeholders} is used as it is:
                                .baseUrl("https://my-host.example.com")
                                // Or keep the base URL and set a template variable it declares
                                // (names vary per API: a port, a region, a subdomain, ...):
                                // .{variable}("...")
                                .build())
                        .build())
                .build())
        .build();
```

The real server names, environments and template variables come from the contract sheet (grounded in the
map's **Servers & auth** section). See **java-client-initialization** for building the client.

**Only the selected environment's values are read, and only at `build()`.** Set `baseUrl` on another
environment's builder and your value is silently ignored in favour of the selected environment's default;
what you do not set keeps the value from the API description. A built client never re-reads anything, so to
change environment or host, build a new client (and close the old one). Two more traps:

- **Each operation calls one server** — the map's **Server** line. Pointing a client at a mock or proxy
  means overriding every server its calls touch, including the one the OAuth 2.0 token endpoint lives on;
  otherwise the token request still goes to the real host.
- **A `{placeholder}` left in a URL you set fails every call** with `IllegalArgumentException` before
  anything is sent — the SDK substitutes only the variables it declares, and the rest is not a valid URI.

## Retries

`retry(RetryConfiguration)` sets the retries and the per-attempt `timeout`; `idleTimeout(Duration)` is a
builder setter of its own. Defaults:

| Setting | Default |
| --- | --- |
| `statusCodesToRetry` | `408, 429, 500, 502, 503, 504` |
| `httpMethodsToRetry` | `GET, HEAD, PUT, OPTIONS` — gates **every** retry, a connection failure and a timed-out attempt included (Notes) |
| `maxRetries` | `3` |
| `delay` | `1s` |
| `backoffFactor` | `2` (a `double`; `1` keeps the wait constant) |
| `useExponentialBackoff` | `true` (`false` makes every wait `delay` plus the jitter) |
| `maxJitter` | `500ms` |
| `timeout` | `100s` (**per attempt**, until the response headers arrive) — **too long for any interactive path; set it explicitly** |
| `idleTimeout` (on the client builder) | `10min` — each wait for data, the headers included |

**Worst case on the defaults:** up to 4 attempts × `100s` + `1s + 2s + 4s` of backoff ≈ **407s** on a
`GET`, `HEAD`, `PUT` or `OPTIONS` whether the provider hangs before answering (a timed-out attempt is itself
retried) or keeps failing retryably, and ≈ **9.7 minutes** (`4 × 100s + 3 × 60s`) if every attempt returns a
large `Retry-After`. That window ends when the headers arrive; reading the body adds whatever it takes,
bounded only between bytes (*Bounding a call*). An OAuth 2.0 `401` re-send adds one more attempt (Notes), and
every token request the call triggers adds its own bound on top: each is a request of its own under the
client's `timeout` and retry settings, and a call can trigger more than one (the first fetch, and another
after a `401`). The calling thread or future, a pooled connection and your caller are held for that whole
window, so choose every value in this table deliberately.

Customize with the builder — every setter has a default, so set only what you change:

```java
import {RootPackage}.core.retry.RetryConfiguration;
import java.time.Duration;

{Api}Client client = {Api}Client.builder()
        .retry(RetryConfiguration.builder()
                .timeout(Duration.ofSeconds(30))      // per attempt
                .maxRetries(5)
                .delay(Duration.ofSeconds(2))
                .build())
        .build();
```

Notes:
- The *n*th retry waits `delay × backoffFactor^(n-1) + random(0, maxJitter)` — so the 1st retry waits
  `delay` (1s), the 2nd `delay × backoffFactor` (2s), and so on. `backoffFactor(1)` or
  `useExponentialBackoff(false)` keeps a constant `delay`. The wait runs on real time, on the calling thread
  for a synchronous call.
- **Which failure retries on which method.** The method decides first: a request whose method is not in
  `httpMethodsToRetry` is never retried — not on a `429`, not on a `503`, not after a connection failure.
  On a listed method, a status in `statusCodesToRetry`, a connection failure (refused, reset, DNS failure,
  dropped socket) and a timed-out attempt are each retried. So with the defaults a `POST`, `PATCH` or
  `DELETE` is sent once whatever happens, and a `PUT` is resent on a `500`, a connection reset or a timeout.
  **Adding a method opens it to every trigger at once** — there is no way to retry a `POST` on a `429`
  alone, and the list applies to every operation the client calls. Read *Making a write safe under
  retries* below first.
- **An OAuth 2.0 `401` is re-sent once, on any method.** A call authenticated by an OAuth 2.0 scheme (alone
  or in an AND/OR group) that gets a `401` drops the token that request carried, gets a new one and is re-sent
  once, without a delay — whatever `httpMethodsToRetry`, `maxRetries` or `RetryConfiguration.disabled()` say.
  It does not spend a retry, so one call sends at most `maxRetries + 2` requests. A static credential's
  `401` is never re-sent.
- **Some requests are never sent twice:** one whose body is a `BinaryContent` (a file, a stream or a
  `byte[]`), or a multipart form with a file part — the SDK reads that content once. No retry, no `401`
  re-send: its `401` reaches you, and the next call fetches a fresh token. They still get the per-attempt
  `timeout`. JSON, form, text, other multipart and empty-body requests follow the method rule.
- **Nothing else retries.** An exception from a credential supplier, an OAuth 2.0 token request or an
  authorization-code prompt, anything a transport throws that is not an `IOException`, and any failure
  while the SDK reads a body after the headers arrived end the call where they fire.
- **What reaches your `catch`:** an exhausted per-attempt timeout as `SdkTimeoutException` (`getTimeout()` is
  the limit that ran out); a connection failure — and an `idleTimeout` that ran out before the headers — as
  `SdkConnectionException`, with the raw `IOException` as `getCause()`. Both are unchecked, and
  `SdkTimeoutException` derives from `SdkConnectionException`, so catch it first. On the async client the same
  exception is the cause of the `CompletionException` that `join()` throws (`ExecutionException` from `get()`).
  See **java-error-handling** for the family and its messages.
- **`Retry-After` overrides the computed backoff.** If the failing response carries a `Retry-After`
  (delta-seconds, or an HTTP date measured against the client's clock), that value is the wait instead,
  with no jitter; one in the past, or `0`, retries at once. Both paths are capped at a hard **one minute** that
  is not configurable — a provider asking for a 10-minute pause gets 60s, and a large `backoffFactor` cannot
  push a single wait past a minute.
- **A bad value fails at `build()`.** `RetryConfiguration.Builder.build()` throws `IllegalArgumentException`
  for a negative `maxRetries`, `delay` or `maxJitter`, a `timeout` that is not positive, or a
  `backoffFactor` below 1; the client builder's `build()` throws it for a negative `idleTimeout`. The
  per-attempt timeout cannot be switched off; `idleTimeout(Duration.ZERO)` removes the idle limit. To cap a
  whole call, see *Bounding a call* below.
- **No per-call settings.** Retries and timeouts are fixed per client: a call that needs other values
  needs a client built with them (option 3 below).
- **Observing retries:** there is no retry callback and no built-in logging. Every attempt — each retry, the
  OAuth 2.0 `401` re-send and each token request — goes through the HTTP client, so an OkHttp interceptor on
  a client you pass sees each one (*The HTTP client*). The `…AsResult` form gives the last attempt's status
  and headers.

### Making a write safe under retries

**Start from what the defaults already give you:** the SDK never resends a `POST`, `PATCH` or `DELETE` —
not on a `429` or `503`, a connection failure or a timeout (see Notes). Four gaps remain:

- **An OAuth 2.0 `401` is re-sent on every method.** That write reaches the provider twice. A `401` usually
  means the provider did nothing, but a guard or a test that counts sends sees two.
- **`PUT` *is* in the default list.** Your provider's `PUT` may still carry a per-call side effect — an
  audit row, an outbound webhook, a metered charge — that a resend duplicates.
- **OkHttp re-sends below the SDK.** On a `503` carrying `Retry-After: 0` OkHttp sends the request once
  more itself, and it follows a `307`/`308` redirect with the body, on any method; the SDK sees only the last
  response, and its method list stops neither. `followRedirects(false)` on a client you pass stops the
  redirect; only option 4 sees the `503` re-send.
- **"The SDK did not resend it" is not "the write did not happen."** A connection failure on a write
  leaves the outcome *unknown*: the bytes may have reached the provider before the socket died. No retry
  setting solves that — see *A write whose outcome is unknown*.

**Retries are turned off per client.** `RetryConfiguration.disabled()` is
`RetryConfiguration.builder().maxRetries(0).build()`: it keeps the default `timeout` and the OAuth 2.0 `401`
re-send; for another timeout, build one with `maxRetries(0)` and `timeout(…)`.

**Decide which requirement you are meeting before you pick a remedy — they are not interchangeable:**

- *"A duplicate must be harmless"* → options 1–2. **The provider still receives more than one write.** If
  anything counts sends — a side effect the provider records per call, an audit trail, a test asserting
  exactly one upstream write — these do not satisfy it, and nothing about the code will look wrong.
- *"At most one write may reach the provider"* → option 4. It is the only one that holds the count at one
  **regardless of configuration**. Option 3, like the default method list, holds the SDK's own resends at
  zero *today*, and stops quietly when someone adds that method to `httpMethodsToRetry`; neither stops the
  OAuth 2.0 `401` re-send or OkHttp's own re-send.

The four, **weakest guarantee first** — so do not read the numbering as a recommendation order:

1. **Make the write idempotent at the provider** — a client-supplied unique reference or idempotency key,
   where the API offers one. Makes a resend *harmless* rather than rarer; the send count stays above one.

   Check **every setter of the operation's `{Op}Request` builder**, not just its body model — ask the
   contract sheet for the full class. The key can be a **header** (the method's source sends it as
   `HeaderParam("...", request.x)`), a **form field** (a `Param("...", request.x)` or `MultipartParam` in
   the form body — a required builder stage on one operation and an optional setter on the next, so match
   on the `Param`, not on the stage), or a field of the **body model**. Whether the provider actually rejects
   a duplicate value is not visible in the SDK — such a field is typically just an optional string; verify
   it against live traffic before relying on it. **The SDK adds no idempotency key of its own** to an
   operation; the `Idempotency-Key` header on its OAuth 2.0 token requests is not one your writes carry.
2. **Reconcile after a failure** — on a connection failure on a write, re-read provider state to establish
   what actually happened instead of assuming nothing did. (Same reflex as an unreadable write response —
   see `java-error-handling`.) Detects a duplicate; does not prevent one. How: see *A write whose outcome
   is unknown* below.
3. **Retries off for the write** — a second client for writes, built with
   `retry(RetryConfiguration.disabled())`. Removes the SDK's transient resends while keeping the per-attempt
   `timeout`; the OAuth 2.0 `401` re-send stays (Notes). It fetches and keeps its own OAuth 2.0 token, and
   has its own connection pool unless you pass both clients the same `okhttp3.OkHttpClient` (*The HTTP
   client*).
4. **An OkHttp network interceptor that refuses a send it did not authorise** — on an
   `okhttp3.OkHttpClient` you pass, added with `addNetworkInterceptor`. It is the only option that holds the
   count at one no matter how the client is configured: it runs for every request that goes on the wire —
   each SDK attempt, the `401` re-send and OkHttp's own re-send — and a refused one is never written. (An
   interceptor added with `addInterceptor` runs once per SDK attempt and misses OkHttp's own.) Reach for this
   whenever a duplicate would be externally visible or costly to undo, and combine it with option 2 to settle
   the outcome of the one send you allowed.

   Two details decide whether it works:

   - **Keep the "already sent" count in state that outlives the attempt** — each attempt, and each OkHttp
     re-send, is a fresh `okhttp3.Request`, so nothing set on one survives to the next. Key it on what every
     attempt carries (the method, the URL and the reference the write sends) in a map the guard owns. A
     `ThreadLocal` scope the caller opens around the write reaches the interceptor only on the synchronous
     client, whose attempts run on the calling thread; an async call's attempts run on other threads.
   - **Refuse by throwing your own subclass of `IOException`.** OkHttp and the SDK treat it as a connection
     failure, so on both clients it reaches you as `SdkConnectionException` whose `getCause()` is your
     refusal, and each retry the SDK then makes on a listed method is refused the same way, off the
     network. Any other exception is the wrong tool: the synchronous client rethrows it unwrapped, but OkHttp
     cancels an async call whose interceptor throws one, so that future ends in a `CancellationException`.

   Count the send *before* it goes out. A request that failed on the way out may still have been received,
   so surface a refusal — like any failure of the send you allowed — as an **unknown outcome** settled by
   re-reading provider state (option 2), not as a definite failure.

**All four bound the call YOU make to the provider. None of them is a reason to change the contract
your own callers see.** Taking an idempotency key from your callers can be a deliberate API design;
retrofitting one so the guard above has something to key on is not. Key the guard on what you already
hold — a reference you derive deterministically from what the caller already sent. A caller that sent
a well-formed request and got a `4xx` because your guard wanted something extra is a defect you
introduced, not a duplicate you prevented.

**A guard needs a release.** A claim, lease or "already sent" marker with no expiry and no recovery
path turns one transient failure into a permanent refusal: every later attempt meets the stale claim
and is turned away. Clear it once the outcome is settled, and expire it when it never is.

### ⚠⚠ A write whose outcome is unknown

A connection failure on a write (`SdkConnectionException`, including `SdkTimeoutException`) means the write
may still have landed — and so does a write you stopped yourself, by cancelling its future or interrupting
its thread. ⚠⚠ **A `catch` that reports a failure without first re-reading provider state is the defect.**
Settle the outcome in code:

1. **Re-read here**: look the write up by the reference you sent, or re-send it with the same idempotency key
   where the operation declares one as a request member.
2. **Record and sweep**: set a local state that means *unknown*, not failed, and write the sweep that re-reads
   the provider and settles those rows.

With no reference to look up by, match on what the write carried (recipient, amount or content, within a time
window). If the re-read finds nothing or fails too, the outcome is still unknown: record it for the sweep. If
the provider offers no way to find the write at all, stop and raise that with the user. ⚠⚠ A log line is
neither route.

```java
try {
    client.{group}().{operation}(request);
} catch (SdkConnectionException e) {   // the write may still have landed
    {Model} found = client.{group}().{lookupOperation}(lookup);   // by the reference you sent
    // settle from what the provider holds for that reference
}
```

### ⚠⚠ The same operation arriving twice

Everything above stops one call being *sent* twice. It does not stop one operation being *requested*
twice — a double-submit, a caller retry, a redelivered message, two instances racing. That needs a claim
that outlives the request and the process, taken atomically:

```java
String reference = deterministic(order);     // from what the request is for — never UUID.randomUUID()
if (!tryClaim(reference)) {                  // insert-or-fail: the store rejects the second claim, you catch it
    return loadExisting(reference);          // may still be in progress — do not report it done
}
{Model} result = client.{group}().{operation}(request);   // `reference` as its idempotency key, if it has one
complete(reference, result);
return result;
```

Build `tryClaim` on whatever this codebase already uses to enforce uniqueness, and add no new store or
dependency for it. If it has nothing that can hold such a claim, stop and raise that with the user.

⚠⚠ An in-process lock (`synchronized`, a `ReentrantLock`, a static `ConcurrentHashMap`, a `ThreadLocal`), a
single-host assumption or an exists-then-insert read is no guard here: it lets both callers through — and
documenting it as a known limitation does not change that.

## Bounding a call — the layers, and which one is a total

There are four places a bound can live, and **three of the four are per attempt or per read**: the knobs
named "timeout" are none of them a call budget:

| Layer | Scope | Default | Bounds a whole call? |
| --- | --- | --- | --- |
| `timeout` on `RetryConfiguration` | one attempt, until its response headers arrive | `100s` | **No** — on a listed method its own expiry is retried |
| `idleTimeout` on the builder (a passed `okhttp3.OkHttpClient`'s `readTimeout` instead) | each wait for data; every byte restarts it | `10min` (OkHttp's own default, on a client you pass: `10s`) | **No** — a body that trickles never trips it |
| `callTimeout` on an `okhttp3.OkHttpClient` you pass | one attempt — the SDK starts a new OkHttp call for each | none | **No** |
| A deadline on the async client's `CompletableFuture` | the whole call | none | **Yes** — the only one |

**An attempt's window ends when the headers arrive.** After that only `idleTimeout` limits the body. The SDK
reads a JSON or text body itself, so a stall there surfaces as `SdkTimeoutException`, never retried; a
download (`BinaryContent`) and an event stream are yours to read — the download's read throws
`java.net.SocketTimeoutException`, the event stream's iteration `SdkTimeoutException`. A body that keeps
sending a byte now and then is never timed out at all.

**What runs outside the window is not timed at all:** your credential suppliers and an authorization-code
prompt. A slow one is never reported as a timeout; only your own deadline bounds it. An OAuth 2.0 token
request is not one of them: it is a request of its own, under the client's `timeout` and retries (Notes).

**Keep `idleTimeout` above `timeout`**, as the defaults are. A header wait that `idleTimeout` cuts short fails
as a connection failure — retried like one, and ending in `SdkConnectionException` rather than
`SdkTimeoutException`. On a client you pass, its `readTimeout` plays that part, and OkHttp's default is
`10s`: set it explicitly.

Set the per-attempt timeout and a whole-call deadline — they catch different failures. The per-attempt
bound caps one attempt; the deadline caps the sum, which is the only thing your caller experiences. Put it
on the async client's future, and cancel the future when the deadline passes:

```java
CompletableFuture<{Model}> call = client.async().{group}().{operation}(request);
try {
    return call.get(30, TimeUnit.SECONDS);   // the whole call — the mechanism; for WHERE it belongs, see below
} catch (TimeoutException e) {
    call.cancel(true);                       // stops the request in flight, a retry wait and every later attempt
    throw new IllegalStateException("No answer within 30 s", e);
}
```

Cancelling that future stops the call: the request in flight is cancelled, a wait before a retry ends, and
no further attempt starts. On Java 8 only the future the operation returned does that; from Java 9 a future
derived from it (`thenApply` and the like) does too, and `call.orTimeout(30, TimeUnit.SECONDS)` sets the
same deadline without blocking a thread. A synchronous call has no cancel handle: interrupt its thread, and
the call stops with `SdkConnectionException` (or `AuthException` while it was obtaining an OAuth 2.0 token),
the interrupt flag still set. A stopped write is an unknown outcome (*A write whose outcome is unknown*).

**Give the total bound one home, not one per call site.** A deadline written out at each call is the layer
that gets skipped — it is per-call-site work, so any operation added later silently has no ceiling. Put it
at your integration boundary instead, where it applies to every operation by construction:

```java
// In the one class that fronts the SDK:
<T> T bounded(Supplier<CompletableFuture<T>> operation) {
    CompletableFuture<T> call = operation.get();
    try {
        return call.get(budget.toMillis(), TimeUnit.MILLISECONDS);   // budget: e.g. 30s, from config
    } catch (TimeoutException | InterruptedException e) {
        call.cancel(true);
        if (e instanceof InterruptedException) Thread.currentThread().interrupt();
        throw new IllegalStateException("The call did not finish within " + budget, e);
    } catch (ExecutionException e) {
        Throwable cause = e.getCause();          // the exception the synchronous method would throw
        throw cause instanceof RuntimeException ? (RuntimeException) cause : new IllegalStateException(cause);
    }
}
```

Then every operation goes through `bounded(() -> client.async().{group}().{operation}(request))`, and the
budget is one value in one place. When your framework tells you the inbound request was abandoned, cancel
the future from there too, so the outbound work stops with it.

**The check:** `calls in the handler × (attempts × per-attempt timeout + backoff + body read + its token requests)`
must sit below the deadline your own caller is working to — count loop iterations, not lines of code. A
handler that makes several SDK calls (a loop over recipients or invoices, a fan-out, a send-then-schedule
pair) adds up their bounds, and faster when each failure is caught so the work continues; give them one
shared deadline, each call getting what is left of it.

## The clock

`clock(Clock)` (a `java.time.Clock`, default `Clock.systemUTC()`) is read in two places: **OAuth 2.0 token
expiry** (a token is replaced 30 s before its `expires_in` runs out, or half its lifetime early when that is
shorter) and the **HTTP-date form of `Retry-After`**. Nothing else follows it: the retry waits, `timeout` and
`idleTimeout` all run on real time, so a fixed or offset clock never shortens them.

```java
{Api}Client client = {Api}Client.builder().clock(Clock.systemUTC()).build();   // the default; set it only to substitute a clock
```

To fake it in tests, see **java-testing** § *Fake the clock*.

## Streaming (Server-Sent Events)

An event-stream operation returns an `EventStream<T>` to iterate and close — **java-event-streams** covers
reading it. What this skill adds: the per-attempt `timeout` ends once the stream's headers arrive, retries
never apply after that, and `idleTimeout` (a passed client's `readTimeout`) bounds the wait **between
events** — its expiry is thrown from the iteration as `SdkTimeoutException`. Size it for the longest silence
the provider allows, or `Duration.ZERO` to wait indefinitely; on a client you pass, OkHttp's `10s` default
ends a quiet stream early.

## The HTTP client

The SDK sends through an OkHttp client it builds — its read timeout is `idleTimeout` — and closes it when
the `{Api}Client` is closed. For a proxy, an interceptor, TLS settings (`sslSocketFactory`,
`certificatePinner`) or a connection pool shared with other code, pass your own `okhttp3.OkHttpClient`:

```java
okhttp3.OkHttpClient okHttp = new okhttp3.OkHttpClient.Builder()
        .proxy(new Proxy(Proxy.Type.HTTP, new InetSocketAddress("proxy.internal", 3128)))
        .readTimeout(Duration.ofMinutes(10))   // stands in for idleTimeout, which a passed client ignores
        .build();

{Api}Client client = {Api}Client.builder().httpClient(okHttp).build();
```

What passing one changes:

- **Its `readTimeout` replaces `idleTimeout`**, and OkHttp's default is `10s` — any header wait, body gap or
  event-stream gap longer than that fails. Set it. The per-attempt `timeout` still applies.
- The SDK sends through a copy that shares its connection pool and dispatcher, with OkHttp's own retry on
  connection failure turned off, so the SDK's policy decides every retry (OkHttp's `503` and redirect
  re-sends remain — *Making a write safe under retries*). Your interceptors run on every attempt.
- **The SDK never closes it.** Closing the `{Api}Client` leaves your `OkHttpClient` running; shut down its
  dispatcher and connection pool yourself when nothing else uses it.

`httpClient(…)` also takes an implementation of the SDK's own `HttpClient` interface
(`execute(HttpRequest)` and `executeAsync(HttpRequest)`), for a transport other than OkHttp or a test stub
(**java-testing**). Such a transport gets **neither** SDK timeout: its own limits are the only ones.

### Logging, and verifying on the wire

**There is no built-in logging.** To see what the SDK sends, put an interceptor on a client you pass. It
logs exactly what you print — nothing is redacted for you, and an API key can sit in the query string or a
header — so print the path, not the full URL, and never the `Authorization` header or a body that carries
card data, personal data or a credential:

```java
okhttp3.OkHttpClient okHttp = new okhttp3.OkHttpClient.Builder()
        .addInterceptor(chain -> {
            okhttp3.Request sent = chain.request();
            // The query can carry an API key: print the path only, or mask the query yourself.
            System.err.println("--> " + sent.method() + " " + sent.url().encodedPath());
            okhttp3.Response received = chain.proceed(sent);
            System.err.println("<-- " + received.code());
            return received;
        })
        .readTimeout(Duration.ofMinutes(10))
        .build();
```

**Run it on the first execution of any new call and inspect the output.** Path parameters are not checked
against the route, and a successful call returns only the deserialized body — never the request URL. So a
wrong verb or a mis-serialized path segment **compiles cleanly** and shows only as a runtime `404`/`422`.

Checklist for the first printed request:
1. the **verb** matches the operation (a `404` on a path you believe exists often means the wrong method);
2. the **path** is fully formed — an empty path parameter collapses to **nothing**, leaving a doubled slash
   (`/orders//authorize`);
3. each **path-param segment** is the value the API expects — for an enum that is its **wire value**
   (`value()`, frequently ALL-CAPS or lower-case), not the Java constant's name (see **java-models**);
4. the query parameters you set actually appear in the query string — check that they are present, without
   printing what a credential-bearing one carries.

Remove or silence the interceptor once verified.
