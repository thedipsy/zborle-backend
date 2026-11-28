package mk.ukim.finki.zborle.zborlebackend.user.data

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.OffsetDateTime

@Entity
@Table(name = "users")
class UserEntity(

    @Id
    @Column(name = "uid", length = 128, nullable = false)
    val uid: String,

    @Column(name = "display_name", length = 50, nullable = false)
    var displayName: String,

    @Column(name = "created_at", nullable = false, updatable = false)
    val createdAt: OffsetDateTime = OffsetDateTime.now()
)