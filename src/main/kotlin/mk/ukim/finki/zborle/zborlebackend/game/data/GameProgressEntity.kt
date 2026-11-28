package mk.ukim.finki.zborle.zborlebackend.game.data

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import jakarta.persistence.UniqueConstraint
import jakarta.persistence.Version
import org.hibernate.annotations.JdbcTypeCode
import org.hibernate.annotations.UpdateTimestamp
import org.hibernate.type.SqlTypes
import java.time.LocalDate
import java.time.OffsetDateTime
import java.util.UUID

@Entity
@Table(
    name = "game_progress",
    uniqueConstraints = [
        UniqueConstraint(
            name = "uq_game_progress_user_date",
            columnNames = ["user_id", "game_date"]
        )
    ]
)
class GameProgressEntity(

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false)
    var id: UUID? = null,

    @Column(name = "user_id", length = 128, nullable = false)
    val userId: String,

    @Column(name = "origin_device_id", nullable = false)
    val originDeviceId: UUID,

    @Column(name = "game_date", nullable = false)
    val gameDate: LocalDate,

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(
        name = "guesses",
        columnDefinition = "jsonb",
        nullable = false
    )
    var guesses: List<String> = emptyList(),

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 20, nullable = false)
    var status: GameStatus = GameStatus.IN_PROGRESS,

    @Version
    @Column(name = "revision", nullable = false)
    var revision: Long = 0,

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    var updatedAt: OffsetDateTime = OffsetDateTime.now()
)
