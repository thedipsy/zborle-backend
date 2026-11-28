package mk.ukim.finki.zborle.zborlebackend.game.presentation

import jakarta.validation.Valid
import mk.ukim.finki.zborle.zborlebackend.game.domain.GameProgressService
import org.springframework.http.HttpStatus
import org.springframework.security.core.Authentication
import org.springframework.web.bind.annotation.*
import org.springframework.web.server.ResponseStatusException
import java.time.LocalDate
import java.util.*

@RestController
@RequestMapping("/api/game")
class GameProgressController(
    private val gameProgressService: GameProgressService
) {

    @GetMapping("/{date}")
    fun getProgress(
        authentication: Authentication,
        @PathVariable date: LocalDate,
        @RequestHeader(DEVICE_ID_HEADER) deviceId: UUID
    ): GameProgressResponse {
        return gameProgressService.getProgress(
            userId = authentication.name,
            gameDate = date,
            deviceId = deviceId
        ) ?: throw ResponseStatusException(HttpStatus.NOT_FOUND, GAME_NOT_FOUND)
    }


    @PutMapping("/{date}")
    fun syncProgress(
        authentication: Authentication,
        @PathVariable date: LocalDate,
        @Valid @RequestBody request: GameProgressRequest
    ): GameProgressResponse {
        return gameProgressService.syncProgress(
            userId = authentication.name,
            gameDate = date,
            request = request
        )
    }

    companion object {
        private const val DEVICE_ID_HEADER = "X-Device-Id"
        private const val GAME_NOT_FOUND = "Game not found"
    }
}
