package com.chemicalinsightsapisciapi.core.json

import java.math.BigDecimal
import java.math.RoundingMode
import java.time.Instant
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.OffsetDateTime
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter
import java.time.temporal.TemporalQuery
import java.util.Locale

internal object DateTimeFormats {

    private val RFC3339_WRITER: DateTimeFormatter =
        DateTimeFormatter.ofPattern("uuuu-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.ROOT)
    private val RFC1123_WRITER: DateTimeFormatter =
        DateTimeFormatter.ofPattern("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US)
    private val OFFSET_QUERY =
        TemporalQuery<OffsetDateTime> { temporal -> OffsetDateTime.from(temporal) }
    private val LOCAL_QUERY =
        TemporalQuery<LocalDateTime> { temporal -> LocalDateTime.from(temporal) }

    fun parseRfc3339(text: String): OffsetDateTime {
        val parsed =
            DateTimeFormatter.ISO_DATE_TIME.parseBest(
                text.replace(' ', 'T'),
                OFFSET_QUERY,
                LOCAL_QUERY,
            )
        return parsed as? OffsetDateTime ?: (parsed as LocalDateTime).atOffset(ZoneOffset.UTC)
    }

    fun formatRfc3339(value: OffsetDateTime): String =
        RFC3339_WRITER.format(value.withOffsetSameInstant(ZoneOffset.UTC))

    fun parseRfc1123(text: String): OffsetDateTime =
        OffsetDateTime.parse(text, DateTimeFormatter.RFC_1123_DATE_TIME)

    fun formatRfc1123(value: OffsetDateTime): String =
        RFC1123_WRITER.format(value.withOffsetSameInstant(ZoneOffset.UTC))

    fun parseUnix(seconds: Long): OffsetDateTime =
        Instant.ofEpochSecond(seconds).atOffset(ZoneOffset.UTC)

    fun parseUnix(text: String): OffsetDateTime {
        val trimmed = text.trim()
        val seconds =
            trimmed.toLongOrNull()
                ?: try {
                    BigDecimal(trimmed).setScale(0, RoundingMode.FLOOR).longValueExact()
                } catch (e: ArithmeticException) {
                    throw NumberFormatException("'$text' is out of the Unix seconds range")
                }
        return parseUnix(seconds)
    }

    fun formatUnix(value: OffsetDateTime): Long = value.toEpochSecond()

    fun parseIsoDate(text: String): LocalDate =
        LocalDate.parse(text, DateTimeFormatter.ISO_LOCAL_DATE)

    fun formatIsoDate(value: LocalDate): String = DateTimeFormatter.ISO_LOCAL_DATE.format(value)
}
