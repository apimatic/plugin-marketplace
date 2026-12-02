package com.paypalserversdk.models.enums

import com.paypalserversdk.core.enums.StringEnum
import com.paypalserversdk.core.enums.StringEnumSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Collections
import java.util.Optional
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * The operation. Open: a value this SDK was not generated with reads as an instance whose `known()`
 * is `Known._UNKNOWN` and whose `value` keeps the wire text, and writes back unchanged.
 */
@Serializable(with = PatchOp.Serializer::class)
class PatchOp private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /**
         * Depending on the target location reference, completes one of these functions: The target
         * location is an array index. Inserts a new value into the array at the specified index.
         * The target location is an object parameter that does not already exist. Adds a new
         * parameter to the object. The target location is an object parameter that does exist.
         * Replaces that parameter's value. The value parameter defines the value to add. For more
         * information, see 4.1. add.
         */
        ADD,
        /**
         * Removes the value at the target location. For the operation to succeed, the target
         * location must exist. For more information, see 4.2. remove.
         */
        REMOVE,
        /**
         * Replaces the value at the target location with a new value. The operation object must
         * contain a value parameter that defines the replacement value. For the operation to
         * succeed, the target location must exist. For more information, see 4.3. replace.
         */
        REPLACE,
        /**
         * Removes the value at a specified location and adds it to the target location. The
         * operation object must contain a from parameter, which is a string that contains a JSON
         * pointer value that references the location in the target document from which to move the
         * value. For the operation to succeed, the from location must exist. For more information,
         * see 4.4. move.
         */
        MOVE,
        /**
         * Copies the value at a specified location to the target location. The operation object
         * must contain a from parameter, which is a string that contains a JSON pointer value that
         * references the location in the target document from which to copy the value. For the
         * operation to succeed, the from location must exist. For more information, see 4.5. copy.
         */
        COPY,
        /**
         * Tests that a value at the target location is equal to a specified value. The operation
         * object must contain a value parameter that defines the value to compare to the target
         * location's value. For the operation to succeed, the target location must be equal to the
         * value value. For test, equal indicates that the value at the target location and the
         * value that value defines are of the same JSON type. The data type of the value determines
         * how equality is defined: Type Considered equal if both values strings Contain the same
         * number of Unicode characters and their code points are byte-by-byte equal. numbers Are
         * numerically equal. arrays Contain the same number of values, and each value is equal to
         * the value at the corresponding position in the other array, by using these type-specific
         * rules. objects Contain the same number of parameters, and each parameter is equal to a
         * parameter in the other object, by comparing their keys (as strings) and their values (by
         * using these type-specific rules). literals (false, true, and null) Are the same. The
         * comparison is a logical comparison. For example, whitespace between the parameter values
         * of an array is not significant. Also, ordering of the serialization of object parameters
         * is not significant. For more information, see 4.6. test.
         */
        TEST,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<PatchOp>(KNOWN, { raw -> PatchOp(raw, Known._UNKNOWN) })

    companion object {
        /**
         * Depending on the target location reference, completes one of these functions: The target
         * location is an array index. Inserts a new value into the array at the specified index.
         * The target location is an object parameter that does not already exist. Adds a new
         * parameter to the object. The target location is an object parameter that does exist.
         * Replaces that parameter's value. The value parameter defines the value to add. For more
         * information, see 4.1. add.
         */
        @JvmField val ADD: PatchOp = PatchOp("add", Known.ADD)

        /**
         * Removes the value at the target location. For the operation to succeed, the target
         * location must exist. For more information, see 4.2. remove.
         */
        @JvmField val REMOVE: PatchOp = PatchOp("remove", Known.REMOVE)

        /**
         * Replaces the value at the target location with a new value. The operation object must
         * contain a value parameter that defines the replacement value. For the operation to
         * succeed, the target location must exist. For more information, see 4.3. replace.
         */
        @JvmField val REPLACE: PatchOp = PatchOp("replace", Known.REPLACE)

        /**
         * Removes the value at a specified location and adds it to the target location. The
         * operation object must contain a from parameter, which is a string that contains a JSON
         * pointer value that references the location in the target document from which to move the
         * value. For the operation to succeed, the from location must exist. For more information,
         * see 4.4. move.
         */
        @JvmField val MOVE: PatchOp = PatchOp("move", Known.MOVE)

        /**
         * Copies the value at a specified location to the target location. The operation object
         * must contain a from parameter, which is a string that contains a JSON pointer value that
         * references the location in the target document from which to copy the value. For the
         * operation to succeed, the from location must exist. For more information, see 4.5. copy.
         */
        @JvmField val COPY: PatchOp = PatchOp("copy", Known.COPY)

        /**
         * Tests that a value at the target location is equal to a specified value. The operation
         * object must contain a value parameter that defines the value to compare to the target
         * location's value. For the operation to succeed, the target location must be equal to the
         * value value. For test, equal indicates that the value at the target location and the
         * value that value defines are of the same JSON type. The data type of the value determines
         * how equality is defined: Type Considered equal if both values strings Contain the same
         * number of Unicode characters and their code points are byte-by-byte equal. numbers Are
         * numerically equal. arrays Contain the same number of values, and each value is equal to
         * the value at the corresponding position in the other array, by using these type-specific
         * rules. objects Contain the same number of parameters, and each parameter is equal to a
         * parameter in the other object, by comparing their keys (as strings) and their values (by
         * using these type-specific rules). literals (false, true, and null) Are the same. The
         * comparison is a logical comparison. For example, whitespace between the parameter values
         * of an array is not significant. Also, ordering of the serialization of object parameters
         * is not significant. For more information, see 4.6. test.
         */
        @JvmField val TEST: PatchOp = PatchOp("test", Known.TEST)

        private val KNOWN: Map<String, PatchOp> =
            listOf(ADD, REMOVE, REPLACE, MOVE, COPY, TEST).associateByTo(LinkedHashMap()) { constant
                ->
                constant.value
            }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<PatchOp> = Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<PatchOp> = Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
