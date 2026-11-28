package mk.ukim.finki.zborle.zborlebackend.game.presentation

import mk.ukim.finki.zborle.zborlebackend.game.data.GameProgressEntity
import mk.ukim.finki.zborle.zborlebackend.game.data.GameStatus
import java.time.LocalDate
import java.util.*

data class GameProgressResponse(
    val gameDate: LocalDate,
    val originDeviceId: UUID,
    val revision: Long,
    val guesses: List<String>,
    val status: GameStatus,
    val readOnly: Boolean,
)

fun GameProgressEntity.toResponse(deviceId: UUID): GameProgressResponse {
    return GameProgressResponse(
        gameDate = gameDate,
        originDeviceId = originDeviceId,
        revision = revision,
        guesses = guesses,
        status = status,
        readOnly = originDeviceId != deviceId && status == GameStatus.IN_PROGRESS,
    )
}