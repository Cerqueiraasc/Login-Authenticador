package com.loginauthenticator.model

import jakarta.persistence.*

@Entity
@Table(name = "user_details")
data class UserDetail(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    val nome: String,

    @Column(unique = true)
    val email: String,

    val idade: Int
)