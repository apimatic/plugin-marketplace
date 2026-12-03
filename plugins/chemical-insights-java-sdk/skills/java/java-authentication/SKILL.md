---
name: "java-authentication"
description: "Load before hunting for an auth setting on the Chemical Insights APIs - CI-API Java SDK client, or when a call unexpectedly comes back 401/403: the client's builder has no credential setters at all."
---

# Authenticating the Chemical Insights APIs - CI-API Java SDK client

**`ChemicalInsightsApIsCiApiClient`'s builder has no credential setters at all** — the Chemical Insights APIs - CI-API Java SDK has nothing to set and no scheme to configure. Build the client as `java-client-initialization` describes and call operations directly.

`com.chemicalinsightsapisciapi.core.auth` still holds scheme classes; its presence is **not** evidence of an auth setting you have missed.

## Operations that need no credentials

Every operation on this API is public and sends no credential. Build the client and call them directly.

## Notes

- There are no credentials to set, and no secret to keep out of source — see `java-client-initialization` for building and sharing the client.

