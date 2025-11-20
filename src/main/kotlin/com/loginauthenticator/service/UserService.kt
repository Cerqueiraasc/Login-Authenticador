package com.loginauthenticator.service

import com.loginauthenticator.model.Credential
import com.loginauthenticator.model.CustomUserDetails
import com.loginauthenticator.model.UserDetail
import com.loginauthenticator.model.dto.RegisterRequest
import com.loginauthenticator.model.dto.UpdateRequest
import com.loginauthenticator.repository.CredentialRepository
import com.loginauthenticator.repository.UserDetailRepository
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.lang.IllegalArgumentException
import java.lang.RuntimeException

@Service
class UserService(
    private val userDetailRepository: UserDetailRepository,
    private val credentialRepository: CredentialRepository,
    private val passwordEncoder: PasswordEncoder,
    private val authenticationManager: AuthenticationManager
) {
    @Transactional
    fun registerNewUser(dto: RegisterRequest): UserDetail {
        if (userDetailRepository.findByEmail(dto.email).isPresent) {
            throw IllegalArgumentException("O email '${dto.email}' já está em uso.")
        }
        val userDetail = UserDetail(nome = dto.nome, email = dto.email, idade = dto.idade)
        val savedDetail = userDetailRepository.save(userDetail)

        val hashedPassword = passwordEncoder.encode(dto.senha)

        val credential = Credential(userDetailId = savedDetail.id!!, passwordHash = hashedPassword)
        credentialRepository.save(credential)

        return savedDetail
    }

    fun loginUser(email: String, senha: String): UserDetail {
        val authentication = authenticationManager.authenticate(
            UsernamePasswordAuthenticationToken(email, senha)
        )

        val customUserDetails = authentication.principal as CustomUserDetails

        return customUserDetails.userDetail
    }

    @Transactional
    fun updateUserDetails(currentEmail: String, dto: UpdateRequest): UserDetail {
        val userDetail = userDetailRepository.findByEmail(currentEmail)
            .orElseThrow { RuntimeException("Usuário autenticado não encontrado.") }

        if (dto.email != currentEmail) {
            if (userDetailRepository.findByEmail(dto.email).isPresent) {
                throw IllegalArgumentException("O novo email '${dto.email}' já está em uso por outro usuário.")
            }
        }

        val updatedUserDetail = userDetail.copy(
            nome = dto.nome,
            email = dto.email,
            idade = dto.idade
        )

        return userDetailRepository.save(updatedUserDetail)
    }

    @Transactional
    fun resetPassword(email: String, newPassword: String) {
        val userDetail = userDetailRepository.findByEmail(email)
            .orElseThrow { IllegalArgumentException("Usuário não encontrado.") }

        val credential = credentialRepository.findByUserDetailId(userDetail.id!!)
            .orElseThrow { RuntimeException("Erro interno: Credencial do usuário não encontrada.") }

        val newHashedPassword = passwordEncoder.encode(newPassword)

        val updatedCredential = credential.copy(passwordHash = newHashedPassword)
        credentialRepository.save(updatedCredential)
    }
}