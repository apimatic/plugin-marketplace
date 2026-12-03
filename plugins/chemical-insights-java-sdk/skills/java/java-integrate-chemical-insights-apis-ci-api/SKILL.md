---
name: "java-integrate-chemical-insights-apis-ci-api"
description: "MANDATORY FIRST STEP for Chemical Insights APIs - CI-API Java SDK work in a Java project (never another language): load before writing code to integrate Chemical Insights APIs - CI-API in Java; to upgrade existing code to a new Chemical Insights APIs - CI-API Java SDK version; or when a Chemical Insights APIs - CI-API Java SDK call errors or behaves unexpectedly. Holds the plan-first workflow: the plan file, the contract sheet and its no-edits gate, and which java-* companion skills to load."
---

# Chemical Insights APIs - CI-API Java SDK — Integration workflow (lookup layer + contract sheet)

`java-getting-started` is your **lookup layer**; the `java-*` companions are API-agnostic *usage* skills that Step 1c makes mandatory.

## Your lookup layer

- **`java-getting-started`** is the entry point for every SDK need: the SDK's identity (Maven coordinates, version, Java floor, the build-from-source steps), the packages the surface splits across, environments and servers, the auth pattern, the operation groups, and a **source table** naming the one file that owns each kind of fact. Load it first, always.
- **The SDK map** (`sdk-map.md` and `map/operations/`, at the SDK root) is yours to open and read: `sdk-map.md` once, then the one group page your operations live on.
- **The SDK source is the ground truth; the source table is only the locator.** Confirm the dependency resolves, with the probe in `java-getting-started`, before you rely on a lookup; **if the project does not depend on it yet, add it first**. Until then mark the fact `UNVERIFIED`, say what would settle it, and do not fill the hole from memory. (The SDK is not on Maven Central — it ships inside this plugin, at `sdk/java/`, and is published to your local Maven repository from there; `java-getting-started` carries the commands.)
- **Write a contract sheet with no open lookups** before you implement — every in-scope operation in one pass, against the checklist that ends `java-getting-started`.

**Scope:** the Chemical Insights APIs - CI-API **Java SDK** (root package `com.chemicalinsightsapisciapi`, artifact `com.chemicalinsightsapisciapi:chemical-insights-apis-ci-api-sdk`) in **Java projects only**.

## The planner agent

`chemical-insights-apis-ci-api-planner` ships with this plugin. It writes `chemical-insights-apis-ci-api-plan.md` — the plan and its contract sheet — and revises it in place; it writes no project code. Start it the first of these ways your host allows:

1. **Your subagent tool lists it.** Some hosts list a plugin's agents under the plugin's name, as `chemical-insights-java-sdk:chemical-insights-apis-ci-api-planner`; start it by whichever of the two names your subagent tool lists.
2. **It isn't listed, or you can't start a subagent.** Tell the user in one line that you are writing the plan yourself, then do so as *Step 1* describes. Don't stop to ask.

However you start it:

- **Start it on the same model you are running on.** If your subagent tool takes a model, pass your own model; if it has no model option, leave its default. Tell the user in one line which model you started it on.
- **Start it once per integration.** A plan revision is a follow-up message to that same agent; re-start it, carrying the clarification and the plan path, only where your host cannot message it. Never start a second one for the same integration.

## Workflow

**If the task upgrades existing code to a new SDK version**, load `java-upgrade-chemical-insights-apis-ci-api` before you edit anything and follow it.
It sets the upgrade workflow; the plan-first flow below is for new implementation work.

**If the user opens with a reported SDK error or unexpected Chemical Insights APIs - CI-API behaviour** (not new feature work), skip the plan-first flow: load `java-getting-started` and `java-error-handling`, look the failing symbol up in the file the table names, and fix from what you find. Otherwise, for implementation work:

### Step 1 — Plan first (always, for any implementation work)

Your FIRST action, once the SDK is a dependency of the project and you have reached its source (both are prerequisites below; adding the dependency follows the toolchain check and the baseline, and the gate allows it), is to start **`chemical-insights-apis-ci-api-planner`**, as *The planner agent* says, once, with the user's full request — all features in scope; one plan covers the whole implementation — and the name of this skill, `java-integrate-chemical-insights-apis-ci-api`. Dictate in its task the absolute project root, the absolute path of the SDK source you reached — it reads the map there rather than reaching its own — and the absolute path it must write to — `<project repo root>/chemical-insights-apis-ci-api-plan.md`, that absolute path, not a location you pick later. It loads `java-getting-started`, writes the plan and its contract sheet as this step and *Step 1c* describe, and returns the file's path.

**If you couldn't start the planner** (case 2 in *The planner agent*), load `java-getting-started`, work through the request yourself, and write the file at that path.

**Do these two read-only prerequisites before you add the SDK — adding it changes the tree they read:**

- **establish the toolchain before you need it**: which build tool the repo uses (Gradle with the Kotlin or Groovy DSL, or Maven), the JDK it builds with — the SDK needs Java 8 or later — whether `com.chemicalinsightsapisciapi:chemical-insights-apis-ci-api-sdk` is already a dependency and at what version, and the exact commands that compile the project and run its tests. Getting this wrong later costs a broken build mid-implementation — and a missing dependency costs you the lookup layer itself;
- a baseline run of the project's checks (`./gradlew build`, `mvn verify` — whatever it has) on the UNTOUCHED tree, so later failures are attributable to your changes.

**Then make sure the SDK is a dependency and reach its source, before you start the planner** (both per `java-getting-started`) — the artifact does not carry the map, which lives in the SDK's source tree, and the planner reads the copy you reached rather than reaching its own.

**Do the rest while the planner works — they need no SDK knowledge and touch no project file:**

- the repo survey (read-only exploration of conventions, layering, and **whether the project calls services synchronously or composes `CompletableFuture`s**) — capture each convention as *pattern + the ONE exemplar file path to imitate*, NOT inline code snippets: you will read the exemplar at edit time anyway, so a snippet dump gets paid for twice;
- credentials/environment verification (per the task's secret-handling rules) — including which base URLs the client calls when no `serverConfiguration(…)` overrides them, since omitting it is silent;
- setting up your task tracking.

**HARD GATE — no project-file creation or edits until** the planner has returned, `chemical-insights-apis-ci-api-plan.md` exists at the repo root (check it — a helper can misreport where it saved), its contract sheet has **no open lookups**, and you have read it. If you wrote the plan yourself, the gate is the same without the return. The read-only prerequisites above are not gated.

**What the gate does not cover:** adding the SDK's dependency to the build file, publishing the SDK to your local Maven repository where it is built from source, and the files the build tool writes for them (a lockfile, `~/.m2`) are **prerequisites, not project-file edits**. On a greenfield repo they are the only way to reach the lookup layer at all, and they are the only writes permitted before the gate. Nothing else you author by hand may change.

**One read-only prerequisite waits for the signatures: a smoke of each in-scope operation against the real credential**, run from your scratchpad (a scratch class, or `jshell` with the SDK on its class path), not the project, once the planner has returned and you have read the sheet, with the signatures it records, and before your first project edit — or, if you are writing the plan yourself, once the map has given you the signatures and before you finalise the sheet. A plan-, region- or entitlement-gated endpoint answers `403` here — the map presents every operation uniformly and cannot know which ones your key may call — and learning that now reorders the plan rather than the build. Send each `403` to the SAME planner as a revision, as *Step 1c* sends a blocker, and implement from its reply; if you wrote the plan yourself, revise the sheet in place. Skip only operations whose side effects you cannot reverse.

**DUPLICATE CLAIMS** — one row per write a caller can trigger twice; `none` if the task has no such write (`java-configuration-resilience`, *The same operation arriving twice*).

| Write | Where the claim is stored | What rejects the second one | Where that rejection is caught | Where in the code |
| --- | --- | --- | --- | --- |

Every row follows one order: **claim → SDK call → record the result**. The claim is a write of its own, made before the SDK call, so a second caller is stopped before it reaches the provider; release it when the provider refuses the call.

⚠⚠ **Where the claim is stored**: a store this application owns — the one the codebase already keeps its records in — never the provider. A provider idempotency key goes beside the claim, never in place of it. If this codebase has nowhere to keep a claim that outlives the process, that is a Blocker in the plan's **Assumptions & Blockers**, not a row.

⚠⚠ **What rejects the second one**: the store refusing the second caller's claim, the way this codebase already refuses a duplicate. A conflict on the save *after* the SDK call is too late — both callers have already reached the provider. A read before the write — a status check, a lookup by key — is not a refusal either: it lets both callers through. Pick a refusal the store you run against enforces.

**Where that rejection is caught**: the `catch` for what the store throws on the second claim — a lookup that returns the earlier result is not a `catch`.

Write `TBD` in **Where in the code** while you plan — every row; it names code not yet written, not a contract fact, so it is not an open lookup. Once the code compiles, replace each `TBD` individually with two methods, in order: the claim write, then the SDK call it precedes. Only this column changes after coding starts. ⚠⚠ A `TBD` left behind, a method that is not in the code, or one note covering several rows is **not addressed**; if the code does not do what the row says, fix the code, then the cell.

### Step 1c — Required reading (do this before you write any code)

End the contract sheet with a **REQUIRED READING** block whose rows carry inline `MUST load <skill>` pointers. **Load every `java-*` skill the sheet names, now, before you start implementing** — not lazily at the step that needs it, and even if you have already read the source file. The sheet deliberately does *not* carry the how-to: it names the hazard and hands you the skill that resolves it, so an unloaded pointer is a gap in what you know, not a formality.

**A fixed floor applies regardless of what the sheet says** — the sheet can add to it, never remove from it: `java-error-handling` always (every integration writes an error boundary); `java-client-initialization` before the client is built; `java-testing` before the first test file you create or edit, *including* a throwaway verification class that fakes the transport. A sheet row that excuses one of these ("out of scope", "no test suite requested") is not a substitute for loading it.

Before implementing, check the plan's **Assumptions & Blockers** section:

- Blocker or major assumption → surface it to the user in plain language, get their answer, and send it to the SAME planner as a follow-up message (re-start it, carrying the clarification and the plan path, only where your host cannot message it). It revises `chemical-insights-apis-ci-api-plan.md` in place and replies with the changed rows verbatim: work from that reply, not a re-read of the file. If you wrote the plan yourself, revise it in place.
- Minor assumptions only → proceed.

Full re-planning only on genuine scope change; for a single missing fact mid-implementation, do the lookup, never guess.

### Step 2 — Implement from the contract sheet

1. Read `chemical-insights-apis-ci-api-plan.md` once. Treat its contracts as authoritative — do not re-derive or "double-check" them from memory. When a lookup revises a row, update the file so the sheet and the code never disagree.
2. **Decide sync vs async once, from the repo survey, before the first call** — `ChemicalInsightsApIsCiApiClient`'s methods, or the same methods on `client.async()`, each returning a `CompletableFuture` whose failure carries the exception the synchronous method throws as its cause (`java-error-handling`).
3. **Pick the response form per call, at write time:** the method named after the operation returns the response and throws on an error status; its `…AsResult` twin returns `ApiResult`, the only way to read the status and headers of a success.
4. Implement sequentially, in the repo's own conventions and layering, in line with the companion that governs each step. Take every contract *fact* (signatures, builder stages, wire names, error types, enum constants) from the sheet or a fresh lookup — never from a companion.
5. After every change: **compile** the project (`./gradlew compileJava`, `mvn compile`) as well as running its tests. The SDK is typed end to end, so a compile error against it is a real contract violation, not noise — **treat a clean compile as the gate you do not skip.** Fix non-SDK errors yourself.
6. **Any error involving an SDK type or member** — a compile error naming an SDK type, a `NullPointerException` from an optional property read without a check, an exception you cannot place — → go back to `java-getting-started`'s source table and read the one file that owns the fact. Do not attempt more than one self-fix of an SDK-name error before doing that lookup. A connection, timeout or authentication failure is an `SdkException` too, though not an `ApiException`; a body that did not decode is a `ResponseDeserializationException`, an `ApiException` that keeps the status (`java-error-handling`).
7. Once the code is complete, open each method the **DUPLICATE CLAIMS** rows name and confirm it runs when that write runs. Where the code falls short of a row, fix the code, not the row.
8. Run the project's tests; verify the integration end to end the way the task demands. Keep, tune (`retry(RetryConfiguration)`) or disable (`RetryConfiguration.disabled()`) the default retries rather than wrapping the call in a retry of your own, and say which you did.

### Step 3 — Answering pure questions

A standalone Chemical Insights APIs - CI-API question with no code change: look it up in `java-getting-started` (and the file its table names), then give the grounded answer. Never answer from memory, even for "easy" questions.

## Anti-patterns — never do these

- **Never create or edit a project file while `chemical-insights-apis-ci-api-planner` is running**, and never start a second one for the same integration.
- **Never write a Chemical Insights APIs - CI-API/SDK fact from memory** — every signature, builder stage, property name, enum constant, and error type in your code must come from the contract sheet or a lookup. And **never write a call from memory "to fix later".**
- **Don't web-search Chemical Insights APIs - CI-API topics to find an implementation detail** — the SDK's own source is the ground truth, and the source table tells you where to look. Public Chemical Insights APIs - CI-API docs describe the REST API, not this SDK's generated surface, and the two disagree on names.
- **Never introspect the SDK to discover its shape.** Reflection, `javap`, a decompiled class or a debugger poke answers what exists, never what is *supported*, and it invites internal members into your code. Read the source file instead.
- **Don't grep the SDK to *locate* a type** — the map's **Type sources** table is the locator; grep only inside the file it names. A cross-cutting *shape* sweep ("every property typed `JsonElement`", "every discriminator") is fine as one `grep -rn` over the models directory, recorded on the sheet.

