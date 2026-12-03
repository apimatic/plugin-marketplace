---
name: java-calling-endpoints
description: Load before writing the first call to an operation on an APIMatic Java SDK, or when an operation's input or return type is unclear — finding the group that owns an operation, the per-operation request class and its staged builder, the …AsResult and async forms, response shapes and cancellation.
---

# Calling endpoints on an APIMatic Java SDK

This applies to **any** APIMatic-generated Java SDK. Replace placeholders with the real names from the
SDK you are using:

- `{Api}Client` — the client; `{Api}AsyncClient` — its asynchronous twin, which `client.async()` returns.
- `{RootPackage}` — the SDK's root package, used in `import` statements.
- `{group}` — a group accessor, called `client.{group}()`; `{Group}` is its class.
- `{operation}` — an operation's method; `{Op}Request` is its request class, `{Op}Error` its error type
  and `{Op}Exception` the exception that carries it.
- `{Model}`, `{Enum}` — a model class and an enum class; `{InnerModel}` is the class of a model member
  that holds another model, and `{resource}()` that member's getter.

Operations are **methods** on the client. Most are **grouped under an accessor** and called
`client.{group}().{operation}(…)`; an operation that belongs to no group sits **directly on the client**,
called `client.{operation}(…)`. The accessor, the exact operation name and its signature come from the
contract sheet (grounded from the SDK map/source) — operation names follow no fixed verb/resource
pattern, so take the real name from the sheet, never from memory.

## Method signature convention

Every operation has **two forms** on the client, and the same two on `client.async()`. All four take the
same single parameter, the request object, or none at all:

| Form | Returns | On an error status |
| --- | --- | --- |
| `client.{operation}(request)` | the response, `T` | throws `{Op}Exception` (holding `{Op}Error`), or `RawErrorException` (holding `RawError`) when the operation declares no error type |
| `client.{operation}AsResult(request)` | `ApiResult<T, E>` | returns the error in the result; `E` is `{Op}Error` or `RawError` |
| `client.async().{operation}(request)` | `CompletableFuture<T>` | completes the future exceptionally with the same exception |
| `client.async().{operation}AsResult(request)` | `CompletableFuture<ApiResult<T, E>>` | completes it with the result |

- **Every input travels on one request object.** Path, query and header parameters, the body, and the
  fields of a form all become members of `{Op}Request`. There are no flat arguments: you build the
  request with its staged builder and set each member by name.
- **The request has no default.** An operation that takes input always needs one, even when every member
  is optional — pass `{Op}Request.builder().build()`. An operation that takes **no** input has no
  parameter at all: `client.{operation}()`.
- **Request classes live in `{RootPackage}.requests`**, one package for every operation whatever its
  group. The name is normally `{Op}Request`, `{Op}` being the operation name in UpperCamelCase; where
  another type already owns that name it is `{Op}OperationRequest`. Take the real name from the
  operation's **Type sources** table — never assume it.
- **There are no per-call options.** No operation takes a timeout, a retry count, extra headers or a
  cancellation token: retries and timeouts are set once, on the client (see
  **java-configuration-resilience**), and a call is cancelled as *Cancellation* below says.
- **Return type** varies by operation — see [Reading the response](#making-the-call-and-reading-the-response).

## Building the request

`{Op}Request.builder()` asks for the required members first, one setter after another in a fixed order:
each setter returns the next stage, and only after the last required one do the optional setters and
`build()` appear. The map's **builder** line lists the required setters in that order, its **optional**
line the rest. Each member is one of four kinds, and the kind tells you what you owe it:

| Member | Meaning | You |
| --- | --- | --- |
| On the **builder** line (a `…Stage` interface in the source) | required, no default | **must** set it, in the order the builder asks — leaving one out does not compile |
| On the **optional** line, with a value in the builder (`private var pageSize: Int = 20`) | has a default | set it only to override; leaving it unset **sends the default** |
| On the **optional** line, typed `T?` in the source | optional, no default | leave it unset to omit it from the request |
| On neither line (`val x … get() = value` in the source) | a fixed value (`const`) | cannot set it — it is always sent |

```java
{Model} response = client.{group}().{operation}(
        {Op}Request.builder()
                .status({Enum}.SOME_CONSTANT)   // the required setters, in the order the builder asks
                .someFilterId(12345L)
                .page(1)                         // then the optional ones, in any order
                .perPage(100)                    // int or long per API — take the type from the class
                .build());
```

- **Setter names are camelCase Java names, not wire names.** `per_page` on the wire is `perPage(…)`. The
  wire keys appear only inside the generated method body, as `Param("per_page", request.perPage)` — read
  names off the request class, never off that list.
- **A setter whose type is not nullable throws `NullPointerException` on `null`**, at the call. Java sees
  `String` either way: only a member typed `T?` in the source takes `null`.
- **A numeric setter takes a literal of its own type.** `20L` against an `int` does not compile, and
  neither does `20` against an optional `Long` (a `Long?` in the source is a boxed `java.lang.Long` in
  Java) — write `20L`.
- **A JSON, plain-text or binary body is always the member `body`** (`body2` in the rare API that also has
  a parameter named `body`). An `application/x-www-form-urlencoded` or multipart form has **no** `body`:
  each form field is its own setter, and the SDK assembles the form itself.

## Files

A file is a `BinaryContent` (`{RootPackage}.core.models`): `BinaryContent.builder(…)` from a `File`, an
`InputStream` or a `byte[]`, then `.contentType(…)`, `.fileName(…)` and `.build()`. Only the `File` form
names the file; it opens the file at once, so it declares `IOException`. A binary body left without
`contentType` is sent as `application/octet-stream`, whatever media type the operation documents — set it
whenever the API expects a specific type. The SDK never closes or rewinds your stream, and never retries
a call that sends a file. See **java-file-handling**.

## Building request models

A JSON request body is an immutable model built with its own staged builder — no public constructor, no
setters on the built object. Its required members come first, in a fixed order; optional ones left unset
are omitted from the JSON. The body model is the type of the request's `body` member — a different type
from the request class itself — so take its exact name from the contract sheet (grounded from the SDK
map/source):

```java
{Model} body = {Model}.builder()
        .requiredProp(value)    // required members, in the order the builder asks
        .optionalProp(value)    // optional; leave unset to omit from the request
        .build();
```

A request body's **shape varies**: some are **flat** (scalar members directly on the model), others
**nest an inner model** (whose type the sheet likewise names). The contract sheet lists each model's real
required and optional members with their wire names. A nested body looks like:

```java
{Model} body = {Model}.builder()
        .{member}({InnerModel}.builder()
                .requiredProp(value)
                .optionalProp(value)
                .build())
        .build();
```

`toBuilder()` on a built model or request returns a builder holding a copy, for changing one value
without touching the original.

## Enums

Enums are classes, not Java `enum`s: use the constants (`{Enum}.SOME_CONSTANT`). You can send only a
constant — there is no constructor, and `{Enum}.lookup(value)` returns the constant for a wire value as an
`Optional`, empty for a value the SDK does not declare; it never builds one. See **java-models**.

## oneOf and anyOf, collections, and dates

Some members are not plain scalars: oneOf and anyOf types (created with a member's **factory**,
`{Union}.of{Member}(…)`, not a builder, and read through `Optional` accessors, `is{Member}()` or
`accept(visitor)`), `List` and `Map` collections, and dates (`OffsetDateTime` for a date-time,
`LocalDate` for a date). If a request member or response field is one of these, see **java-models** for
how to construct and read it.

## Making the call and reading the response

```java
{Model} response = client.{group}().{operation}(
        {Op}Request.builder().{pathMember}(pathValue).body(body).build());
```

> **Wrap the call in error handling — a non-2xx response *throws*, it is not signalled by the return
> value, and the exception is unchecked, so nothing forces a `catch`.** The bare call above shows only the
> happy path; on an API error it throws `{Op}Exception` or `RawErrorException`. Before writing a real
> call, **load `java-error-handling`** for how to wrap it — the `try/catch` shape and which exception to
> catch per operation — or use the non-throwing `{operation}AsResult` form, which every operation has.

**Each operation's return type varies** — the shape, and even the type's name, differ by operation. The
contract sheet names the return type and the inner fields to read (grounded from the SDK map/source);
handle it accordingly. A model's getters are named after its properties, with
no `get` prefix, and return `null` for an optional property the response lacks. The cases you'll meet:

- **An object that nests the resource** under a property. Unwrap that member:
  ```java
  {InnerModel} resource = response.{resource}();   // the getter holding the inner resource
  System.out.println(resource == null ? null : resource.someField());
  ```
- **The resource directly** — `{Model}`: use it as-is, nothing to unwrap.
- **A list or a map** — `List<{Model}>`, `Map<String, {Model}>`: iterate it, unwrapping each item too if
  the items are themselves nesting objects.
- **An object that nests a list** — a model whose single member is a `List<…>`. Read that member first,
  then iterate.
- **Nothing** — `void`: just call it. Its `…AsResult` form returns `ApiResult<Void, E>`, whose
  `getResponse()` is always empty, and its async form `CompletableFuture<Void>`.
- **A file** — `BinaryContent`: the call returns when the headers arrive, and the body is still on the
  open connection. Close it to free the connection, even if you never read it — open it in a
  try-with-resources block. Read it through `stream()`. `fileName()` comes from the server's
  `Content-Disposition` and may be `null`, so sanitize it before you use it as a path; `contentType()` is
  `application/octet-stream` when the server sent none. No per-attempt timeout bounds the read:
  `idleTimeout` (or the read timeout of an OkHttp client you passed) bounds each wait for data and throws
  `java.net.SocketTimeoutException` from your read, and a dropped connection throws a raw `IOException`
  from your read, not `SdkConnectionException`.
- **An event stream** — `EventStream<T>`: iterate it once, and close it. See **java-event-streams**.

## Cancellation

- **Async:** cancel the `CompletableFuture` the operation on `client.async()` returned —
  `future.cancel(true)`. The request in flight is cancelled, a wait before a retry ends, and no further
  attempt starts. `join()` then throws `java.util.concurrent.CancellationException`, which is not an
  `SdkException`. Cancel **that** future: on Java 8 a future derived from it, such as the one `thenApply`
  returns, does not pass a cancel back (from Java 9 it does). Completing the returned future exceptionally
  yourself, as Java 9's `orTimeout(…)` does, cancels the call the same way.
- **Sync:** a synchronous call has no cancel handle, so interrupt its thread. The call is not retried and
  throws `SdkConnectionException`, or `AuthException` when the interrupt came while the SDK was obtaining
  an OAuth 2.0 token, and the thread's interrupt flag stays set. On a platform thread an interrupt does
  not wake a thread blocked reading the socket: the call stops at OkHttp's next check, which can be after
  the headers have arrived, and the per-attempt timeout still bounds the wait.

There is no per-call timeout: to bound attempts, see **java-configuration-resilience**.

## Worked example — a list/GET call

```java
// Request class (illustrative) — requests/{Op}Request.kt, as Java sees its builder:
//   {Op}Request.builder().filter({Enum})                     the one required setter
//   optional:  .q(String)  .startDate(String)  .page(int)  .perPage(int)
//              (int or long PER API — check the class; page and perPage have defaults)

List<{Model}> results = client.{group}().{operation}(
        {Op}Request.builder()
                .filter({Enum}.SOME_CONSTANT)
                .q("search text")
                .perPage(20)    // literal must match the setter's type — 20L against an int does not compile
                .build());      // startDate is left unset and omitted; page keeps its default and is sent

for ({Model} item : results) {
    {InnerModel} resource = item.{resource}();
    System.out.println(resource == null ? null : resource.id());
}
```

> This operation returns a **list** directly, so you iterate and unwrap each item. Other operations nest
> the list inside an object (a model with one list member) — there you read that member first
> (`for ({Model} item : response.{items}())`), then iterate. Check the method's return type.

## Next

- Errors and status codes → **java-error-handling**
- Retries, timeouts, the base URL → **java-configuration-resilience**
- oneOf and anyOf, collections, dates, enums → **java-models**
- Uploads and downloads → **java-file-handling**
