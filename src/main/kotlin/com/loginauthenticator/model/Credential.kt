package com.loginauthenticator.model

import jakarta.persistence.*

@Entity
@Table(name = "credentials")
data class Credential(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @Column(name = "user_detail_id", unique = true, nullable = false)
    val userDetailId: Long,

    val passwordHash: String,

    val role: String = "USER"
)