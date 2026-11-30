package org.emanuela.chirp.api.dto

import jakarta.validation.constraints.Email
import jakarta.validation.constraints.Pattern
import org.hibernate.validator.constraints.Length

data class RegisterRequest(
    @field:Email
    val email: String,
    @field:Length(min = 6, max = 20, message = "Username length must be between 6 and 20 characters")
    val username: String,
    @field:Pattern(
        regexp = "^(?=.*[0-9\\p{P}\\p{S}]).{6,}$",
        message = "Password must be at least 6 characters long and contain at least one digit or special character"
    )
    val password: String
)
