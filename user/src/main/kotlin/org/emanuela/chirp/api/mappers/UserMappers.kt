package org.emanuela.chirp.api.mappers

import org.emanuela.chirp.api.dto.AuthenticatedUserDto
import org.emanuela.chirp.api.dto.UserDto
import org.emanuela.chirp.domain.model.AuthenticatedUser
import org.emanuela.chirp.domain.model.User


fun AuthenticatedUser.toAuthenticatedUserDto(): AuthenticatedUserDto {
    return AuthenticatedUserDto (
        user = user.toUserDto(),
        accessToken =  accessToken,
        refreshToken = refreshToken

    )
}

fun User.toUserDto(): UserDto {
    return UserDto(
        id = id,
        email = email,
        username = username,
        hasVerifiedEmail = hasEmailVerified
    )
}