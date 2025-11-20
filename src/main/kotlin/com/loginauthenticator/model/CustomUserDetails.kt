package com.loginauthenticator.model

import org.springframework.security.core.GrantedAuthority
import org.springframework.security.core.authority.SimpleGrantedAuthority
import org.springframework.security.core.userdetails.UserDetails

data class CustomUserDetails(
    val userDetail: UserDetail,
    val credential: Credential
) : UserDetails {

    override fun getAuthorities(): Collection<GrantedAuthority> = listOf(
        SimpleGrantedAuthority(credential.role)
    )

    override fun getUsername(): String = userDetail.email
    override fun getPassword(): String = credential.passwordHash

    override fun isAccountNonExpired(): Boolean = true
    override fun isAccountNonLocked(): Boolean = true
    override fun isCredentialsNonExpired(): Boolean = true
    override fun isEnabled(): Boolean = true
}