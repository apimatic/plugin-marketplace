package com.chemicalinsightsapisciapi.core.models

internal sealed class SerializationFormat {
    class Delimited(val delimiter: String) : SerializationFormat()

    class Repeated(val itemKey: (String, Int) -> String) : SerializationFormat()

    companion object {
        /** name[0]=value1&name[1]=value2 */
        val INDEXED: SerializationFormat = Repeated { key, index -> "$key[$index]" }

        /** name[]=value1&name[]=value2 */
        val UNINDEXED: SerializationFormat = Repeated { key, _ -> "$key[]" }

        /** name=value1&name=value2 */
        val PLAIN: SerializationFormat = Repeated { key, _ -> key }

        /** name=value1,value2 */
        val CSV: SerializationFormat = Delimited(",")

        /** name=value1\tvalue2 */
        val TSV: SerializationFormat = Delimited("\t")

        /** name=value1|value2 */
        val PSV: SerializationFormat = Delimited("|")

        /** name=value1 value2 */
        val SSV: SerializationFormat = Delimited(" ")
    }
}
