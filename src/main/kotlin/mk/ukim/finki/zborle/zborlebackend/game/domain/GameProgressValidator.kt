package mk.ukim.finki.zborle.zborlebackend.game.domain

import mk.ukim.finki.zborle.zborlebackend.game.data.GameStatus
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Component
import org.springframework.web.server.ResponseStatusException

@Component
class GameProgressValidator {

    fun validateAndCalculateStatus(
        guesses: List<String>,
        dailyWord: String,
        allowedWords: Set<String>
    ): GameStatus {

        if (guesses.isEmpty() || guesses.size > 6) {
            throw invalidGuess("A game must contain between 1 and 6 guesses")
        }

        guesses.forEach { guess ->
            if (guess.length != 5) {
                throw invalidGuess("Every guess must contain 5 letters")
            }

            if (guess.lowercase() !in allowedWords) {
                throw invalidGuess("Guess is not in the dictionary")
            }

            if (guess == dailyWord) {
                return GameStatus.WON
            }
        }

        return if (guesses.size == 6) {
            GameStatus.LOST
        } else {
            GameStatus.IN_PROGRESS
        }
    }

    private fun invalidGuess(message: String): ResponseStatusException {
        return ResponseStatusException(
            HttpStatus.BAD_REQUEST,
            message
        )
    }
}
