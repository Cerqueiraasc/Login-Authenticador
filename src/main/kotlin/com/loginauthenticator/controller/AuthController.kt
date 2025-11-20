package com.loginauthenticator.controller

import com.loginauthenticator.model.CustomUserDetails
import com.loginauthenticator.model.dto.LoginRequest
import com.loginauthenticator.model.dto.RegisterRequest
import com.loginauthenticator.model.dto.ResetPasswordRequest
import com.loginauthenticator.model.dto.UpdateRequest
import com.loginauthenticator.service.UserService
import jakarta.validation.Valid
import org.springframework.http.ResponseEntity
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/auth")
class AuthController(private val userService: UserService) {

    @PostMapping("/register")
    fun register(@RequestBody @Valid dto: RegisterRequest): ResponseEntity<Map<String, Any>> {
        val user = userService.registerNewUser(dto)
        return ResponseEntity.ok(mapOf(
            "message" to "Usuário '${user.nome}' registrado com sucesso!",
            "id" to user.id!!,
            "email" to user.email
        ))
    }

    @PostMapping("/login")
    fun login(@RequestBody @Valid dto: LoginRequest): ResponseEntity<Map<String, Any>> {
        val user = userService.loginUser(dto.email, dto.senha)

        return ResponseEntity.ok(mapOf(
            "message" to "Login bem-sucedido.",
            "nome" to user.nome,
            "idade" to user.idade
        ))
    }

    @PutMapping("/profile")
    fun updateProfile(
        @AuthenticationPrincipal customUserDetails: CustomUserDetails,
        @RequestBody @Valid dto: UpdateRequest
    ): ResponseEntity<Map<String, Any>> {

        val userEmail = customUserDetails.username

        val updatedUser = userService.updateUserDetails(userEmail, dto)

        return ResponseEntity.ok(mapOf(
            "message" to "Dados atualizados com sucesso!",
            "nome" to updatedUser.nome,
            "email" to updatedUser.email,
            "idade" to updatedUser.idade
        ))
    }

    @PostMapping("/reset-password")
    fun resetPassword(@RequestBody @Valid dto: ResetPasswordRequest): ResponseEntity<Map<String, Any>> {
        userService.resetPassword(dto.email, dto.newPassword)

        return ResponseEntity.ok(mapOf(
            "message" to "Pedido de redefinição de senha processado."
        ))
    }
}