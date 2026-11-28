package mk.ukim.finki.zborle.zborlebackend.core.exception

import jakarta.validation.ConstraintViolationException
import org.springframework.dao.DataIntegrityViolationException
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.http.converter.HttpMessageNotReadableException
import org.springframework.orm.ObjectOptimisticLockingFailureException
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice
import org.springframework.web.server.ResponseStatusException

@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(ResponseStatusException::class)
    fun handleResponseStatusException(
        exception: ResponseStatusException
    ): ResponseEntity<ApiError> {
        val status = exception.statusCode

        return ResponseEntity.status(status).body(
            ApiError(
                status = status.value(),
                message = exception.reason ?: "Request failed"
            )
        )
    }

    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleValidationException(
        exception: MethodArgumentNotValidException
    ): ResponseEntity<ApiError> {
        val message = exception.bindingResult.fieldErrors
            .firstOrNull()
            ?.let { "${it.field}: ${it.defaultMessage}" }
            ?: "Invalid request"

        return error(HttpStatus.BAD_REQUEST, message)
    }

    @ExceptionHandler(HttpMessageNotReadableException::class)
    fun handleInvalidBody(
        exception: HttpMessageNotReadableException
    ): ResponseEntity<ApiError> {
        return error(
            HttpStatus.BAD_REQUEST,
            "Invalid request body"
        )
    }

    @ExceptionHandler(ObjectOptimisticLockingFailureException::class)
    fun handleOptimisticLock(
        exception: ObjectOptimisticLockingFailureException
    ): ResponseEntity<ApiError> {
        return error(
            HttpStatus.CONFLICT,
            "Game progress was modified by another request"
        )
    }

    @ExceptionHandler(DataIntegrityViolationException::class)
    fun handleDataIntegrityViolation(
        exception: DataIntegrityViolationException
    ): ResponseEntity<ApiError> {
        return error(
            HttpStatus.CONFLICT,
            "Database constraint conflict"
        )
    }

    @ExceptionHandler(ConstraintViolationException::class)
    fun handleConstraintViolation(
        exception: ConstraintViolationException
    ): ResponseEntity<ApiError> {
        return error(
            HttpStatus.BAD_REQUEST,
            "Validation constraint violated"
        )
    }

    private fun error(
        status: HttpStatus,
        message: String
    ): ResponseEntity<ApiError> {
        return ResponseEntity.status(status).body(
            ApiError(
                status = status.value(),
                message = message
            )
        )
    }
}
