---
name: "java-getting-started"
description: "PayPal Server SDK Java SDK identity and lookup layer — the Maven coordinates and how to add them, the root package and the packages the surface splits across, environments and servers, the auth pattern, the operation groups, where the SDK map lives, and which source file owns each contract fact. Load it before the first contract lookup for PayPal Server SDK Java SDK work. Java only; never load it for another language."
---

# Getting started with the PayPal Server SDK Java SDK

> **Lookup layer** for PayPal Server SDK Java SDK code: ground every contract fact here, in the SDK map and in the source files they name — never in recall — and carry those facts onto a contract sheet before you implement. `java-integrate-pay-pal-server-sdk` holds the workflow around it.

This page owns the SDK's *identity and surface* (the dependency, the packages, the operation groups, which file owns which fact). The API-agnostic companion skills own *usage* — `java-client-initialization`, `java-authentication`, `java-calling-endpoints`, `java-models`, `java-error-handling`, `java-configuration-resilience` and `java-testing`; load each at its step (see **Integration workflow**) and confirm names against the SDK source.

## SDK identity

| Fact | Value |
| --- | --- |
| API | PayPal Server SDK |
| Maven coordinates (what you depend on) | `com.paypalserversdk:pay-pal-server-sdk-sdk:1.11` — **not on Maven Central**; published to your local Maven repository from the copy in this plugin (see *Install*) |
| SDK source | `sdk/java/` inside this plugin — generated with it, nothing to clone |
| Version | `1.11` — re-verify this page after a version bump |
| Root package | `com.paypalserversdk` |
| Client | `PayPalServerSdkClient` (`src/main/kotlin/com/paypalserversdk/PayPalServerSdkClient.kt`), built only through `PayPalServerSdkClient.builder()…build()`; `AutoCloseable` |
| Async client | `client.async()` returns `PayPalServerSdkAsyncClient`: the same operations, each returning a `CompletableFuture` |
| Auth | 1 scheme, each a builder setter: `oauth2(…)` — required by the operations that name them |
| Environments | none — the client calls one set of base URLs |
| Servers | `default_` — overridden through `serverConfiguration(ServerConfiguration)` |
| Java floor | **Java 8** — the SDK is Kotlin compiled for Java 8, with a Java-facing API |
| Runtime dependencies | OkHttp · kotlinx.serialization · the Kotlin standard library — resolved with the SDK |
| Typing | every signature is typed and every model is immutable — **a compile error against this SDK is a real contract violation, not noise** |
| Surface | 40 operations in 5 groups · 390 model types · 40 request classes · 39 typed errors |

## Install — from the copy in this plugin

Publish the copy inside this plugin, at `sdk/java/` relative to the plugin root (the directory holding `skills/`), to your local Maven repository (`~/.m2/repository`). It is not published to Maven Central. Gradle builds it with a JDK 21 toolchain, and the classes target Java 8.

```bash
cd <plugin-root>/sdk/java/
sh gradlew publishToMavenLocal
```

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

**Confirm it resolves** before you rely on it — a build file that names the dependency is not proof the build can fetch it:

```bash
./gradlew dependencyInsight --configuration runtimeClasspath --dependency pay-pal-server-sdk-sdk
mvn dependency:tree -Dincludes=com.paypalserversdk:pay-pal-server-sdk-sdk
```

Run the one for your build tool. If it does not list `com.paypalserversdk:pay-pal-server-sdk-sdk:1.11`, the dependency is missing from the configuration the code compiles against, or a repository it needs is not declared.

Depend on it as a library. Do not copy its sources into your project or add the plugin's copy as a source directory — the next regeneration of this plugin, which replaces that directory wholesale, breaks the build.

## Packages — import each type from the one that declares it

Java re-exports nothing: import each type from the package that declares it. A type's package is its directory under `src/main/kotlin/`, so the map's **Type sources** path names it too.

| What you need | Package |
| --- | --- |
| The client, its async twin, the server configuration and the credential setters | `com.paypalserversdk` |
| Operation groups, and their async twins | `com.paypalserversdk.api`, `com.paypalserversdk.api.async` |
| Models | `com.paypalserversdk.models` |
| Enums | `com.paypalserversdk.models.enums` |
| Request classes, one per operation that takes input | `com.paypalserversdk.requests` |
| Typed error classes, each with the exception its operation throws | `com.paypalserversdk.errors` |
| Environments and per-server configuration | `com.paypalserversdk.servers` |
| `ApiResult`, `BinaryContent` and `EventStream` | `com.paypalserversdk.core.models` |
| `RawError` and the typed errors' base | `com.paypalserversdk.core.errorresponse` |
| The exceptions | `com.paypalserversdk.core.exceptions` |
| `RetryConfiguration` | `com.paypalserversdk.core.retry` |
| `HttpMethod` and the `HttpClient` interface | `com.paypalserversdk.core.http` |
| The credential classes | `com.paypalserversdk.core.auth.…`, each in its scheme's package |

## Server — one base URL

This SDK declares no environments, so the builder has no `environment(…)` setter. The client calls 1 server:

| Server | Base URL |
| --- | --- |
| `default_` | `https://api-m.sandbox.paypal.com` |

Consequences to state on every contract sheet that touches configuration:

- `serverConfiguration(ServerConfiguration)` overrides individual server URLs; the operation block's **Server** bullet, or the root page when there is one server, names the server an operation runs on.

## Auth pattern (one scheme)

**OAuth 2.0 client credentials (`Oauth2`).** Set `oauth2(OAuth2ClientCredentials.builder(clientId, clientSecret).build())` on the builder; the client requests and caches its tokens from `/v1/oauth2/token` on the `default_` server. When the builder sets none, the client reads `PAY_PAL_SERVER_SDK_OAUTH2_CLIENT_ID`, `PAY_PAL_SERVER_SDK_OAUTH2_CLIENT_SECRET` and `PAY_PAL_SERVER_SDK_OAUTH2_SCOPE` when it is built. Oauth 2.0 authentication

**Every credential an operation needs is required.** An operation whose credential is not configured throws `AuthException` before anything is sent; only an operation the spec also opens to anonymous callers goes out without it. A value set on the builder wins over its environment variable. `java-authentication` covers the composition rules and what a failed token request throws.

## Operation groups

5 groups, reached as `client.orders()`, `client.payments()`, `client.subscriptions()`, `client.transactionSearch()` and `client.vault()`. Each group has an async twin on `client.async()` whose operations have the same names and parameters and return a `CompletableFuture` — state that once on the sheet rather than a row per async operation. `sdk-map.md`'s **Operations — by group** table links each group's page (`map/operations/<Group>.md`), one block per operation.

## SDK map — look up first, open the source file second

The SDK ships a generated map at its **root** — the directory holding `build.gradle.kts`, the `src/main/kotlin/` tree, and these two entries:

- **`sdk-map.md`** — the index: the client's builder setters and the retry settings, the error model (the operation's own exception or `RawErrorException`, and `ApiResult`), where models, requests and errors live, servers and auth, and links to the operations pages.
- **`map/operations/<Group>.md`** — one block per operation: verb and route, its server and credential, the Java signature, the request builder's setters, the `…AsResult` twin, the error type with the status each accessor maps from, and a **Type sources** table naming the file of every type it mentions.

**Adding the dependency does not give you the map.** The artifact carries compiled classes, so `sdk-map.md` and `map/operations/` live only in the SDK's own source tree, which **ships in this plugin** at `sdk/java/`, beside the source the artifact you published was built from, in lockstep with the code the map describes — there is nothing to clone.

Confirm the map comes from the release you depend on before you read anything out of it: the copy in this plugin was generated in the same pass as these skills; if the plugin has been updated since you published it, run `sh gradlew publishToMavenLocal` in `<plugin-root>/sdk/java/` again so your local Maven repository matches it. A map read from any other release describes code you do not have.

Every `Source` path on the map is relative to that SDK root, so `src/main/kotlin/com/paypalserversdk/PayPalServerSdkClient.kt` opens as written from there.

**The map is the locator; the source files are the shapes.** Read the map first — an operation's signature, route, builder setters and return types, the client's setters, the members of `ApiResult` and `RawError`, each operation's error type with the status each accessor maps from, server and auth wiring, and which file declares a type are all answered there; don't open a file for them. Open the one file the map names only for what it leaves out: a model's properties, an enum's constants, a property's wire name. The map says so itself — *"Shapes live only in the source … Never grep for a type."*

**Meaning is not on the map.** When what to pass depends on semantics — values a property accepts beyond its type, a rule that couples two properties, what a defaulted setter selects — read the operation's KDoc in `src/main/kotlin/com/paypalserversdk/api/<Group>.kt` (or `src/main/kotlin/com/paypalserversdk/PayPalServerSdkClient.kt` where operations sit on the client) and its entry in `api-reference.md` at the SDK root before writing the sheet row, and record what you found — even for a value you think you know.

`sdk-map.md` carries the invariants every operation block assumes, so load it before any `map/operations/` page; the pages are written to be read beside it.

## Contract facts — the map first, then the source file

For everything the map leaves out, and the full body behind a map row, read the one file that owns the fact **in the SDK source you reached**, from the root the map's paths are relative to. **If you have not reached the source, do that first** — see *SDK map* above; until then mark the fact `UNVERIFIED` and say what would settle it rather than answering from memory:

| Question | File |
| --- | --- |
| The client's builder setters | `src/main/kotlin/com/paypalserversdk/PayPalServerSdkClient.kt` |
| A server's base URLs and template variables | `src/main/kotlin/com/paypalserversdk/servers/<Server>ServerConfiguration.kt` |
| The credential schemes and their environment variables | `src/main/kotlin/com/paypalserversdk/AuthSchemes.kt` |
| An operation's request builder: its stages and optional setters | `src/main/kotlin/com/paypalserversdk/requests/<Operation>Request.kt` |
| An operation's error type and the exception it throws | `src/main/kotlin/com/paypalserversdk/errors/<Operation>Error.kt` |
| A model's properties, wire names and builder | `src/main/kotlin/com/paypalserversdk/models/…/<Model>.kt` |
| `ApiResult` | `src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt` |
| `RawError` | `src/main/kotlin/com/paypalserversdk/core/errorresponse/RawError.kt` |
| `RawErrorException` | `src/main/kotlin/com/paypalserversdk/core/exceptions/RawErrorException.kt` |
| `RetryConfiguration` and its defaults | `src/main/kotlin/com/paypalserversdk/core/retry/RetryConfiguration.kt` |

**Read scoped.** These files carry long KDoc; `grep -n` for the symbol and read the surrounding lines rather than whole files. Never quote KDoc's design rationale onto a contract sheet — the sheet carries facts an implementer must obey, not the reasoning behind them.

Keep lookups cheap:

- Collect the contracts for **every** in-scope operation in **one** pass — signature, builder stages, wire names, the error type, enum constants — onto the contract sheet, then implement from it; never re-open a file for a fact the sheet carries.
- Expand a model's properties only where the task sets or reads them.
- If a name here fails to compile, re-read the file the table names and report the drift; never patch around it from memory.

## Integration workflow — load the companion skill at each step

Before you write the code for each step, load the named companion skill — even if you have already read the relevant source file; it owns the traps the signature hides. A typical integration reaches them in this order:

1. **Client construction & lifetime** — load **java-client-initialization** before you write the client's `builder()` chain.
2. **Authentication** — load **java-authentication** before you set credentials.
3. **Calling an endpoint** — load **java-calling-endpoints** before the first `client.<group>().<operation>(…)` call.
4. **Models** — load **java-models** the moment a request or response member is not a plain string or number: an enum is a class of constants, not a Java `enum`, and a oneOf or anyOf is built through a factory and read through a visitor.
5. **Error handling** — load **java-error-handling** before you write any `try`/`catch`.
6. **Configuration & resilience** — load **java-configuration-resilience** when you set the environment, a server URL, retries, timeouts, the HTTP client or the clock.
7. **Testing** — load **java-testing** before you stub the SDK.

## What a contract sheet must carry for this SDK

Beyond the usual signatures and model properties, a Java sheet is incomplete without these, because each one is a decision the implementer cannot make correctly from the signature alone:

1. **Sync or async** — `PayPalServerSdkClient` or `client.async()`, where the one client is held, and where it is closed.
2. **The builder stages** of each operation's request: the required setters in their fixed order, then the optional ones. An operation without input takes no request.
3. **Optional vs required** for every model property the task reads: an optional one returns `null` when the value lacks it.
4. **The error type of each operation**: the exception it throws and the `Optional` accessors of its error, with the statuses each maps from, or `RawErrorException` — from the operation's block in `map/operations/`.
5. **That a decode failure throws `ResponseDeserializationException`**, not the operation's exception, in both forms; the `…AsResult` twin throws it too. Any sheet row for a call whose result is used must name the properties the implementer has to check.
6. **Retries are on by default** — the sheet says whether this integration keeps, tunes (`retry(…)`) or disables them (`RetryConfiguration.disabled()`); a write is retried only when its method is in `httpMethodsToRetry`.
7. **What limits a whole call.** `timeout` limits each attempt and `idleTimeout` each wait for data; nothing limits a whole call (`java-configuration-resilience`). With the async client, state the budget and the one place it is enforced; in synchronous code, say there is none.
8. **The base URLs** — the servers the client calls, and any `serverConfiguration(…)` override.
9. A **REQUIRED READING** block naming the `java-*` companions that govern the steps, with `MUST load` pointers.

