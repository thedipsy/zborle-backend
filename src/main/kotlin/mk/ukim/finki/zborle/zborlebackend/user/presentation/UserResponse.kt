package mk.ukim.finki.zborle.zborlebackend.user.presentation

import mk.ukim.finki.zborle.zborlebackend.user.data.UserEntity

data class UserResponse(
    val uid: String,
    val displayName: String,
)

fun UserEntity.toResponse() = UserResponse(uid = uid, displayName = displayName)