---
name: java-file-handling
description: Load before passing a file to an APIMatic-generated Java SDK operation or consuming a file it returns, together with `java-calling-endpoints`. Covers which BinaryContent builder to use, why an upload is never retried and cannot be sent twice, multipart file parts beside JSON and text parts, the file name and media type sent, who closes what on the sync and async clients, reading a download without leaking its connection, and binary error bodies.
---

# File handling on an APIMatic Java SDK

This applies to **any** APIMatic-generated Java SDK. Replace placeholders with the real names from the
SDK you are using: `{Api}Client` (the client), `{RootPackage}` (its root package, e.g. `com.example`),
`{group}` (the accessor of the operation's API group), `{operation}`, `{Op}Request`, `{Op}Exception`
and `{Model}`. The operation's page under the SDK map's `map/operations/` names each one.

**One type, at every position.** A raw binary request body, a multipart file part and a file the API
returns are all `BinaryContent`, from `{RootPackage}.core.models`; a part that takes several files is a
`List<BinaryContent>`. The request class's setter fixes where it goes — `.body(…)` for a raw body, the
part's own name such as `.file(…)` in a form — so you make exactly one choice: **where the bytes come
from**.

| Start with | Then, optionally | Then |
|---|---|---|
| `BinaryContent.builder(File)`, `builder(InputStream)` or `builder(byte[])` | `.fileName(String)`, `.contentType(String)` | `.build()` |

`BinaryContent` is `Closeable`, and `stream()`, `contentType()` and `fileName()` read it back.

## Start here

**Use `builder(File)`, in try-with-resources.** It streams the file rather than loading it, names a
multipart part after the file, and closing the `BinaryContent` closes the file the builder opened —
which the SDK does not do for you:

```java
try (BinaryContent file = BinaryContent.builder(new File("invoice.pdf"))
        .contentType("application/pdf")
        .build()) {
    {Model} result = client.{group}().{operation}({Op}Request.builder().file(file).build());
}
```

`builder(File)` opens the file at once and declares `IOException` for one it cannot open. Every
exception the call itself throws is unchecked (`java-error-handling`).

## Which builder

| Builder | Reach for it when | What it costs |
|---|---|---|
| `builder(File)` | the bytes are a file — **the default**; for a `java.nio.file.Path`, pass `path.toFile()` | opens the file when you call it; you close it |
| `builder(byte[])` | small, or built in memory with no file behind it | fully resident; sends no file name |
| `builder(InputStream)` | the bytes have no file behind them: a decompressing stream, another download, a socket | sent from the stream's current position, never rewound; sends no file name; closing the `BinaryContent` closes your stream |

## What every builder shares

- **Read once, never retried.** A request whose body is a `BinaryContent`, or a form with a file part,
  is never retried — not on a retryable status, not on a connection failure, whatever its method — and
  an OAuth 2.0 `401` is not re-sent with a new token. The failure reaches you as it happened
  (`java-configuration-resilience`).
- **Not re-sendable.** The SDK reads the content to its end and leaves it there, so passing the same
  `BinaryContent` to a second call sends what is left — for a file or a `byte[]`, **an empty body** —
  and that call can succeed. One built from a file you have already closed fails with
  `SdkConnectionException` ("Stream Closed"). Build a new `BinaryContent` for every call, retries of
  your own included.
- **Sent chunked.** The SDK never measures the content, so a binary body, and every form with a file
  part, goes out without a `Content-Length` (chunked on HTTP/1.1). No option changes that.
- **The upload counts against `timeout`.** The per-attempt `timeout` (default 100 s) runs from the send
  until the response headers arrive, so it includes writing the body. A large upload on a slow link
  needs a larger one; running out throws `SdkTimeoutException`, and nothing retries it.

## The file name, and the media type

**Every file goes out as `application/octet-stream`** unless you set `contentType(…)`, whatever media
type the API documents for it. If the server checks a body's or a part's `Content-Type`, set it
yourself.

**The file name is sent only in a multipart part**, as the part's `filename`; a raw binary body carries
none, whatever you set. `builder(File)` names the part after the file — its name alone, never its
directories — and `fileName(…)` replaces that name. `builder(byte[])` and `builder(InputStream)` send a
part with no `filename` unless you set one, and many servers read a part with no `filename` as a text
field rather than a file:

```java
BinaryContent content = BinaryContent.builder(bytes)
        .fileName("invoice.pdf")
        .contentType("application/pdf")
        .build();
```

## Multipart forms

A multipart operation's request class has one setter per part, named as the API names it; the
operation's page under `map/operations/` lists them. File parts take `BinaryContent`, the others
ordinary values:

```java
try (BinaryContent file = BinaryContent.builder(new File("scan.png")).contentType("image/png").build()) {
    {Model} result = client.{group}().{operation}({Op}Request.builder()
            .file(file)
            .metadata(metadata)
            .build());
}
```

- A part the API declares as JSON is sent as one `application/json` part, serialized as it would be
  in a JSON body. Any other part is sent as `text/plain`, unless the API declares another type: a
  scalar as its text, an object or a list flattened into several fields.
- A `List<BinaryContent>` part sends one part per file, all under the part's name. Close each of them.
- An optional part you leave unset is not sent.
- One file part is enough to make the whole form unretried and chunked.

## Who closes what

**You close every `BinaryContent`; the SDK closes none it is handed.** It reads an upload to its end
and leaves it open — the file `builder(File)` opened included, which stays open until you close it.
Closing a `BinaryContent` closes the stream inside it: that file, or the `InputStream` you passed. On
the synchronous client the upload has been read when the call returns, so try-with-resources around
the call is right.

On the **async client** the call returns before the body is sent. A `try` that closes the content when
the block that started the call ends can cut the upload off (`SdkConnectionException`, "Stream
Closed"), so close it when the future completes:

```java
BinaryContent file = BinaryContent.builder(new File("invoice.pdf")).build();
client.async().{group}().{operation}({Op}Request.builder().body(file).build())
        .whenComplete((result, failure) -> file.close());
```

## Reading a file response

An operation that returns a file returns `BinaryContent`, and `CompletableFuture<BinaryContent>` on the
async client. Its `stream()` is the response body, **not read yet**, and it holds the connection until
it is closed. Open it in try-with-resources:

```java
try (BinaryContent file = client.{group}().{operation}(request)) {
    Files.copy(file.stream(), Paths.get("report.pdf"), StandardCopyOption.REPLACE_EXISTING);
}
```

- **Closing is what releases the connection**, whether you read all of the body, part of it or none. A
  `BinaryContent` you never close keeps its connection. `close()` declares no checked exception and is
  safe to call twice.
- **Reading is plain `java.io`.** `stream()` is an `InputStream`, so its reads throw `IOException` — a
  checked exception, not an SDK one — out of your reading code, after the call has returned. A dropped
  connection is an `IOException` there, and a server that goes quiet for longer than `idleTimeout` a
  `java.net.SocketTimeoutException`. Put the boundary around the code that reads, not only the call.
- **Single-use.** The body is read once and never rewound.
- **The headers have already arrived**, so `contentType()` — the response's `Content-Type`, or
  `application/octet-stream` when it sent none — and `fileName()` — from its `Content-Disposition`, or
  `null` — are readable before you read a byte. ⚠️ `fileName()` is the server's text, unchecked: it can
  hold `/`, `..` or a drive letter, so reduce it to a safe base name before you use it in a path.
- **The `…AsResult` form** returns the same unread `BinaryContent` in `getResponse()`, which you still
  close, and adds the status code and the response headers (`getHeaders()`), which `BinaryContent`
  does not carry.
- **On the async client**, cancelling the future before it completes stops the call, and the SDK closes
  a `BinaryContent` that arrives after that; once it has completed, closing it is yours. Reading blocks,
  so read on a thread you own — `join()`, or `thenAcceptAsync` with your own executor — never in a
  plain `thenAccept`, which can run on the HTTP client's own thread.
- An `okhttp3.OkHttpClient` passed to `httpClient(…)` keeps its own read timeout (OkHttp's default is
  10 seconds) in place of `idleTimeout`.

## Binary error bodies

An error status never hands you a stream to close: the SDK reads an error body whole, releases the
connection and throws. Where the API declares a binary body for an error status, the operation's error
type has an accessor returning `Optional<ErrorByteContent>` — the map's **Error accessors** line names
it — and `ErrorByteContent`, from `{RootPackage}.core.errorresponse`, holds `bytes()`, a read-only
`ByteBuffer` of the body, beside `contentType()` and `fileName()`, each `null` when the server sent no
such header. Any status the API declares no type for lands on `rawError()` as `RawError`, whose
`bytes()` and `string()` read the body:

```java
try (BinaryContent file = client.{group}().{operation}(request)) {
    handle(file);
} catch ({Op}Exception e) {
    e.getError().errorByteContent().ifPresent(error -> {
        ByteBuffer body = error.bytes();
        String type = error.contentType();
        // TODO: handle the error body
    });
}
```
