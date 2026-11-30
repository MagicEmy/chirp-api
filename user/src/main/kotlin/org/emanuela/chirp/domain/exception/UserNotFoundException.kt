package org.emanuela.chirp.domain.exception

class UserNotFoundException: RuntimeException(
    "User not found"
)