package mk.ukim.finki.zborle.zborlebackend.statistics.domain

import mk.ukim.finki.zborle.zborlebackend.game.data.GameProgressJpaRepository
import mk.ukim.finki.zborle.zborlebackend.game.data.GameStatus
import mk.ukim.finki.zborle.zborlebackend.statistics.data.PlayerStatisticsEntity
import mk.ukim.finki.zborle.zborlebackend.statistics.data.PlayerStatisticsJpaRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDate
import java.time.ZoneOffset

@Service
class PlayerStatisticsService(
    private val statisticsRepository: PlayerStatisticsJpaRepository,
    private val gameProgressRepository: GameProgressJpaRepository
) : PlayerStatisticsServiceInterface {

    @Transactional
    override fun recalculateStatistics(userId: String): PlayerStatisticsEntity {
        val completedGames = gameProgressRepository
            .findAllByUserIdAndStatusIn(
                userId = userId,
                statuses = listOf(GameStatus.WON, GameStatus.LOST)
            )
            .sortedBy { it.gameDate }

        val wonGames = completedGames.filter {
            it.status == GameStatus.WON
        }

        val distribution = (1..6).associate { attempt ->
            attempt.toString() to wonGames.count {
                it.guesses.size == attempt
            }
        }

        var currentStreak = 0
        var maxStreak = 0
        var runningStreak = 0
        var previousWinDate: LocalDate? = null

        for (game in completedGames) {
            if (game.status == GameStatus.WON) {
                runningStreak = if (
                    previousWinDate != null &&
                    previousWinDate.plusDays(1) == game.gameDate
                ) {
                    runningStreak + 1
                } else {
                    1
                }

                maxStreak = maxOf(maxStreak, runningStreak)
                previousWinDate = game.gameDate
            } else {
                runningStreak = 0
                previousWinDate = null
            }
        }

        val lastCompletedDate = completedGames.lastOrNull()?.gameDate
        val lastWonDate = wonGames.lastOrNull()?.gameDate

        val today = LocalDate.now(ZoneOffset.UTC)

        currentStreak = if (
            lastWonDate != null &&
            (lastWonDate == today || lastWonDate == today.minusDays(1))
        ) {
            runningStreak
        } else {
            0
        }

        val statistics = statisticsRepository.findById(userId)
            .orElseGet {
                PlayerStatisticsEntity(userId = userId)
            }

        statistics.gamesPlayed = completedGames.size
        statistics.gamesWon = wonGames.size
        statistics.currentStreak = currentStreak
        statistics.maxStreak = maxStreak
        statistics.guessDistribution = distribution
        statistics.lastCompletedDate = lastCompletedDate
        statistics.lastWonDate = lastWonDate

        return statisticsRepository.save(statistics)
    }

    @Transactional(readOnly = true)
    override fun getStatistics(userId: String): PlayerStatisticsEntity? {
        return statisticsRepository.findById(userId).orElse(null)
    }
}
