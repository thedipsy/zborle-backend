package mk.ukim.finki.zborle.zborlebackend.statistics.data

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import org.hibernate.annotations.JdbcTypeCode
import org.hibernate.type.SqlTypes
import java.time.LocalDate

@Entity
@Table(name = "player_statistics")
class PlayerStatisticsEntity(

    @Id
    @Column(name = "user_id", length = 128, nullable = false)
    var userId: String,

    @Column(name = "games_played", nullable = false)
    var gamesPlayed: Int = 0,

    @Column(name = "games_won", nullable = false)
    var gamesWon: Int = 0,

    @Column(name = "current_streak", nullable = false)
    var currentStreak: Int = 0,

    @Column(name = "max_streak", nullable = false)
    var maxStreak: Int = 0,

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(
        name = "guess_distribution",
        columnDefinition = "jsonb",
        nullable = false
    )
    var guessDistribution: Map<String, Int> = mapOf(
        "1" to 0,
        "2" to 0,
        "3" to 0,
        "4" to 0,
        "5" to 0,
        "6" to 0
    ),

    @Column(name = "last_completed_date")
    var lastCompletedDate: LocalDate? = null,

    @Column(name = "last_won_date")
    var lastWonDate: LocalDate? = null
)
