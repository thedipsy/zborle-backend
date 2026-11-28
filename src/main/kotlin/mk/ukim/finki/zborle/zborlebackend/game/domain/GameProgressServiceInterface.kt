package mk.ukim.finki.zborle.zborlebackend.game.domain

import mk.ukim.finki.zborle.zborlebackend.game.presentation.GameProgressRequest
import mk.ukim.finki.zborle.zborlebackend.game.presentation.GameProgressResponse
import java.time.LocalDate
import java.util.*

interface GameProgressServiceInterface {

    fun getProgress(
        userId: String,
        gameDate: LocalDate,
        deviceId: UUID
    ): GameProgressResponse?

    fun syncProgress(
        userId: String,
        gameDate: LocalDate,
        request: GameProgressRequest,
    ): GameProgressResponse
}