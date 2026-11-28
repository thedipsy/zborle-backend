package mk.ukim.finki.zborle.zborlebackend.user.presentation


import jakarta.validation.Valid
import mk.ukim.finki.zborle.zborlebackend.user.domain.UserDeviceService
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*
import java.security.Principal

@RestController
@RequestMapping("/api/users/me/devices")
class UserDeviceController(
    private val userDeviceService: UserDeviceService,
) {

    @PutMapping("/{deviceId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun registerDevice(
        principal: Principal,
        @PathVariable deviceId: String,
        @Valid @RequestBody request: RegisterDeviceRequest
    ) {
        userDeviceService.registerDevice(
            userId = principal.name,
            deviceId = deviceId,
            installationId = request.installationId
        )
    }

    @DeleteMapping("/{deviceId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun unregisterDevice(
        principal: Principal,
        @PathVariable deviceId: String
    ) {
        userDeviceService.unregisterDevice(
            userId = principal.name,
            deviceId = deviceId
        )
    }
}