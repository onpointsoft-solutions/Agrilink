package com.agrilink.app.utils

/**
 * A sealed class that wraps API/Firebase responses into Success, Error, or Loading states.
 * Used across all ViewModels to manage UI state cleanly.
 */
sealed class Resource<out T> {
    data class Success<T>(val data: T) : Resource<T>()
    data class Error(val message: String) : Resource<Nothing>()
    object Loading : Resource<Nothing>()

    val isLoading get() = this is Loading
    val isSuccess get() = this is Success
    val isError get() = this is Error
}
