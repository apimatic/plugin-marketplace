# Models reference (APIMatic Java)

## String enums

Every enum under `models/enums/` is a final Kotlin class with a `private` constructor; Java sees its
constants as `public static final` fields and its companion functions as static methods. There is no
public factory.

```kotlin
@Serializable(with = {Enum}.Serializer::class)
class {Enum} private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    enum class Known {
        FIRST_VALUE,
        SECOND_VALUE,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    companion object {
        @JvmField val FIRST_VALUE: {Enum} = {Enum}("first_value", Known.FIRST_VALUE)

        @JvmField val SECOND_VALUE: {Enum} = {Enum}("second_value", Known.SECOND_VALUE)

        @JvmStatic fun knownValues(): List<{Enum}> = …

        @JvmStatic fun lookup(raw: String?): Optional<{Enum}> = …
    }
}
```

Usage:

```java
{Enum} v = {Enum}.FIRST_VALUE;                              // known constant
String raw = v.value();                                     // "first_value", also v.toString()
Optional<{Enum}> found = {Enum}.lookup("first_value");      // exact match — "FIRST_VALUE" is not found
List<{Enum}> all = {Enum}.knownValues();                    // the constants, in declaration order
{Enum}.Known key = received.known();                        // switch on this; _UNKNOWN when undeclared
boolean known = received.isKnown();                         // false for a value the SDK does not declare
boolean same = received.hasValue("first_value");            // compare a raw value without constructing one
```

A server value the SDK does not declare deserializes into an instance whose `known()` is `_UNKNOWN`,
keeps the server's own casing, and serializes back unchanged. The server environment,
`ServerEnvironment` under `{RootPackage}.servers`, is the one ordinary Java `enum`: it is never read
from the wire.

## Integer enums

Same pattern over `long`:

```kotlin
@Serializable(with = {Enum}.Serializer::class)
class {Enum} private constructor(value: Long, private val knownValue: Known) :
    IntEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    enum class Known {
        OFF,
        ON,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    companion object {
        @JvmField val OFF: {Enum} = {Enum}(0L, Known.OFF)

        @JvmField val ON: {Enum} = {Enum}(1L, Known.ON)

        @JvmStatic fun knownValues(): List<{Enum}> = …

        @JvmStatic fun lookup(raw: Long): Optional<{Enum}> = …
    }
}
```

```java
long n = {Enum}.ON.value();                     // the wire number
Optional<{Enum}> on = {Enum}.lookup(1L);
```

A constant with no declared name is `VALUE_{n}` / `NEGATIVE_{n}`, from the value itself.

## Union types — finding the exact members

For a oneOf or anyOf type, the contract sheet lists the exact members (grounded from the SDK
map/source). Each member `{Member}` produces:

- a factory `static {Union} of{Member}({Member} value)` on the union,
- an accessor `Optional<{Member}> {member}()` — boxed for a primitive member
  (`Optional<Integer> int_()`),
- a test `boolean is{Member}()`, and
- a method `R visit{Member}({Member} value)` on the nested `{Union}.Visitor<R>` interface, in
  declaration order, which `<R> R accept({Union}.Visitor<R> visitor)` calls for the member held.

There is no unknown member and no `otherwise`: a value no member accepts fails the read. Unions are
immutable — there are no setters and no builder; `equals` compares the member held and its value, and
`toString()` names that member and prints its value. Which name each kind of member takes is in the
SKILL's table.

## allOf and polymorphic bases

An allOf is one flat class under `models/allof/`, holding every property of the types it combines —
the farthest base's first, its own last — built with one staged builder like any model. When it is a
subtype in a discriminated hierarchy, its tag is a constant it sets itself, with no setter. The base of
such a hierarchy has no class of its own: it is a oneOf under `models/oneof/` over its subtypes.

## Notes

- **Every optional property** is `null` until set and is omitted from the request JSON while it is
  `null` — never sent as an explicit `null`. Two shapes always reach the wire: a property the API fixes
  to one value, and a property with an API default, which the builder starts at that default. A
  defaulted property whose type admits `null` is the one way to write an explicit `null`: set it to
  `null` and `null` is sent. There is no other way to send `null` for an optional property; the
  difference matters on a PATCH.
- **A model read from the wire is built through its builder**, so it carries the same unmodifiable
  collections and the same defaults as one you build yourself.
