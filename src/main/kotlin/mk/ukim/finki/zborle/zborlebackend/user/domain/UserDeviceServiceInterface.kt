package mk.ukim.finki.zborle.zborlebackend.user.domain

interface UserDeviceServiceInterface {
    fun registerDevice(
        userId: String,
        deviceId: String,
        installationId: String
    )

    fun unregisterDevice(
        userId: String,
        deviceId: String
    )
}