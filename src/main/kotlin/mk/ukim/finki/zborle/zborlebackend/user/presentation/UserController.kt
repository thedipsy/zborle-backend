package mk.ukim.finki.zborle.zborlebackend.user.presentation

import mk.ukim.finki.zborle.zborlebackend.user.domain.UserService
import org.springframework.http.HttpStatus
import org.springframework.security.core.Authentication
import org.springframework.web.bind.annotation.*
import org.springframework.web.server.ResponseStatusException

@RestController
@RequestMapping("/api/users")
class UserController(
    private val userService: UserService,
) {

    @GetMapping("/me")
    fun getCurrentUser(authentication: Authentication): UserResponse {
        val uid = authentication.name
        val user = userService.getUser(uid) ?: throw ResponseStatusException(HttpStatus.NOT_FOUND, USER_NOT_FOUND)

        return user.toResponse()
    }

    @PostMapping("/me")
    @ResponseStatus(HttpStatus.CREATED)
    fun createCurrentUser(
        authentication: Authentication,
        @RequestBody request: UserRequest,
    ): UserResponse {
        val user = userService.createUser(
            uid = authentication.name,
            displayName = request.displayName,
        )
        return user.toResponse()
    }

    companion object {
        private const val USER_NOT_FOUND = "User not found"
    }
}