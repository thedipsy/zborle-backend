package mk.ukim.finki.zborle.zborlebackend.statistics.presentation

import mk.ukim.finki.zborle.zborlebackend.statistics.data.PlayerStatisticsEntity

data class PlayerStatisticsResponse(
    val gamesPlayed: Int,
    val gamesWon: Int,
    val winPercentage: Double,
    val currentStreak: Int,
    val maxStreak: Int,
    val guessDistribution: Map<String, Int>
)

fun PlayerStatisticsEntity.toResponse() = PlayerStatisticsResponse(
    gamesPlayed = gamesPlayed,
    gamesWon = gamesWon,
    winPercentage = if (gamesPlayed == 0) {
        0.0
    } else {
        gamesWon * 100.0 / gamesPlayed
    },
    currentStreak = currentStreak,
    maxStreak = maxStreak,
    guessDistribution = guessDistribution
)
