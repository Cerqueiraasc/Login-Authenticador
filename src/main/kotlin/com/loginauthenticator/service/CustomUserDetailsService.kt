package com.loginauthenticator.service

import com.loginauthenticator.model.CustomUserDetails
import com.loginauthenticator.repository.CredentialRepository
import com.loginauthenticator.repository.UserDetailRepository
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.security.core.userdetails.UserDetailsService
import org.springframework.security.core.userdetails.UsernameNotFoundException
import org.springframework.stereotype.Service

@Service
class CustomUserDetailsService(
    private val userDetailRepository: UserDetailRepository,
    private val credentialRepository: CredentialRepository
) : UserDetailsService {

    override fun loadUserByUsername(email: String): UserDetails {

        val userDetail = userDetailRepository.findByEmail(email)
            .orElseThrow { UsernameNotFoundException("Usuário não encontrado com email: $email") }

        val credential = credentialRepository.findByUserDetailId(userDetail.id!!)
            .orElseThrow { UsernameNotFoundException("Credencial não encontrada para o usuário: $email") }

        return CustomUserDetails(userDetail, credential)
    }
}