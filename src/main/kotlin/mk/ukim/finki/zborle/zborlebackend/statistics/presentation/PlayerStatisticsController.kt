package mk.ukim.finki.zborle.zborlebackend.statistics.presentation

import mk.ukim.finki.zborle.zborlebackend.statistics.domain.PlayerStatisticsService
import org.springframework.security.core.Authentication
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/statistics")
class PlayerStatisticsController(
    private val statisticsService: PlayerStatisticsService
) {

    @GetMapping
    fun getMyStatistics(
        authentication: Authentication
    ): PlayerStatisticsResponse {
        val userId = authentication.name

        val statistics = statisticsService.getStatistics(userId)
            ?: statisticsService.recalculateStatistics(userId)

        return statistics.toResponse()
    }
}
