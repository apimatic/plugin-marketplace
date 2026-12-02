---
name: "java-authentication"
description: "Load before wiring credentials into the PayPal Server SDK Java SDK client, or when a call throws AuthException or comes back 401/403. Covers OAuth 2.0 client credentials: the credential each scheme takes, the builder setter it goes on, the environment variable that fills it when unset, and a startup check that fails fast on a missing secret."
---

# Authenticating the PayPal Server SDK Java SDK client

This API authenticates with OAuth 2.0 client credentials. Each scheme is a **setter on `PayPalServerSdkClient`'s builder**; set the ones below, then build the client (see `java-client-initialization`).

| Scheme | Setter on `PayPalServerSdkClient.builder()` | Credential |
| --- | --- | --- |
| OAuth 2.0 — client credentials (machine-to-machine) | `oauth2(…)` | `OAuth2ClientCredentials` |

**That table and the environment variables below are the entire authentication surface of this SDK.** `com.paypalserversdk.core.auth` also holds scheme classes this API does not use, so read what is configurable off the setters above rather than off that package.

## OAuth 2.0 — client credentials (machine-to-machine)

**API Provider Notes:**

> Oauth 2.0 authentication

```java
import com.paypalserversdk.core.auth.oauth2.OAuth2ClientCredentials;

PayPalServerSdkClient client = PayPalServerSdkClient.builder()
        .oauth2(OAuth2ClientCredentials.builder("CLIENT_ID", "CLIENT_SECRET")
                .scope("...")   // optional
                .build())
        .build();
```

The SDK requests the token from `/v1/oauth2/token` on the `default_` server and caches it, requesting a fresh one when it expires; on a `401` it drops the cached token, requests a new one and re-sends the call once (the upload exception is under **Token caching & refresh**). The token request carries the client id and secret as HTTP Basic credentials.

## Token caching & refresh

- Tokens are cached in memory, **per client instance** (`client.async()` shares the cache), and reused until **30 s** before they expire — or half their lifetime before, when that is shorter. Concurrent calls that need a token wait for one request rather than sending their own.
- **`oauth2(…)` mints one token per scope set.** An operation that declares scopes gets a token requested with exactly those scopes (the SDK map's **Auth** bullet lists them); operations that declare none share one token requested without a scope.
- **Nothing here refreshes**: when a token expires the whole grant runs again, and a `refresh_token` in the response is ignored — do not infer refresh behaviour from what the provider returns.
- On `401`, the rejected token is dropped, a new one is obtained and the failing request is **re-sent once**, whatever its method — not counted as a retry, so it happens under every retry setting, `RetryConfiguration.disabled()` included; a second `401` is thrown to you. A request whose body is a `BinaryContent` or a form with a file part is not re-sent, but its `401` still drops the cached token, so the next call recovers.
- A token request is a `POST`, so the default retry settings never retry it; it is retried only when `httpMethodsToRetry` on `RetryConfiguration` includes `POST`.

Setting `scope(…)` on the credentials replaces the behaviour above with one token requested with that value for every operation.

⚠ **If the token response omits `expires_in`, the SDK treats the token as never expiring**: it is cached for the client's lifetime and replaced only after a `401`, so a token revoked server-side keeps being sent until a request fails with it — a failure the one re-send above recovers, at the cost of a round trip.

## Environment variables

A credential the builder does not set is read from an environment variable when the client is built — the SDK name in upper snake case, the setter name in upper snake case, and for a multi-member credential the member:

| Builder setter | Environment variables |
| --- | --- |
| `oauth2(…)` | `PAY_PAL_SERVER_SDK_OAUTH2_CLIENT_ID`, `PAY_PAL_SERVER_SDK_OAUTH2_CLIENT_SECRET`, `PAY_PAL_SERVER_SDK_OAUTH2_SCOPE` (optional) |

- A value set on the builder always wins over the environment.
- A variable that is unset, empty or whitespace counts as not configured; any other value is used as it is, untrimmed.
- A multi-member credential is used only when every required variable is set. If some are missing the credential stays unconfigured; building the client never throws, and a call that requires that credential fails before anything is sent.
- Variables are read once, when the client is built. Changing them afterwards has no effect on an existing client.

## ⚠ Missing credentials must stop the app from starting

⚠ **Configure nothing and the first call that needs the credential throws.** A credential that nothing fills — the builder or an environment variable — fails the call with `AuthException` before anything is sent, naming the scheme. That is a request-time failure for a deployment fault: catch it at startup instead.

**Validate at startup and refuse to boot.** Read the credentials into your own settings before the client is built — `settings` below stands for wherever your app reads its configuration — and stop the process when one is missing:

```java
String clientId = settings.get("PAY_PAL_SERVER_SDK_OAUTH2_CLIENT_ID");
if (clientId == null || clientId.trim().isEmpty()) {
    throw new IllegalStateException(
            "PAY_PAL_SERVER_SDK_OAUTH2_CLIENT_ID is not configured. Set it in the environment or your secret store "
                    + "before starting the app.");
}
```

In a Spring Boot application, a `@ConfigurationProperties` class annotated `@Validated`, with `@NotBlank` on each credential, fails the same way while the context starts, before the app serves anything.

**If the SDK's environment variables supply the credential**, check the variable itself with the same guard before the client is built — the **Or environment variable** column below names it.

Three rules for the message it fails with:

- **Name the missing setting**, so the operator knows what to set — `"PAY_PAL_SERVER_SDK_OAUTH2_CLIENT_ID is not configured"`, not `"authentication failed"`.
- **Never echo the value**, present or absent — no length, no prefix, no masked form. A "configured: AC1234…" line is a secret in a log.
- **Do not fall back to a default, a placeholder, or an unauthenticated client.** Booting degraded hides the fault and pushes it to the first caller.

Check every value the schemes actually need. For this SDK that is:

| Value to validate | Feeds builder setter | Or environment variable |
| --- | --- | --- |
| `clientId` | `oauth2(…)` | `PAY_PAL_SERVER_SDK_OAUTH2_CLIENT_ID` |
| `clientSecret` | `oauth2(…)` | `PAY_PAL_SERVER_SDK_OAUTH2_CLIENT_SECRET` |

## Notes

- Set credentials on the builder **before** `build()`. The client's configuration is fixed once it is built, and no call takes credentials of its own. New OAuth 2.0 credentials need a new client.
- Keep secrets out of source — load them from the environment, a secret store, or your framework's configuration instead of hardcoding — or leave the setter uncalled and let the SDK read its environment variable (see **Environment variables**).

