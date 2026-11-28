package mk.ukim.finki.zborle.zborlebackend.user.domain

import mk.ukim.finki.zborle.zborlebackend.user.data.UserDeviceEntity
import mk.ukim.finki.zborle.zborlebackend.user.data.UserDeviceRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.OffsetDateTime

@Service
class UserDeviceService(
    private val userDeviceRepository: UserDeviceRepository
) : UserDeviceServiceInterface {

    @Transactional
    override fun registerDevice(
        userId: String,
        deviceId: String,
        installationId: String
    ) {
        val existingToken = userDeviceRepository.findByInstallationId(installationId)

        if (existingToken != null && existingToken.deviceId != deviceId) {
            userDeviceRepository.delete(existingToken)
            userDeviceRepository.flush()
        }

        val device = userDeviceRepository
            .findById(deviceId)
            .orElse(null)

        if (device == null) {
            userDeviceRepository.save(
                UserDeviceEntity(
                    deviceId = deviceId,
                    userId = userId,
                    installationId = installationId
                )
            )
        } else {
            device.userId = userId
            device.installationId = installationId
            device.updatedAt = OffsetDateTime.now()
        }
    }

    @Transactional
    override fun unregisterDevice(
        userId: String,
        deviceId: String
    ) {
        userDeviceRepository.deleteByDeviceIdAndUserId(
            deviceId = deviceId,
            userId = userId
        )
    }
}