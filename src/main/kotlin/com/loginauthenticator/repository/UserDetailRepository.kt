package com.loginauthenticator.repository

import com.loginauthenticator.model.UserDetail
import org.springframework.data.jpa.repository.JpaRepository
import java.util.Optional

interface UserDetailRepository : JpaRepository<UserDetail, Long> {
    fun findByEmail(email: String): Optional<UserDetail>
}