package mk.ukim.finki.zborle.zborlebackend.game.data

import org.springframework.data.jpa.repository.JpaRepository
import java.time.LocalDate
import java.util.UUID

interface GameProgressJpaRepository : JpaRepository<GameProgressEntity, UUID> {

    fun findByUserIdAndGameDate(
        userId: String,
        gameDate: LocalDate
    ): GameProgressEntity?

    fun findAllByUserIdAndStatusIn(
        userId: String,
        statuses: Collection<GameStatus>
    ): List<GameProgressEntity>

    fun findAllByGameDateAndStatusIn(
        gameDate: LocalDate,
        statuses: Collection<GameStatus>
    ): List<GameProgressEntity>
}
