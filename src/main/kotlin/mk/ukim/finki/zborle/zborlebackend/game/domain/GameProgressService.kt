package mk.ukim.finki.zborle.zborlebackend.game.domain

import mk.ukim.finki.zborle.zborlebackend.game.data.GameProgressEntity
import mk.ukim.finki.zborle.zborlebackend.game.data.GameProgressJpaRepository
import mk.ukim.finki.zborle.zborlebackend.game.data.GameStatus
import mk.ukim.finki.zborle.zborlebackend.game.presentation.GameProgressRequest
import mk.ukim.finki.zborle.zborlebackend.game.presentation.GameProgressResponse
import mk.ukim.finki.zborle.zborlebackend.game.presentation.toResponse
import mk.ukim.finki.zborle.zborlebackend.statistics.domain.PlayerStatisticsService
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import org.springframework.web.server.ResponseStatusException
import java.time.LocalDate
import java.util.*

@Service
class GameProgressService(
    private val gameProgressRepository: GameProgressJpaRepository,
    private val validator: GameProgressValidator,
    private val dailyWordProvider: DailyWordProvider,
    private val statisticsService: PlayerStatisticsService,
) : GameProgressServiceInterface {

    @Transactional(readOnly = true)
    override fun getProgress(
        userId: String,
        gameDate: LocalDate,
        deviceId: UUID
    ): GameProgressResponse? {
        val progress = gameProgressRepository
            .findByUserIdAndGameDate(userId, gameDate)
            ?: return null

        return progress.toResponse(deviceId)
    }

    @Transactional
    override fun syncProgress(
        userId: String,
        gameDate: LocalDate,
        request: GameProgressRequest,
    ): GameProgressResponse {
        val existing = gameProgressRepository.findByUserIdAndGameDate(userId, gameDate)

        if (existing == null) {
            if (request.guesses.isEmpty()) {
                throw ResponseStatusException(HttpStatus.BAD_REQUEST, NO_GUESSES)
            }

            val calculatedStatus = calculateStatus(
                gameDate = gameDate,
                guesses = request.guesses
            )

            val progress = GameProgressEntity(
                userId = userId,
                originDeviceId = request.deviceId,
                gameDate = gameDate,
                guesses = request.guesses,
                status = calculatedStatus
            )

            val saved = gameProgressRepository.saveAndFlush(progress)

            if (saved.status != GameStatus.IN_PROGRESS) {
                statisticsService.recalculateStatistics(userId)
            }

            return saved.toResponse(request.deviceId)
        }

        if (existing.originDeviceId != request.deviceId) {
            throw ResponseStatusException(HttpStatus.CONFLICT, ANOTHER_DEVICE_OWNER)
        }

        // An identical request is an idempotent retry.
        if (existing.guesses == request.guesses) {
            return existing.toResponse(request.deviceId)
        }

        if (existing.status != GameStatus.IN_PROGRESS) {
            throw ResponseStatusException(HttpStatus.CONFLICT, COMPLETED_GAME)
        }

        // Prevent replacing or removing previously accepted guesses.
        if (request.guesses.size <= existing.guesses.size ||
            request.guesses.take(existing.guesses.size) != existing.guesses
        ) {
            throw ResponseStatusException(HttpStatus.CONFLICT, GUESS_MUST_EXTEND_PROGRESS)
        }

        // Validate the complete guess history and calculate game status.
        val calculatedStatus = calculateStatus(
            gameDate = gameDate,
            guesses = request.guesses
        )
        existing.guesses = request.guesses
        existing.status = calculatedStatus

        val saved = gameProgressRepository.saveAndFlush(existing)

        if (saved.status != GameStatus.IN_PROGRESS) {
            statisticsService.recalculateStatistics(userId)
        }

        return saved.toResponse(request.deviceId)
    }

    private fun calculateStatus(
        gameDate: LocalDate,
        guesses: List<String>
    ): GameStatus {
        return validator.validateAndCalculateStatus(
            guesses = guesses,
            dailyWord = dailyWordProvider.getWord(gameDate),
            allowedWords = dailyWordProvider.getAllowedWords()
        )
    }

    companion object {
        private const val NO_GUESSES = "Cannot claim a game without guesses"
        private const val BAD_REVISION = "Expected revision 0 for a new game"
        private const val ANOTHER_DEVICE_OWNER = "Another device owns this game"
        private const val COMPLETED_GAME = "Game is already completed"
        private const val OUTDATED_GAME = "Outdated game revision"
        private const val GUESS_MUST_EXTEND_PROGRESS = "Submitted guesses must extend existing progress"
    }
}
