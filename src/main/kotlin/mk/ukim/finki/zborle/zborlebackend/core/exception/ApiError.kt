package mk.ukim.finki.zborle.zborlebackend.core.exception

import java.time.OffsetDateTime

data class ApiError(
    val status: Int,
    val message: String,
    val timestamp: OffsetDateTime = OffsetDateTime.now()
)
