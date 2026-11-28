package mk.ukim.finki.zborle.zborlebackend.security

import org.springframework.security.core.Authentication
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class AuthTestController {

    @GetMapping("/api/auth/me")
    fun currentUser(authentication: Authentication): Map<String, String> {
        return mapOf("uid" to authentication.name)
    }
}