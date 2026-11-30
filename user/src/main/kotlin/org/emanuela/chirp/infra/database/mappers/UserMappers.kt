package org.emanuela.chirp.infra.database.mappers

import org.emanuela.chirp.domain.model.User
import org.emanuela.chirp.infra.database.entities.UserEntity

fun UserEntity.toUser(): User{
    return User(
        id = checkNotNull(id) { "Cannot map UserEntity to User without an ID" },
        username = username,
        email = email,
        hasEmailVerified = hasVerifiedEmail
    )
}