---
name: java-client-initialization
description: Load before constructing an APIMatic Java SDK client, holding it in an application (a singleton or a container-managed bean), or writing the factory that builds it — the client builder and its setters, client lifetime and close(), the OkHttp client it owns or borrows, choosing the server, and the async twin.
---

# Initializing an APIMatic Java SDK client

This applies to **any** APIMatic-generated Java SDK. Replace placeholders with the real names from the
SDK you are using:

- `{Api}Client` — the single public client class (e.g. `FooClient`).
- `{Api}AsyncClient` — its asynchronous twin, which `client.async()` returns.
- `{RootPackage}` — the SDK's root package, used in `import` statements (e.g. `com.example`). This can
  differ from the Maven coordinates (you depend on the coordinates but `import` the package).
- `{group}`, `{operation}` — a group accessor (`client.{group}()`) and an operation's method.
- `{ENVIRONMENT}` — one of the `ServerEnvironment` constants, when the API declares environments.
- `{API}_…` — the SDK's environment variables, `{API}` being the SDK name in upper snake case.

The SDK's source is Kotlin compiled for Java 8; every signature here is what Java code sees.

## Shape of the client

APIMatic Java SDKs expose **one public client class**, built only through its builder. It has no public
constructor, so `new {Api}Client(…)` does not compile:

```java
{Api}Client client = {Api}Client.builder()
        // every setter is optional; one left out keeps the default named here
        .environment(ServerEnvironment.{ENVIRONMENT})   // only when the API declares environments
        .serverConfiguration(serverConfiguration)       // per-server base URLs; default: the API's
        .retry(RetryConfiguration.builder().build())    // retries and the timeout per ATTEMPT (100 s)
        .idleTimeout(Duration.ofMinutes(10))            // longest wait for data, the headers included
        .clock(Clock.systemUTC())                       // OAuth token expiry, Retry-After dates
        .httpClient(okHttpClient)                       // your own okhttp3.OkHttpClient; default: none
        // + one setter per auth scheme the API declares, and for a static credential a
        //   …Provider(Supplier<…>) twin asked on every request (see java-authentication)
        .build();
```

Operations hang off **group accessors** (`client.{group}().{operation}(…)`) or sit directly on the client
(`client.{operation}(…)`). Take them from the contract sheet (grounded from the SDK map/source), not a
decompiled view of the jar — see `java-calling-endpoints`. The map's **Getting a client** table lists
every setter of this SDK's builder with its parameter type.

- `httpClient(okhttp3.OkHttpClient)` and `httpClient(HttpClient)` (the SDK's own transport interface, in
  `{RootPackage}.core.http`) replace each other: the last one set wins.
- `build()` throws `IllegalArgumentException` for a negative `idleTimeout`; `Duration.ZERO` removes the
  limit.
- There is no logging, hook or header setter. To observe or change requests, add an interceptor to an
  `okhttp3.OkHttpClient` you pass (below).

**java-configuration-resilience** covers `retry`, both timeouts, `serverConfiguration` (including
**overriding the base URL**) and the transport.

## Direct instantiation

```java
import {RootPackage}.{Api}Client;
import {RootPackage}.servers.ServerEnvironment;   // not in the root package

{Api}Client client = {Api}Client.builder()
        .environment(ServerEnvironment.{ENVIRONMENT})   // pick the environment your API exposes
        // ...set the credential your API uses, or leave it out and set its {API}_* environment
        //    variable instead (see java-authentication)
        .build();
```

### Client lifetime

**Build one client and share it.** It is safe to call from many threads at once, and `build()` creates
everything it holds:

- its own OkHttp client — a connection pool and a dispatcher — unless you pass one;
- the auth schemes, which read the `{API}_*` environment variables **once, now**; for OAuth 2.0 the
  scheme holds the access-token cache, so a fresh client starts with an empty cache and **pays a token
  request on its first call**;
- the retry settings.

A client built per request pays a new connection pool, a new TLS handshake and, for OAuth 2.0, a new
token on every call. Reuse one client for the application's lifetime; build per request only where
credentials genuinely differ per request, and expect those costs.

**Close it when the application stops.** `{Api}Client` is `AutoCloseable`. `close()`:

- refuses every later call: one made after `close()` throws `IllegalStateException`, which is not an
  `SdkException`, so a `catch (SdkException e)` does not see it;
- shuts down the dispatcher of the OkHttp client the SDK built and evicts its pooled connections;
- never closes an `okhttp3.OkHttpClient` or `HttpClient` you passed — that one is yours to shut down.

In a short program, open the client in a try-with-resources block. This matters after an async call:
OkHttp's dispatcher threads are not daemon threads, so an unclosed client keeps the JVM running for up
to a minute after `main` returns.

```java
try ({Api}Client client = {Api}Client.builder().build()) {
    // calls
}
```

### Passing your own OkHttp client

Pass an `okhttp3.OkHttpClient` for a proxy, an interceptor, TLS settings or a dispatcher of your own. The
SDK sends through a copy of it that shares its connection pool and dispatcher, with OkHttp's own
connection retries turned off (the SDK retries itself).

**Set its read timeout.** `idleTimeout` does not reach a client you pass: its own read timeout applies
instead, and OkHttp's default is **10 seconds** against the SDK's 10 minutes, so a slow response, a
download or an event stream fails after 10 s of silence. The per-attempt `timeout` from `retry(…)` still
applies.

```java
okhttp3.OkHttpClient okHttpClient = new okhttp3.OkHttpClient.Builder()
        .readTimeout(Duration.ofMinutes(10))   // what idleTimeout would have been
        .build();

{Api}Client client = {Api}Client.builder().httpClient(okHttpClient).build();
```

## Choosing the server / base URL

Select the environment with `environment(ServerEnvironment.{ENVIRONMENT})` — `ServerEnvironment` is a
Java `enum` in `{RootPackage}.servers` with one constant per environment (e.g.
`ServerEnvironment.PRODUCTION`, or region constants). Leaving it out selects the API's default
environment, and the setter exists only when the API declares environments. Base-URL and
template-variable overrides go through `serverConfiguration(ServerConfiguration)`, one member per server
and, under it, one per environment when the API declares environments — NOT through `environment` — see
**java-configuration-resilience**.
The constants, servers and template variables come from the contract sheet (grounded from the SDK
map/source).

## The async twin

`client.async()` returns `{Api}AsyncClient`: the same groups (`client.async().{group}()`) and operations,
each returning a `CompletableFuture`. It is a view of the same client, not a second one — it shares the
transport, the credentials, the token cache and the retry settings, returns the same instance on every
call, and has no `close()` of its own: closing `{Api}Client` closes it too. `sync()` returns the client it
came from.

```java
import {RootPackage}.{Api}AsyncClient;

{Api}AsyncClient asyncClient = client.async();
```

- A failed call completes the future exceptionally with the exception the synchronous method throws:
  `join()` throws `CompletionException` with it as the cause (`get()` throws `ExecutionException`).
- **Concurrency is capped by OkHttp.** On the OkHttp client the SDK builds, OkHttp runs at most **5
  async calls per host and 64 in all**; the rest wait in its queue, and each one's per-attempt `timeout`
  is already running while it waits. Synchronous calls do not count against that cap. To run more at
  once, pass an `okhttp3.OkHttpClient` whose `Dispatcher` allows more (`setMaxRequestsPerHost(…)`), and
  set its read timeout as above.
- A stage you attach without an executor (`thenApply`, `thenAccept`) runs on OkHttp's thread when the
  response arrives, and the call holds its place under that cap until the stage returns. Do blocking
  work in the `…Async(…, executor)` forms.

## Wiring it into an application

The SDK ships no integration for a dependency-injection container; the client is a plain object you
build and hand out.

- **Build it once, at startup**, after your configuration is loaded — the environment variables are read
  by `build()`, not later — in one factory method, and give that one instance to every component that
  calls the API: constructor injection, a singleton bean, or a field of your application object. Hand out
  `client.async()` where the calling code is asynchronous.
- **Close it at shutdown, never per request.** A container that manages the client as a singleton
  usually closes an `AutoCloseable` singleton when it stops — confirm yours does; otherwise close it from
  your own shutdown path.

```java
import {RootPackage}.{Api}Client;
import {RootPackage}.core.retry.RetryConfiguration;
import java.time.Duration;

public final class {Api}ClientFactory {
    private {Api}ClientFactory() {}

    public static {Api}Client create() {
        return {Api}Client.builder()
                // SET THIS on a request path. Default 100 s, and it bounds one ATTEMPT
                .retry(RetryConfiguration.builder().timeout(Duration.ofSeconds(10)).build())
                // .environment(…), .serverConfiguration(…), credentials
                .build();
    }
}
```

### A second client with different settings

For a second instance with different settings — a different credential, a shorter timeout, retries off
for writes — build a second client and hand it out under a name of its own (a qualifier in your
container, or a wrapper type). By default each client builds its own connection pool and holds its own
token cache. To share connections, build both over one OkHttp client you own:

```java
okhttp3.OkHttpClient shared = new okhttp3.OkHttpClient.Builder()
        .readTimeout(Duration.ofMinutes(10))   // idleTimeout does not reach a client you pass
        .build();

{Api}Client reads = {Api}Client.builder().httpClient(shared).build();
{Api}Client writes = {Api}Client.builder()
        .httpClient(shared)
        .retry(RetryConfiguration.disabled())   // PUT is retried by default; POST, PATCH and DELETE are not
        .build();
```

At shutdown, close both clients, then shut the OkHttp client down yourself, since neither client will:

```java
reads.close();
writes.close();
shared.dispatcher().executorService().shutdown();
shared.connectionPool().evictAll();
```

## Next

- Configure authentication → **java-authentication**
- Make your first call → **java-calling-endpoints**
- Tune retries/timeouts/base URL/transport → **java-configuration-resilience**
