package com.loginauthenticator.model.dto

import jakarta.validation.constraints.NotEmpty

data class LoginRequest(
    @field:NotEmpty(message = "O email é obrigatório.")
    val email: String,

    @field:NotEmpty(message = "A senha é obrigatória.")
    val senha: String
)