package com.loginauthenticator.model

import jakarta.validation.constraints.Email
import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotEmpty

data class RegisterRequest(
    @field:NotEmpty(message = "O nome é obrigatório.")
    val nome: String,

    @field:NotEmpty(message = "O email é obrigatório.")
    @field:Email(message = "Formato de email inválido.")
    val email: String,

    @field:Min(value = 1, message = "A idade deve ser maior que 0.")
    val idade: Int,

    @field:NotEmpty(message = "A senha é obrigatória.")
    val senha: String
)