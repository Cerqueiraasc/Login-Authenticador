package com.loginauthenticator.repository

import com.loginauthenticator.model.Credential
import org.springframework.data.jpa.repository.JpaRepository
import java.util.Optional

interface CredentialRepository : JpaRepository<Credential, Long> {
    fun findByUserDetailId(userDetailId: Long): Optional<Credential>
}