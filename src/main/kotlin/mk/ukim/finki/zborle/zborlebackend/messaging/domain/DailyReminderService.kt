package mk.ukim.finki.zborle.zborlebackend.messaging.domain

import mk.ukim.finki.zborle.zborlebackend.game.data.GameProgressJpaRepository
import mk.ukim.finki.zborle.zborlebackend.game.data.GameStatus
import mk.ukim.finki.zborle.zborlebackend.messaging.data.FirebaseNotificationSender
import mk.ukim.finki.zborle.zborlebackend.user.data.UserDeviceRepository
import org.springframework.stereotype.Service
import java.time.LocalDate

@Service
class DailyReminderService(
    private val firebaseNotificationSender: FirebaseNotificationSender,
    private val gameProgressRepository: GameProgressJpaRepository,
    private val userDeviceRepository: UserDeviceRepository,
) {

    fun sendReminders() {
        val today = LocalDate.now()

        val completedGames = gameProgressRepository
            .findAllByGameDateAndStatusIn(
                gameDate = today,
                statuses = listOf(
                    GameStatus.WON,
                    GameStatus.LOST
                )
            )

        val completedUserIds = completedGames
            .map { it.userId }
            .toSet()

        val installationIds = if (completedUserIds.isEmpty()) {
            userDeviceRepository.findAll().map { it.installationId }
        } else {
            userDeviceRepository.findInstallationIdsByUserIdNotIn(completedUserIds)
        }.distinct()

        firebaseNotificationSender.sendDailyReminders(installationIds)
    }
}