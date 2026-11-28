package mk.ukim.finki.zborle.zborlebackend.user.domain

import mk.ukim.finki.zborle.zborlebackend.user.data.UserEntity
import mk.ukim.finki.zborle.zborlebackend.user.data.UserJpaRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class UserService(
    private val userRepository: UserJpaRepository,
) : UserServiceInterface {
    @Transactional(readOnly = true)
    override fun getUser(uid: String): UserEntity? =
        userRepository.findById(uid).orElse(null)

    @Transactional
    override fun createUser(uid: String, displayName: String): UserEntity {
        require(displayName.isNotBlank()) { "Display name cannot be blank" }
        require(displayName.length <= 50) { "Display name cannot exceed 50 characters" }

        val existingUser = userRepository.findById(uid).orElse(null)
        if (existingUser != null) {
            return existingUser
        }

        val newUser = UserEntity(uid = uid, displayName = displayName.trim())
        return userRepository.save(newUser)

    }
}