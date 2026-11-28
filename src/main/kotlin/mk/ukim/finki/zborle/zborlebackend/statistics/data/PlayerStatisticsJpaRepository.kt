package mk.ukim.finki.zborle.zborlebackend.statistics.data

import org.springframework.data.jpa.repository.JpaRepository

interface PlayerStatisticsJpaRepository : JpaRepository<PlayerStatisticsEntity, String>
