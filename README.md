# Chirp API

Chirp API is a backend for a real-time chat application, built with Kotlin,
Spring Boot, and PostgreSQL. I'm building it as a learning project while
following Philipp Lackner's *Building Industry-Level Kotlin Backends With
Spring Boot* course.

## Current features

- User registration and login
- Password hashing with BCrypt
- JWT access tokens and refresh token renewal
- Logout with refresh token invalidation

## Project structure

| Module | Purpose |
| --- | --- |
| `app` | Spring Boot entry point, application configuration, and security setup |
| `user` | User accounts, authentication, and persistence |
| `chat` | Planned real-time messaging |
| `notification` | Planned notifications |
| `common` | Shared code across modules |

The project uses Java 21, the Gradle Wrapper, and PostgreSQL hosted on Supabase.
