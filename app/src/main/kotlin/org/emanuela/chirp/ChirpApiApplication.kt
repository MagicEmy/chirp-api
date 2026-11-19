package org.emanuela.chirp

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class ChirpApiApplication

fun main(args: Array<String>) {
    runApplication<ChirpApiApplication>(*args)
}
