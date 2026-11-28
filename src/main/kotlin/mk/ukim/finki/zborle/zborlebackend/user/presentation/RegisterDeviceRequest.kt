package mk.ukim.finki.zborle.zborlebackend.user.presentation

import jakarta.validation.constraints.NotBlank

data class RegisterDeviceRequest(

    @field:NotBlank
    val installationId: String
)