package com.loginauthenticator

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class LoginAuthenticatorApplication

fun main(args: Array<String>) {
    runApplication<LoginAuthenticatorApplication>(*args)
}