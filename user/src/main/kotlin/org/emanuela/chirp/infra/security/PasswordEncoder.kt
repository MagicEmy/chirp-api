package org.emanuela.chirp.infra.security

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
import org.springframework.stereotype.Component

@Component
class PasswordEncoder {

    private val bcrypt = BCryptPasswordEncoder()

    fun encode(rawPassword: String): String =
        checkNotNull(bcrypt.encode(rawPassword)) {
            "BCrypt did not produce a password hash"
        }

    fun matches(rawPassword: String, hashedPassword: String): Boolean =
        bcrypt.matches(rawPassword, hashedPassword)
}