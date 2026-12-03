package com.chemicalinsightsapisciapi.core.models

import com.chemicalinsightsapisciapi.core.errorresponse.ApiError
import com.chemicalinsightsapisciapi.core.exceptions.ApiErrorException
import java.util.Optional
import java.util.function.Consumer
import java.util.function.Function

sealed class ApiResult<T, E : ApiError>
private constructor(
    val statusCode: Int,
    val headers: Map<String, List<String>>,
) {
    class Success<T, E : ApiError>
    internal constructor(
        val value: T,
        statusCode: Int,
        headers: Map<String, List<String>>,
    ) : ApiResult<T, E>(statusCode, headers)

    class Failure<T, E : ApiError>
    internal constructor(
        val value: E,
        statusCode: Int,
        headers: Map<String, List<String>>,
        private val call: CallContext,
    ) : ApiResult<T, E>(statusCode, headers) {

        @JvmSynthetic
        internal fun toException(): ApiErrorException =
            value.toException("$call returned $statusCode.", call, statusCode, headers)
    }

    val isSuccess: Boolean
        get() = this is Success

    val isFailure: Boolean
        get() = this is Failure

    // Optional cannot hold null, so a nullable T (a void endpoint) reads as an empty Optional. Java
    // sees Optional<T>.
    val response: Optional<T & Any>
        get() =
            when (this) {
                is Success -> Optional.ofNullable(value)
                is Failure -> Optional.empty()
            }

    val error: Optional<E>
        get() =
            when (this) {
                is Success -> Optional.empty()
                is Failure -> Optional.of(value)
            }

    // The names are kotlin.Result's (fold, onSuccess, onFailure); the reads keep the HTTP nouns
    // (response, error).
    fun <R> fold(onSuccess: Function<in T, out R>, onFailure: Function<in E, out R>): R =
        when (this) {
            is Success -> onSuccess.apply(value)
            is Failure -> onFailure.apply(value)
        }

    fun onSuccess(action: Consumer<in T>): ApiResult<T, E> {
        if (this is Success) action.accept(value)
        return this
    }

    fun onFailure(action: Consumer<in E>): ApiResult<T, E> {
        if (this is Failure) action.accept(value)
        return this
    }

    /** The response, or an [ApiErrorException] carrying the failure's error. */
    fun responseOrThrow(): T =
        when (this) {
            is Success -> value
            is Failure -> throw toException()
        }

    override fun toString(): String =
        when (this) {
            is Success -> "ApiResult.Success(statusCode=$statusCode, value=$value)"
            is Failure -> "ApiResult.Failure(statusCode=$statusCode, value=$value)"
        }
}
