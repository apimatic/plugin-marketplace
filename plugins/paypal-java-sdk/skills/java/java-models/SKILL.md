---
name: java-models
description: Load before building request payloads for an APIMatic Java SDK or mapping its models onto your own types — staged builders, toBuilder and immutability, optional properties that read null, oneOf/anyOf (factories, Optional accessors, visitors, closed on reads), open enums that are classes rather than Java enums, java.time dates, collections, kotlinx JsonElement, @SerialName wire names versus getter names, and unknown fields.
---

# Working with models in an APIMatic Java SDK

This applies to **any** APIMatic-generated Java SDK. Replace placeholders with the real names from the
SDK you are using:

- `{RootPackage}` — the SDK's root package (e.g. `com.example`), used in `import`s.
- `{Model}` — an object model, under `{RootPackage}.models` (an allOf under `.models.allof`), and
  `{property}` one of its properties; `{first}` and `{second}` its required setters, `{optional}` an
  optional one, `{listProperty}` and `{mapProperty}` a list and a map property.
- `{Enum}` — an enum, under `{RootPackage}.models.enums`; `{CONSTANT}` one of its constants.
- `{Union}` — a oneOf or anyOf, under `{RootPackage}.models.oneof` or `.models.anyof`; `{Member}` and
  `{OtherMember}` — member types it can hold, and `{member}` a member's accessor.

Request and response data are immutable classes built with a staged builder; passing one to an
operation is covered in `java-calling-endpoints`. This skill covers the **model shapes that trip
integrations up**. The patterns are generic across APIMatic Java SDKs; take the real type names from
the contract sheet (grounded from the SDK map/source) — never a decompiled view of the jar. The SDK is
Kotlin compiled for Java, and its bytecode shows members that are not the SDK's API: a `Companion`, a
`Serializer`, and constructors Kotlin keeps internal but Java can still reach.

## Objects: staged builders, immutable values

A model has **no public constructor and no setters**. `{Model}.builder()` returns the first stage of a
staged builder: it asks for each required property that has no default, one setter after another in a
fixed order, and each setter returns the next stage — so leaving one out does not compile, and the
order is not yours to choose. After the last one comes the final stage: every optional setter (and the
required ones again) and `build()`.

```java
{Model} body = {Model}.builder()
        .{first}("...")          // required, in the order the builder asks for them
        .{second}("...")
        .{optional}(true)        // optional setters, any order, before build()
        .build();

{Model} changed = body.toBuilder().{optional}(null).build();   // a changed copy; body is untouched
```

- **`toBuilder()`** returns the final stage holding a copy of every value: change what you need and
  `build()` a new model. The original never changes, so a model is safe to share across threads.
- **Getters are named after the property** — `name()`, not `getName()`. A name that is a Java keyword
  takes a trailing `_` (`default_()`), and one that would clash with a member every model has
  (`builder`, `toBuilder`, `equals`, `hashCode`, `toString`, …) takes `Value` (`builderValue()`).
- **The wire name is the property's `@SerialName`** in the source and often differs from the getter
  (`@SerialName("max_tokens") … maxTokens`). Read it off the property; don't derive it.
- **A required value type is a Java primitive; an optional one is boxed.** A required integer is `int`,
  an optional one `Integer`, which is `null` when the value lacks it — unboxing that into an `int`
  throws `NullPointerException`.
- **`null` is refused where the type does not allow it.** Passing `null` to the setter of a required
  property throws `NullPointerException` at that setter; an optional setter takes `null` to unset.
- **A property the API gives a default is pre-set on the builder**, so its default is sent when you
  leave it alone, and its getter returns the default rather than `null`.
- **A property the API fixes to one value** — a discriminator tag such as `type` — has a getter and no
  setter; the model writes it itself.
- `equals` and `hashCode` compare by value. `toString()` prints every property, so don't log a model
  that carries a secret or personal data.

**An optional property left `null` is not sent.** It is omitted from the request JSON, never written as
an explicit `null`, so there is no way to send `null` for one — the difference matters on a PATCH. A
property the API marks required but allows to be `null` is optional on the builder for the same reason.

## Polymorphic types: oneOf and anyOf

When a property can hold one of several types, the SDK generates a sealed class under
`{RootPackage}.models.oneof` or `.models.anyof`. Build one with the generated **static factory** of a
member, `{Union}.of{Member}(value)`, and read it back with that member's **`Optional` accessor**, its
**`is{Member}()` test**, or **`accept(visitor)`** — a union has no constructor and no builder, so those
are the whole surface. JSON reading and writing is automatic.

- **oneOf** — the value is exactly one member, selected on the wire by a **discriminator property**
  (e.g. `type`): the SDK reads that property and decodes the member it names. Every member is a model,
  and each sets its own tag, as a constant.
- **anyOf** — no discriminator: the SDK **tries each member in declaration order and keeps the first
  that decodes**. A oneOf whose API maps no discriminator value is read the same way. Unknown fields are
  ignored, so a payload meant for a later member decodes as an earlier one whose required properties it
  also carries — read `is{Member}()` with the order in mind. An `int`, `long`, `boolean` or integer-enum
  member accepts only an unquoted JSON value, while a `double` or `BigDecimal` member also reads a
  quoted number (`"1.5"`).
- **A polymorphic base** — a type whose discriminator maps subtypes — is a oneOf over those subtypes,
  under `.models.oneof`. A property the API declares as a subtype that has subtypes of its own is typed
  as the base's oneOf, so any of them can stand there.

⚠ **Unions are closed: a payload that matches no member throws.** An unknown discriminator value, a
missing or non-string discriminator, a known discriminator whose body does not fit that member, and an
anyOf value no member decodes all fail the read with `ResponseDeserializationException` (see
`java-error-handling`) — the whole call fails, not just the field. So a member the provider adds after
your SDK was generated breaks every call that receives it until you regenerate. Enums are open; unions
are not.

### Construct

```java
// One static factory per member: {Union}.of{Member}(value)
{Union} value = {Union}.of{Member}(member);
```

Java has no implicit conversions, so every member goes through its factory, a primitive one included
(`{Union}.ofString("...")`). The nested `{Member}Arm` classes are how the union holds the value; their
constructors are reachable from Java but are not part of the SDK's API.

### Read / unwrap

```java
// The accessor of the member the value holds is present; every other one is empty.
if (value.is{Member}()) {
    {Member} m = value.{member}().get();
}
value.{member}().ifPresent(m -> System.out.println(m));

// accept: one visit{Member} method per member, in the order the union declares them.
String label = value.accept(new {Union}.Visitor<String>() {
    @Override
    public String visit{Member}({Member} m) {
        return "member";
    }

    @Override
    public String visit{OtherMember}({OtherMember} o) {
        return "other member";
    }
});
```

A `Visitor` implementation must declare every method, so a member you leave out is a compile error — and
a regenerated SDK whose API adds a member breaks the build instead of slipping past at runtime — unlike
an `is{Member}()` chain, whose last `else` the compiler never checks. For a side effect alone, implement
`Visitor<Void>` and return `null`. A union with a single member has a one-method `Visitor`, which a lambda
can implement.

The factory, accessor, test and visitor names are built from the **member's API type name, which is
often not its Java type** — this is the single easiest thing to get wrong when writing a union branch
from memory:

| Member | Factory | Accessor | Test, visitor method |
| --- | --- | --- | --- |
| a model, enum, oneOf or anyOf `{Member}` | `of{Member}({Member})` | `{member}()` → `Optional<{Member}>` | `is{Member}()`, `visit{Member}` |
| a string | `ofString(String)` | `string()` | `isString()`, `visitString` |
| an email, IP or hostname (all `String`) | `ofEmailString(String)`, `ofIpString(…)`, `ofHostnameString(…)` | `emailString()`, … | `isEmailString()`, … |
| an integer (`int`) | `ofInt(int)` | `int_()` → `Optional<Integer>` | `isInt()`, `visitInt` |
| a long (`long`) | `ofLong(long)` | `long_()` → `Optional<Long>` | `isLong()`, `visitLong` |
| a number with a fraction (`double`) | `ofDouble(double)` | `double_()` → `Optional<Double>` | `isDouble()`, `visitDouble` |
| a decimal (`BigDecimal`) | `ofBigDecimal(BigDecimal)` | `bigDecimal()` | `isBigDecimal()`, `visitBigDecimal` |
| a boolean (`boolean`) | `ofBoolean(boolean)` | `boolean_()` → `Optional<Boolean>` | `isBoolean()`, `visitBoolean` |
| a UUID / a URI | `ofUuid(UUID)` / `ofUri(URI)` | `uuid()` / `uri()` | `isUuid()`, … |
| a date (`LocalDate`) | `ofDate(LocalDate)` | `date()` | `isDate()`, `visitDate` |
| a date-time (`OffsetDateTime`) | `ofDateTime(OffsetDateTime)` | `dateTime()` | `isDateTime()`, `visitDateTime` |
| a list of `{Member}` | `ofListOf{Member}(List<{Member}>)` | `listOf{Member}()` | `isListOf{Member}()`, … |
| a map of `{Member}` | `ofMapOf{Member}(Map<String, {Member}>)` | `mapOf{Member}()` | `isMapOf{Member}()`, … |
| a free-form value | `ofJsonElement(JsonElement)` | `jsonElement()` | `isJsonElement()`, … |
| an object with no declared properties | `ofMapOfJsonElement(Map<String, JsonElement>)` | `mapOfJsonElement()` | `isMapOfJsonElement()`, … |

Everything below the first row applies to anyOf only. An accessor that would be a Java keyword takes a
trailing `_` (`int_()`, `long_()`). Two members of one Java type are **one** member, named after the
first in declaration order: an `email` member and a `string` member make a single `String` member.
**Take the exact names from the contract sheet** (grounded from the SDK map/source) rather than deriving
them from the Java type you see.

## Collections

List properties are `List<T>`; maps are `Map<String, T>` — a map's keys are always strings. Pass any
`List` or `Map`:

```java
{Model} updated = model.toBuilder()
        .{listProperty}(Arrays.asList("A", "B"))                 // List<String>
        .{mapProperty}(Collections.singletonMap("k", 1L))         // Map<String, Long>
        .build();
```

- **`build()` keeps an unmodifiable, shallow copy.** Changing your list afterwards does not change the
  model, and a list or map read off a model throws `UnsupportedOperationException` on `add` or `put`.
  Copy it (`new ArrayList<>(model.{listProperty}())`), change the copy, and set it through
  `toBuilder()`.
- A `null` optional collection is omitted from the JSON; an **empty** one is sent (`[]`, `{}`).
- An item type is non-null unless the API allows `null` items, so a JSON `null` inside such a list or map
  fails the read.

**An untyped value is kotlinx's `JsonElement`.** A property the API leaves untyped (`{}`, any JSON) is
`kotlinx.serialization.json.JsonElement` — the one kotlinx type Java code meets. **An object with no
declared properties is a `Map<String, JsonElement>`**, not a `JsonElement`: its getter returns the map,
and its setter takes any `Map` of `JsonElement` values.

```java
JsonElement any = JsonElementKt.JsonPrimitive("text");                    // any JSON
Map<String, JsonElement> object =                                         // an object
        Collections.singletonMap("k", JsonElementKt.JsonPrimitive("v"));
```

Read a `JsonElement` by its subclass, never by a cast to a `Map` of plain values: `JsonObject` is a
`Map<String, JsonElement>`, `JsonArray` a `List<JsonElement>`, `JsonPrimitive` has `getContent()` and
`isString()`, and JSON `null` is `JsonNull.INSTANCE`. Build one with `new JsonObject(map)`,
`new JsonArray(list)` or `JsonElementKt.JsonPrimitive("text")`. The SDK publishes
`org.jetbrains.kotlinx:kotlinx-serialization-json` as a compile dependency, so your build gets it with the
SDK; do not declare it again at another version.

## Dates & numbers

- **A date is `java.time.LocalDate`, a date-time `java.time.OffsetDateTime`**, whatever its wire form
  (RFC 3339 text, RFC 1123 text or Unix seconds). A time of day is a plain `String`. Take the type from
  the contract sheet: an `OffsetDateTime` passed to a `String` setter does not compile, nor does a
  hand-built string passed to an `OffsetDateTime` one.
- **A date-time you send is written in UTC.** RFC 3339 goes out with millisecond precision
  (`2024-06-17T15:30:45.000Z`): your offset is converted and digits below a millisecond are dropped. RFC
  1123 goes out in GMT (`Mon, 17 Jun 2024 15:30:45 GMT`) and a Unix timestamp as whole seconds. A value
  you read keeps the offset the server sent, and an RFC 3339 value without one is taken as UTC. Compare
  instants with `isEqual`, not `equals`, which also compares the offset. Don't hand-format a value for
  the SDK; for your own formatting use `java.time` (`DateTimeFormatter.ISO_OFFSET_DATE_TIME`).
- **Numbers:** an integer is `int` (32 bits), a long `long`, a number with a fraction `double`, a decimal
  `java.math.BigDecimal`, written as plain digits with no exponent. Money and quantities may be a
  `String`, a `BigDecimal`, a `double` or an anyOf; the property's type is the source of truth, so don't
  assume `long`.
- A UUID is `java.util.UUID` and a URI `java.net.URI`. A file or binary property is `BinaryContent` —
  see `java-file-handling`.

## Enums

Enums are **classes, not Java `enum`s** — a final class over the core's `StringEnum` (the wire value is
a `String`) or `IntEnum` (a `long`), with one `public static final` constant per value. Use the
constants (`{Enum}.{CONSTANT}`). Reading back: `value()` yields the raw wire value, `toString()` yields it
as text (so an enum reads as its wire value in a log line or a concatenation), and `equals` compares by
value. Don't compare with `==`: a value the SDK does not declare is a new instance on every read.

There is **no public constructor or factory**, so an undeclared value cannot be built in code. Resolve a
raw value with `{Enum}.lookup(raw)` — an `Optional`, exact and case-sensitive, that never constructs —
and guard a received value with `isKnown()`. A server value the SDK does not declare still deserializes
(enums are open on reads), keeps the server's own casing in `value()`, writes back unchanged, and
compares without constructing one: `received.hasValue("raw")`.

Branch on `known()`, a nested Java `enum` named `{Enum}.Known` with one member per constant in declaration
order and a last member, `_UNKNOWN`, that stands for every undeclared value. Java does not check a
`switch` statement for missing members, so give it a `_UNKNOWN` case and a `default`: a regenerated SDK
that adds a value adds a `Known` member, which a `switch` without `default` silently skips.

```java
{Model} updated = model.toBuilder().{property}({Enum}.{CONSTANT}).build();
String wire = model.{property}().value();                    // raw wire value back out
Optional<{Enum}> known = {Enum}.lookup(raw);                 // exact match, or empty
switch (model.{property}().known()) {
    case {CONSTANT}:
        // ...
        break;
    case _UNKNOWN:                                           // a value this SDK does not declare
    default:
        // ...
        break;
}
```

A constant is the value in upper snake case (`"in_progress"` → `IN_PROGRESS`); one that would start with
a digit takes a leading `_`, and one that would repeat another constant, or be `KNOWN` or `_UNKNOWN`,
takes a number (`KNOWN2`).

See [reference.md](reference.md) for full string- and integer-enum declarations and union-member
discovery.

## Unknown / future fields

Models declare their wire properties explicitly, and **unknown JSON fields are dropped**: a field this SDK
does not model is ignored on read and has nowhere to be kept — a model has no bag of extra properties,
even where the API declares that it admits them. Two consequences:

- A field the SDK does not type is unreachable through it. Prefer an SDK version that types it over
  working around the gap.
- **A read-modify-write loses it.** A model you read, change through `toBuilder()` and send back carries
  only the fields the SDK models; on an operation that replaces the whole resource, the server can take
  the missing field as removed.
