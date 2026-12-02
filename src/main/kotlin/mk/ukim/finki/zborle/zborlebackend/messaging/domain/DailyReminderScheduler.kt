package mk.ukim.finki.zborle.zborlebackend.messaging.domain

import org.springframework.scheduling.annotation.Scheduled
import org.springframework.stereotype.Component

@Component
class DailyReminderScheduler(
    private val dailyReminderService: DailyReminderService,
) {

    @Scheduled(
        cron = "0 00 19 * * *",
        zone = "Europe/Skopje"
    )
    fun sendDailyReminders() {
        dailyReminderService.sendReminders()
    }
}