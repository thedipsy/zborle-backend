package mk.ukim.finki.zborle.zborlebackend.user.domain

import mk.ukim.finki.zborle.zborlebackend.user.data.UserEntity

interface UserServiceInterface {

    fun getUser(uid: String): UserEntity?

    fun createUser(uid: String, displayName: String): UserEntity
}