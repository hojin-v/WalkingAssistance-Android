package com.walkingassistance.core.common

sealed interface AppError {
    data object Network : AppError
    data object PermissionDenied : AppError
    data class Unknown(val message: String? = null) : AppError
}

