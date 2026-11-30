package org.emanuela.chirp.domain.exception

class InvalidCredentialsException: RuntimeException(
    "The entered credentials aren't valid"
)