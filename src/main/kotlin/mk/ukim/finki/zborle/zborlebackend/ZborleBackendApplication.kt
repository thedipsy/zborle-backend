package mk.ukim.finki.zborle.zborlebackend

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.scheduling.annotation.EnableScheduling

@EnableScheduling
@SpringBootApplication
class ZborleBackendApplication

fun main(args: Array<String>) {
    runApplication<ZborleBackendApplication>(*args)
}
