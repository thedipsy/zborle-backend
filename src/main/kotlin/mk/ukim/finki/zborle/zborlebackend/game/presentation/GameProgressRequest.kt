package mk.ukim.finki.zborle.zborlebackend.game.presentation

import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Size
import java.util.UUID

data class GameProgressRequest(
    @field:NotNull
    val deviceId: UUID,

    @field:NotNull
    val revision: Long,

    @field:Size(max = 6)
    val guesses: List<String>
)