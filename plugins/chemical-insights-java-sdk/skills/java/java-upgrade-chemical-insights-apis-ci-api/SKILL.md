---
name: "java-upgrade-chemical-insights-apis-ci-api"
description: "Upgrading existing Java code to a new version of the Chemical Insights APIs - CI-API Java SDK — a dependency version bump on code that already calls Chemical Insights APIs - CI-API. Load it before editing any file for the upgrade; it sets the upgrade workflow, the companion skill to load for each kind of change, and how to find the changes that still compile. Java only; never load it for another language."
---

# Chemical Insights APIs - CI-API Java SDK — Upgrading to a new SDK version

An upgrade skips the plan-first flow in `java-integrate-chemical-insights-apis-ci-api` (no `chemical-insights-apis-ci-api-planner`, no `chemical-insights-apis-ci-api-plan.md`). Work through these steps in order.

## 1. Find every change your code meets

The compiler shows only the members whose type changed or that were removed, and a builder stage that was added, dropped or reordered. Other changes compile and still break the code: a default changed, an enum constant added or dropped (an open enum still holds the old value, under `known()`'s `_UNKNOWN`), a wire name (`@SerialName`) changed, a property that became optional and now returns `null`. This SDK's models carry no length, range or pattern limits, so a limit the API added or tightened never shows in the diff; the provider refuses the request at runtime.

- Get both versions: the SDK source at both tags, or both published sources jars. Listing members from them is inspection.
- Print every changed line of every model and request class in one command, and read all of it:

  ```
  git diff -U0 <old-tag> <new-tag> -- src/main/kotlin/com/chemicalinsightsapisciapi/models/ src/main/kotlin/com/chemicalinsightsapisciapi/requests/ | grep -E '^[+-]'
  ```

  KDoc stays in: a property's KDoc sits above it, and a multi-line one cannot be filtered by pattern, so read past it. Do not choose which classes to read by the size of their diff: a one-line wire-name or default change breaks code as surely as a removed member. An annotation applies to the declaration on the lines below it.
- Start from your code. Before editing, write a table with one row for every SDK member it sets or reads and one for every value it builds itself (keys, ids, references, joined strings): the member, its type, wire name and default in the old and new versions, and, for a value the code builds, the longest value the code can produce. Fill every row. Where a value has no limit you can read in the SDK, write `UNVERIFIED` in its limit cell.

## 2. Load the companion for each kind of change

Before editing, load the companion for each kind of change the new version brings:

| Change | Load |
| --- | --- |
| models, enums or a property whose type changed | `java-models` |
| operations, their requests or their builder stages | `java-calling-endpoints` |
| environments, servers, retries or timeouts | `java-configuration-resilience` |
| client setup | `java-client-initialization` |
| credentials | `java-authentication` |
| errors or exceptions | `java-error-handling` |
| file uploads or binary responses | `java-file-handling` |
| event streams | `java-event-streams` |

## 3. Rewrite each use on the new version's terms

Write each use of a changed member the way its companion describes using it on the new version, as you would in a fresh integration. Code that compiles only through a cast, a raw type, `@SuppressWarnings("unchecked")`, reflection, or a class of `com.chemicalinsightsapisciapi.core` the companions do not name is a defect.

Change only what the new version forces. Keep the signature of every method, class and type in your own code unless the new SDK makes the old one impossible; convert between your types and the SDK's where your code calls the SDK. Before changing a signature, search for every caller, tests included.

## 4. Decide what the new version cannot hold

The new version may be unable to hold something the old code produced: a value its type does not declare, no value for a member that became required, a value over a new or tighter limit. Decide what the code does in each such case and report the decision. Check each value your code builds against its limit for the longest input the code can produce, row by row from the table in step 1, and report every `UNVERIFIED` row.

## 5. Remove what the new version removed

When the new version removes a member and names nothing in its place, delete the code that set it, change any test that asserts it in the same way, and report the behaviour that is lost. The SDK drops a JSON field its model does not declare, so nothing keeps a removed member's value: never read it back by parsing the raw response yourself.

## 6. Finish

Keep all other behaviour the same. In the summary, say how you compared the two versions, list each change you found that still compiles and what you did about it, and report any behaviour the new version cannot keep. Claim a check only if you can name the command that made it.

