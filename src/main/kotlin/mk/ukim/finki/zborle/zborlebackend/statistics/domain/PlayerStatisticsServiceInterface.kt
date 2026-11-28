package mk.ukim.finki.zborle.zborlebackend.statistics.domain

import mk.ukim.finki.zborle.zborlebackend.statistics.data.PlayerStatisticsEntity

interface PlayerStatisticsServiceInterface {

    fun recalculateStatistics(userId: String): PlayerStatisticsEntity

    fun getStatistics(userId: String): PlayerStatisticsEntity?
}