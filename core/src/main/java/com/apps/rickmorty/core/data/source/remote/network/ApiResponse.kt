package com.apps.rickmorty.core.data.source.remote.network

sealed class ApiResponse<out T> {
    data class Success<T>(val data: T) : ApiResponse<T>()
    data object Empty : ApiResponse<Nothing>()
    data class Error(val message: String) : ApiResponse<Nothing>()
}