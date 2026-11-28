package mk.ukim.finki.zborle.zborlebackend.messaging.data

import com.google.firebase.FirebaseApp
import com.google.firebase.messaging.FirebaseMessaging
import com.google.firebase.messaging.Message
import com.google.firebase.messaging.Notification
import org.springframework.stereotype.Service

@Service
class FirebaseNotificationSender(
    private val firebaseApp: FirebaseApp,
) {

    fun sendDailyReminders(installationIds: Collection<String>) {
        val uniqueIds = installationIds
            .filter { it.isNotBlank() }
            .distinct()

        if (uniqueIds.isEmpty()) return

        uniqueIds.chunked(500).forEach { batch ->
            val messages = batch.map { installationId ->
                Message.builder()
                    .setFid(installationId)
                    .setNotification(
                        Notification.builder()
                            .setTitle(NOTIFICATION_TITLE)
                            .setBody(NOTIFICATION_MESSAGE)
                            .build()
                    )
                    .putData("type", NOTIFICATION_DATA_TYPE)
                    .build()
            }

            try {
                FirebaseMessaging
                    .getInstance(firebaseApp)
                    .sendEach(messages)
            } catch (_: Exception) {
            }
        }
    }

    companion object {
        private const val NOTIFICATION_TITLE = "Денешниот збор те чека!"
        private const val NOTIFICATION_MESSAGE = "Твојот дневен предизвик сè уште те очекува."
        private const val NOTIFICATION_DATA_TYPE = "DAILY_REMINDER"
    }
}