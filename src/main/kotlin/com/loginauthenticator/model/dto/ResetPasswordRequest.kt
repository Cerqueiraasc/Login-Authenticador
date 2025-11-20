package com.loginauthenticator.model.dto

import jakarta.validation.constraints.NotEmpty

data class ResetPasswordRequest(
    @field:NotEmpty val email: String,
    @field:NotEmpty val newPassword: String
)