package mk.ukim.finki.zborle.zborlebackend.user.data

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query

interface UserDeviceRepository :
    JpaRepository<UserDeviceEntity, String> {

    fun findByInstallationId(installationId: String): UserDeviceEntity?

    fun findAllByUserId(userId: String): List<UserDeviceEntity>

    fun deleteByDeviceIdAndUserId(
        deviceId: String,
        userId: String
    )

    @Query(
        """
    SELECT d.installationId
    FROM UserDeviceEntity d
    WHERE d.userId NOT IN :userIds
"""
    )
    fun findInstallationIdsByUserIdNotIn(
        userIds: Collection<String>
    ): List<String>
}