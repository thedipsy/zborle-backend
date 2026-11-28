package mk.ukim.finki.zborle.zborlebackend.user.data

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.OffsetDateTime

@Entity
@Table(name = "user_devices")
class UserDeviceEntity(

    @Id
    @Column(name = "device_id", length = 255, nullable = false)
    val deviceId: String,

    @Column(name = "user_id", length = 128, nullable = false)
    var userId: String,

    @Column(name = "installation_id", nullable = false, unique = true, columnDefinition = "TEXT")
    var installationId: String,

    @Column(name = "updated_at", nullable = false)
    var updatedAt: OffsetDateTime = OffsetDateTime.now()
)