---
name: java-error-handling
description: Load before writing any try/catch around a call on an APIMatic Java SDK, an exception-translation layer or error middleware — which exceptions reach your catch, the SdkException family, each operation's own exception and its typed error versus RawErrorException, reading status codes and error bodies, unwrapping a failed CompletableFuture, and the non-throwing …AsResult form.
---

# Error handling for an APIMatic Java SDK

This applies to **any** APIMatic-generated Java SDK. Replace placeholders with the real names from the
SDK you are using:

- `{Api}Client` — the client; `client.async()` returns its asynchronous twin, `{Api}AsyncClient`.
- `{RootPackage}` — the SDK's root package (e.g. `com.example`), used in `import`s.
- `{group}` — a group accessor on the client (`client.{group}()`); some operations sit on the client
  itself.
- `{operation}` — the operation's method; `{operation}AsResult` is its non-throwing twin.
- `{Op}Request` — its request class; `{Model}` — the type it returns.
- `{Op}Error` / `{Op}Exception` — its typed error class and the exception that carries it, both
  declared in one file under `{RootPackage}.errors`.
- `{body}` / `{Body}` — one `Optional` accessor on `{Op}Error` and the type it holds, and `{message}`
  the property of `{Body}` that carries the provider's message; `{status}` — a
  status-specific accessor holding a `RawError` (such as `noContent()`).
- `{ProviderException}` — your own exception type: a message, the status as an `Integer` (`null` when
  nothing answered) and the cause.

> **One skill, every error shape.** This file covers every error shape the SDK can have. Which ones
> YOUR SDK uses — which case each operation is, which `Optional` accessors its error declares — is on
> the operation's block in `map/operations/` or the contract sheet: **apply only the guidance that
> matches**. An API can be all Case B, nearly all Case A, or a mix.

Operation methods **throw on an error status** (for a non-throwing alternative, see the
**`…AsResult`** section below). What they throw depends on the operation — **two shapes**:

- **Typed error (Case A)** — the operation has an `{Op}Error` class under `{RootPackage}.errors`. It
  throws `{Op}Exception`, declared in the same file, whose `getError()` returns `{Op}Error`: one
  `Optional` accessor per error body the operation declares, plus the inherited `rawError()` for a
  status it does not declare.
- **`RawErrorException` (Case B)** — the operation has no error class. It throws the core's
  `RawErrorException`, whose `getError()` returns `RawError` *directly*: the status and the raw body,
  with no `Optional` accessors at all.

**Every exception the SDK throws is unchecked.** No operation declares `throws`, so the compiler never
tells you a call can fail and never asks for a `catch` — the guard is yours to remember, at every call
site.

### The `SdkException` family

Both exceptions are leaves of a small hierarchy. **Everything the SDK throws for a call extends the
abstract `SdkException`**, a `RuntimeException`, and every level adds the members its meaning needs:

```
SdkException (abstract)                  getMethod(), getRequestUri()   — the call that failed; every message starts with it
├─ ApiException (abstract)               getStatusCode(), getHeaders()  — the server answered
│  ├─ ApiErrorException (abstract)       getError(), errorAs(Class)     — an error status
│  │  ├─ {Op}Exception                   getError() → {Op}Error         — Case A, one class per operation
│  │  └─ RawErrorException               getError() → RawError          — Case B
│  └─ ResponseDeserializationException   —                              — a body (success OR error) did not match its declared type
├─ SdkConnectionException                —                              — no usable response: could not send, or the connection failed mid-read
│  └─ SdkTimeoutException                getTimeout()                   — an attempt, a body read or an event stream ran out of time
└─ AuthException                         getSchemeFailures()            — a required credential is not configured, a supplier returned none, or one could not be applied
```

Three rules follow from the shape, and the rest of this skill applies them:

- **Catch specific to general.** `ApiException` means *the server answered* (you have a status);
  `SdkConnectionException` means *it did not*; `SdkException` is *everything the SDK throws*. Java
  enforces the order — a `catch` of a subclass after its superclass does not compile — but not the
  coverage: a ladder that handles only `{Op}Exception` compiles and lets everything else through. See
  *Connection failures* below.
- **The raw cause is always `getCause()`** — kotlinx's `SerializationException` for a body that did not
  decode, the `IOException` of a failed connection, a `SocketTimeoutException` for a timeout, the token
  endpoint's own exception for an authentication failure — never the thing you catch.
- **Your own cancellation is never wrapped.** A `CompletableFuture` you cancelled fails with
  `java.util.concurrent.CancellationException`, which a `catch (SdkException …)` does not see.
  Interrupting a synchronous call is different: it throws `SdkConnectionException` (or `AuthException`
  while the SDK was obtaining an OAuth 2.0 token), and the thread's interrupt flag stays set.

Every message names the call with its query string stripped: `"GET https://host/path returned 404."`,
`"{call} failed: …"`, `"{call} received no response within 100 s."`,
`"{call} returned 200, but its body could not be read: …"`,
`"{call} requires the {Scheme} scheme, which is not configured."`. A log line therefore identifies the
failing call without a typed catch, and a query-string credential never reaches it.

`core` is **not** one package — don't assume `RawError` sits with the exceptions:

| package | holds |
| --- | --- |
| `{RootPackage}.core.exceptions` | the whole `SdkException` family, `ApiErrorException` and `RawErrorException` included |
| `{RootPackage}.core.errorresponse` | `RawError`, `ErrorByteContent`, and `ApiError`, the base of every `{Op}Error` |
| `{RootPackage}.errors` | each `{Op}Error` and, in the same file, its `{Op}Exception` |
| `{RootPackage}.core.models` | `ApiResult` |

A typed body's type lives wherever its kind puts it — a model in `{RootPackage}.models`, a oneOf or
anyOf in `.models.oneof` / `.models.anyof`, an enum in `.models.enums`, a binary body is the core's
`ErrorByteContent`, a text body a `String` or `Long`. Import every type you name in a declaration; a
lambda parameter (`ifPresent(body -> …)`) names none.

## Catch the exception

`{Op}Exception` and `RawErrorException` each add one member — `getError()`, typed for the operation —
to what they inherit: `getStatusCode()` and `getHeaders()` from `ApiException`, `getMethod()` and
`getRequestUri()` from `SdkException`, `errorAs(Class)` from `ApiErrorException`. So the HTTP status is
**always** on the exception, in both cases; what `getError()` *is* depends on the case (below).
`getHeaders()` is a case-insensitive, read-only `Map<String, List<String>>`.

**Catch the operation's own exception and read `getError()` straight off it.** The concrete type is
known right there at the `catch` (Case A: `{Op}Exception`; Case B: `RawErrorException`), so its
`getError()` is already typed. Do **not** catch the base `ApiErrorException` and probe `getError()` with
`instanceof`, casts or reflection: it compiles, but it is brittle glue that reinvents what a typed
`catch` gives you for free.

### Which exception does an operation throw?

Answer this from the contract sheet (grounded from the SDK map/source): the operation's block names
the error (`{Op}Exception` holding `{Op}Error` — Case A, or `RawErrorException` holding `RawError` —
Case B) and, for Case A, lists every `Optional` accessor with the statuses it maps from — no need to
open the error class at all.

In the source the same fact is in the `…AsResult` twin's return type, since no method declares
`throws`:

- `ApiResult<{Model}, {Op}Error> {operation}AsResult(…)` → the throwing form throws `{Op}Exception`
  (Case A).
- `ApiResult<{Model}, RawError> {operation}AsResult(…)` → it throws `RawErrorException` (Case B).

Equivalently, an `{Op}Error` file exists under `errors/` **only** for a Case-A operation. Guessing wrong
is only *sometimes* a compile-time error, and the direction that looks safe is the dangerous one. A
name that does not exist fails to compile — that guess the compiler catches. But Java accepts a
`catch` of any unchecked exception, thrown or not, so naming **another operation's** exception compiles
cleanly and then **never matches at runtime**: the exception sails past your typed `catch` — and lands
in a `catch (ApiException e)` if you have one, where `getStatusCode()` is still readable but the typed
body is not. Nor can you derive one name from the other: `{Op}Error` does not double an `Error` the
operation's name already ends in, while `{Op}Exception` keeps the whole name, so the exception of an
operation named `…Error` is `…ErrorException`. Take both names from the block; the compiler is not a check on this, and the base class
is a safety net, not a substitute.

### Case A — operation has a typed `{Op}Error`

Handling a Case-A error is a **two-step, source-driven** process — you cannot write the `catch` block
from memory:

1. **List *every* `Optional` accessor the operation's `{Op}Error` declares.** The operation's block
   already lists them, with the statuses each maps from; take them from the contract sheet. They are
   generated per operation — one per distinct error body — and their names come from the body's type.
   Expect a mix of:
   - **typed-body accessors** named after a model, a oneOf or anyOf, or a text body —
     `problemDetails()`, `validationErrors()`, `string()`, `long_()` (a Java keyword takes a trailing
     `_`);
   - **status-specific `RawError` accessors** — e.g. `noContent()`, returning `Optional<RawError>` for a
     status the API declares without a body;
   - a **binary body**, as `Optional<ErrorByteContent>` (`bytes()`, `contentType()`, `fileName()`);
   - the inherited **`rawError()`**, which every `{Op}Error` has.
2. **Read them as one `if` / `else if` chain, one branch per accessor, ending in `rawError()`.**
   Exactly one accessor is present for a given error: the one whose statuses matched, or `rawError()`
   for a status the operation does not declare. `{Op}Error` has no visitor, so the compiler does not
   check that you covered every accessor — a branch you leave out silently drops that response. And
   `rawError()` is **not** a catch-all: a status with a typed or status-specific accessor (a `422`
   validation payload, `noContent()`) leaves it **empty**. End the chain with it, or with an `else`, so
   an undeclared status is handled on purpose.

```java
import {RootPackage}.core.errorresponse.RawError;
import {RootPackage}.errors.{Op}Error;
import {RootPackage}.errors.{Op}Exception;   // declared in {Op}Error's file

try {
    {Model} response = client.{group}().{operation}(request);
    // use response
} catch ({Op}Exception e) {
    // e.getStatusCode() / e.getHeaders() are always here; the body is behind the accessors below.
    // ONE branch per Optional accessor {Op}Error declares — copy the exact names from the operation's
    // block. The names below are PLACEHOLDERS; yours are named after this operation's responses.
    {Op}Error error = e.getError();
    if (error.{body}().isPresent()) {
        {Body} body = error.{body}().get();               // e.g. problemDetails()
    } else if (error.{status}().isPresent()) {            // e.g. noContent(), a RawError
        System.err.println("HTTP " + e.getStatusCode());
    } else if (error.rawError().isPresent()) {            // a status the operation does not declare
        RawError raw = error.rawError().get();
        System.err.println("HTTP " + raw.getStatusCode() + ": " + raw.string());
    }
}
```

**Don't factor error-reading into a shared helper typed as `ApiErrorException`.** Its `getError()` is
the `ApiError` base, which has only `rawError()` — empty for every status the operation declares. A
helper like `String describe(ApiErrorException e)` therefore finds nothing for a typed status and falls
back to `e.getError().toString()`, a debug dump of the error's fields, not the provider's message. Read
the typed accessors **inside the per-operation `catch`**, where `{Op}Error` is known. Where shared code
genuinely must reach one, `e.errorAs({Op}Error.class)` returns it as an `Optional`, empty for any other
operation's error; reserve plain shared code for the `RawError` and transport fallback.

### Case B — operation throws `RawErrorException`

For operations with no `{Op}Error` (none under `errors/`), `getError()` **is** a `RawError` — there are no
`Optional` accessors; read the status and body straight off it:

```java
import {RootPackage}.core.errorresponse.RawError;
import {RootPackage}.core.exceptions.RawErrorException;

try {
    {Model} response = client.{group}().{operation}(request);
    // use response
} catch (RawErrorException e) {
    RawError raw = e.getError();                          // the error IS a RawError here
    System.err.println("HTTP " + e.getStatusCode());      // same value as raw.getStatusCode()
    System.err.println(raw.string());                     // the body, decoded as UTF-8
}
```

Case B needs no `{RootPackage}.errors` import. `RawError`'s public members are `getStatusCode()`,
`string()` and `bytes()`. Three cautions:

- It has **no JSON reader**. Parse `string()` with your own JSON library, and only when you know the
  body is JSON — a gateway or proxy can answer with HTML or plain text.
- `bytes()` is a **read-only** `ByteBuffer`: `bytes().array()` throws `ReadOnlyBufferException`. Copy
  it out with `buffer.get(new byte[buffer.remaining()])`.
- `toString()` prints the status and the body's length, not the body — log `string()` when you want
  the body.

## Result-style alternative — `{operation}AsResult` (no throwing)

Every operation has a **sibling method** named `{operation}AsResult` (next to the throwing
`{operation}`, same parameters), returning `ApiResult<{Model}, E>` from `{RootPackage}.core.models`. It
**does not throw** for an error status — the error is carried in the returned value instead. (`E` is the
same two-case shape as above: `{Op}Error`, or `RawError`.) It still throws everything that is not an
error status: `ResponseDeserializationException`, `SdkConnectionException`, `SdkTimeoutException` and
`AuthException`.

Unlike the throwing path, `ApiResult` exposes `getStatusCode()` and `getHeaders()` on *both* success and
failure — so this is the form to use when you need a 2xx's status code, rate-limit headers, or a
`Location` header. The other way to see them on the success path is an interceptor on an
`okhttp3.OkHttpClient` you pass to the client's builder (see **java-configuration-resilience**); on the
error path every `ApiException` already carries `getStatusCode()` and `getHeaders()`.

```java
import {RootPackage}.core.models.ApiResult;
import {RootPackage}.errors.{Op}Error;   // Case A only

// No try/catch for an error status — the …AsResult form returns the outcome instead of throwing.
ApiResult<{Model}, {Op}Error> result = client.{group}().{operation}AsResult(request);

if (result.isSuccess()) {
    {Model} response = result.getResponse().get();
    System.out.println("OK " + result.getStatusCode());   // result.getHeaders() is here too
} else {
    // The same error the throwing form's exception holds:
    //   Case A → {Op}Error (read its Optional accessors as above)
    //   Case B → RawError (read getStatusCode() / string())
    {Op}Error error = result.getError().get();
    System.err.println("HTTP " + result.getStatusCode());
}
```

**Test `isSuccess()`, never `getResponse().isPresent()`.** An operation that returns nothing has the
result type `ApiResult<Void, E>`, and its `getResponse()` is empty on success as well.

Other ways to consume it:

```java
// Fold to a value:
String summary = result.fold(response -> "ok", error -> "failed");

// Run a side effect on either outcome:
result.onSuccess(response -> System.out.println(response))
        .onFailure(error -> System.err.println(error));

// Bridge back to the throwing behaviour (the response, or throws {Op}Exception / RawErrorException):
{Model} value = result.responseOrThrow();
```

## Connection failures, and guarding every call

The `{Op}Exception` and `RawErrorException` catches above cover API errors only. No usable response —
host unreachable, DNS failure, dropped connection, timeout — throws **`SdkConnectionException`** or its
subclass **`SdkTimeoutException`** (`getTimeout()` is the limit that ran out), with the raw cause in
`getCause()`. A `catch ({Op}Exception e)` does not match them, and since they are unchecked nothing
reminds you; if it is your only guard, a connection failure escapes and takes down whatever was running
the call.

**Two failures surface after the call returns.** A drop while you read a returned `BinaryContent`
throws a raw `IOException` from your read (a `SocketTimeoutException` when the idle timeout runs out),
not `SdkConnectionException` — see **java-file-handling**. An event stream throws
`SdkConnectionException`, `SdkTimeoutException` or `ResponseDeserializationException` from its loop,
not from the call — see **java-event-streams**.

**Convert SDK failures to your own error type in one place.** If you wrap the SDK behind your own
abstraction (a client interface, a service, a repository), catch at that boundary and rethrow the same
error type you already use for API errors — so the rest of the code has a single failure type to handle
instead of several unrelated ones. Order the ladder as the hierarchy reads — leaves first, `SdkException`
last (Java refuses the reverse):

```java
// Keep the clauses the operations you call actually need — each operation's block names its case.
try {
    return client.{group}().{operation}(request);
} catch ({Op}Exception e) {                        // a Case A operation — typed error; getStatusCode() is on it
    // Carry the body's identity fields (the provider's own error code or name, any correlation id) —
    // the typed body is the only thing that carries them, and it does not outlive this catch. Carry
    // e.getStatusCode() alongside whichever accessor is present.
    {Op}Error error = e.getError();
    if (error.{body}().isPresent()) {
        throw new {ProviderException}(error.{body}().get().{message}() /* + identity fields */,
                e.getStatusCode(), e);
    }
    throw new {ProviderException}("HTTP " + e.getStatusCode(), e.getStatusCode(), e);
} catch (RawErrorException e) {                    // a Case B operation — no typed body, just the status
    // Carry the status. The boundary ladder below is the only place it can be read back, and a
    // status dropped here cannot be recovered anywhere downstream.
    throw new {ProviderException}("...", e.getStatusCode(), e);
} catch (ResponseDeserializationException e) {     // the server answered, the body did not match — see below
    throw new {ProviderException}(
            "The provider returned a response that could not be processed.", e.getStatusCode(), e);
} catch (SdkTimeoutException e) {                  // an attempt, a body read or a stream went silent
    // On a WRITE, this catch and the next mean the outcome is unknown: the write may still have
    // landed. Settle it at the write's call site, where its reference is in scope — see "A write
    // whose outcome is unknown" in java-configuration-resilience.
    throw new {ProviderException}("provider did not answer within " + e.getTimeout(), e);   // no status
} catch (SdkConnectionException e) {               // could not send / the connection failed (not a file you read later)
    throw new {ProviderException}("provider unreachable", e);   // no status — nothing usable answered
} catch (AuthException e) {                        // OUR credential is missing, its supplier returned none, or it could not be applied — see Notes
    throw new {ProviderException}("provider credentials missing or rejected", e);
}
// Do NOT catch CancellationException here: the caller's own cancellation is not a provider failure
// and the SDK never wraps it — let it propagate.
```

**Guard every call site, not just the ones that change data.** It is easy to wrap the calls that create
or modify something and overlook the calls that only read — especially reads that run automatically on
a routine path (loading a screen, a scheduled job, a startup or health check). A connection failure
during a read fails just as hard as one during a write. Wherever the SDK (or your wrapper) is called,
the caller must catch the failure and degrade in a way that fits — a fallback, a retry, a clear message
— rather than letting it escape. A call left unguarded next to one that is guarded is the one that
breaks.

## Async calls — the exception is the cause

An operation on `client.async()` returns a `CompletableFuture`, and a failed call completes it
exceptionally with **the same exception** the synchronous method throws. How it reaches you depends on
how you wait:

- `join()` throws `CompletionException`, and `get()` the checked `ExecutionException`, with the SDK's
  exception as `getCause()`. **A `catch ({Op}Exception e)` around `join()` never fires.**
- `exceptionally`, `handle` and `whenComplete` on the future the operation returned receive the
  exception itself; on a future derived from it (`thenApply`, `thenCompose`, …) they receive a
  `CompletionException` wrapping it. Unwrap before you test the type.
- A cancelled future throws `CancellationException` from `join()`, unwrapped.
- `{operation}AsResult` on the async client completes **normally** for an error status, with the
  failed `ApiResult`; only the other failures complete it exceptionally.

```java
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;

CompletableFuture<{Model}> future = client.async().{group}().{operation}(request);
try {
    {Model} response = future.join();
} catch (CompletionException e) {
    Throwable cause = e.getCause();                   // what the synchronous call would have thrown
    if (cause instanceof {Op}Exception) {
        {Op}Error error = (({Op}Exception) cause).getError();
    } else if (cause instanceof SdkConnectionException) {
        // no usable response — as in the ladder above
    }
}

// Or in a stage — unwrap first, since a derived stage wraps the failure:
future.thenApply(response -> response)
        .whenComplete((response, failure) -> {
            Throwable cause = failure instanceof CompletionException ? failure.getCause() : failure;
            if (cause instanceof SdkException) {
                // map it with the same ladder as the synchronous path
            }
        });
```

A future that nobody joins or handles drops its failure silently: every fire-and-forget call needs a
stage that reads the failure.

## Presenting failures at your boundary — coherent, distinct, leak-free

The catches above decide what you catch; this decides what the caller (an HTTP response, a UI layer,
another service) sees. Get this wrong and every failure looks the same, or an SDK message ends up on
the wire. Three rules, applied at the one boundary where you convert SDK failures into your own error
type:

**Handle each failure kind the same way everywhere.** Pick one mapping from failure kind → outcome and
apply the identical catch ladder at every call site — same order, same conversion. When the same kind
of failure (a validation rejection, say) becomes a different result on a different operation, callers
can't reason about it. One shared ladder, not per-call improvisation.

**Keep distinct failures distinct.** Your error type needs to carry something that separates "you sent
something invalid" from "the provider is down":

- **Every `ApiException` carries `getStatusCode()`** — Case A, Case B and
  `ResponseDeserializationException` alike — so a provider **4xx** the caller can act on can surface as
  that same **4xx**, and transport failures and unknowns as **5xx**.
- **A Case A body usually discriminates better** — its **identity fields**: the provider's error code or
  name, fine-grained issue codes, a correlation id (whether each is required is on the model).
  One accessor can cover several documented statuses, so carry both the body fields and
  `e.getStatusCode()`. Accessor names come from the body's type, so a guessed one fails to compile —
  take each from the operation's block.

Never collapse every failure into one blanket status (e.g. 502 for everything).

One ladder, in the single place where your error type becomes a caller-facing status. This is where the
discriminator you carried gets read back — a ladder with **no branch reading it** is incomplete, and is
the most common way this rule is lost. The status-keyed form (Case B):

```java
static int callerStatus({ProviderException} p) {
    Integer status = p.getStatusCode();                  // null when nothing answered
    if (status == null) {
        return 502;                                      // transport, timeout, credentials
    }
    // OUR credentials or OUR quota — the caller did nothing wrong and cannot fix it.
    if (status == 401 || status == 403) {
        return 502;
    }
    if (status == 429) {
        return 503;
    }
    // The provider rejected THE CALLER'S request — hand back the same status so they can act on it.
    if (status >= 400 && status < 500) {
        return status;
    }
    // Provider 5xx, or a success body that could not be read — no meaningful caller status.
    return 502;
}
```

When the discriminator is a body field rather than a status, the **same ladder keys on that field** —
the same your-fault / caller's-fault / unknown branches, different conditions (illustrative — your
provider's codes may be strings or numbers; use the ones it documents):

```java
static int callerStatusByCode({ProviderException} p) {
    String code = p.getCode();
    // OUR credentials or OUR quota — the caller did nothing wrong and cannot fix it.
    if ("AUTH_FAILURE".equals(code) || "RATE_LIMITED".equals(code)) {
        return 502;
    }
    // The provider rejected THE CALLER'S request — they can act on it.
    if ("INVALID_REQUEST".equals(code)) {
        return 400;
    }
    if ("NOT_FOUND".equals(code)) {
        return 404;
    }
    // A code you have not mapped yet — an unknown, not a caller error.
    return 502;
}
```

**Not every provider failure is the caller's fault.** An authentication or authorization failure
(`401`/`403`, or the equivalent body code) means *your* credentials are wrong, and a rate-limit failure
(`429`, or its code) means *your* quota is spent — passing either straight through tells the caller they
are unauthenticated or throttled when they are neither. Those belong in the 5xx bucket; validation,
conflict and not-found are the caller's to fix. And keep the default branch at 5xx: a status or code you
have not mapped is an unknown, not a caller error — the provider can add one without warning you.

**A body that does not match the model is a third failure kind — catch it and sanitize.** The SDK
throws **`ResponseDeserializationException`** — an `ApiException` (so `getStatusCode()` and
`getHeaders()` are on it) with kotlinx's `SerializationException` as `getCause()`. It is **not** an
`ApiErrorException`, so a ladder with only typed catches lets it through, and a generic handler that
writes `getMessage()` leaks the call's URL and the decoder's text, which can quote the body itself. It
fires on a success body — a oneOf or anyOf that matches none of its members included, since those are
closed (see **java-models**) — and on an error body that doesn't fit the operation's `{Op}Error`: then
your typed `catch` never fires, and there is no fallback to `RawError`.
Catch it at the same boundary with a caller-safe message, and **read `getStatusCode()` to tell the two
cases apart**: an unreadable **success** body is genuinely unknown (5xx); an unreadable **error** body
means the provider rejected the request and only the *detail* was lost — keep that status, or a
retrying caller keeps retrying something that can never succeed:

```java
try {
    return client.{group}().{operation}(request);
} catch (ResponseDeserializationException e) {
    // 2xx  → the outcome is unknown: the call may have succeeded and we cannot read the result.
    // else → the provider rejected the request; only the error DETAIL was lost. Keep the status.
    throw new {ProviderException}(
            "The provider returned a response that could not be processed.", e.getStatusCode(), e);
}
```

**Never map a parse failure onto a domain *absence*.** "I could not read the answer" is not "the
provider said no." It is tempting on a lookup — an unreadable body and a genuine miss both leave you
without a record — but they are different facts and only one of them is a *fact*. Where a lookup gates a
create, that conversion turns a corrupt response into a spurious create; more generally it produces a
confident wrong answer, which is worse than an error. If the operation's miss really is signalled by an
empty body, match on *empty*, not on *unparseable*.

Whatever converts SDK failures into your own type carries only a caller-safe message — never an SDK or
library exception's `toString()` or `getMessage()` on the wire.

**A successful reply can still hand you `null`.** An optional property the response leaves out reads
`null` from its getter — and unboxing one into a primitive (`int n = …` from an `Integer` getter)
throws `NullPointerException`. An absent required property, or a JSON `null` where the
model's type does not allow one — a list item or a map value included — throws
`ResponseDeserializationException`. Check the optional properties you depend on after the call, and
every object you reach them through (`x.y()` before `x.y().z()`).

## Notes

- A call can also throw `AuthException` (under `{RootPackage}.core.exceptions`) — a required credential
  is not *configured*, or a credential supplier *returned `null`*, so the call fails before anything is
  sent, naming the scheme, with an empty `getSchemeFailures()`; or a credential could not be *applied*.
  None of these is an API error. It is an `SdkException` (so it names the API call you made) but **not**
  an `ApiException`, so the typed catches above won't match it — give it its own clause, as the ladder
  does. `getSchemeFailures()` lists every failure: `getCause()` is the first, and any others are
  attached with `addSuppressed` (an SDK whose API composes schemes with OR, where none succeeded). The
  classic cause is an OAuth 2.0 token endpoint refusing the client credentials: the token endpoint's
  own `RawErrorException` (pointing at the token URL, with its status) is the **cause** inside the
  `AuthException`, not what your `catch` sees — so log `getCause()` to learn *why* authentication
  failed. See **java-authentication**.
- Retries run before anything is thrown. A request whose body is a `BinaryContent` or a form with a file
  part is never retried, and with the defaults only `GET`, `HEAD`, `PUT` and `OPTIONS` are — a `POST`,
  `PATCH` or `DELETE` is not retried even on a `429` or `503`; an OAuth 2.0 `401` is re-sent once with a
  new token on any method, a file upload excepted. A transport failure on a write leaves its outcome
  *unknown* — tell the caller that, not "it failed". See **java-configuration-resilience**.
- Some failures are not `SdkException`s, because they are your code's, not the call's: a call on a
  client that was closed throws `IllegalStateException`; `null` passed to a builder setter that does not
  take one throws `NullPointerException` at the setter; `BinaryContent.builder(File)` declares
  `IOException`, the one checked exception you meet, for a file it cannot open. Fix these; don't map
  them.
