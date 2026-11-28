package mk.ukim.finki.zborle.zborlebackend.game.domain

import org.springframework.core.io.ClassPathResource
import org.springframework.stereotype.Component
import java.time.LocalDate

@Component
class DailyWordProvider {

    private val words: List<String> by lazy {
        loadWords()
            .distinct()
            .sorted()
            .deterministicShuffle(seed = 123456789L)
    }

    private val wordsSet: Set<String> by lazy {
        words.toSet()
    }

    fun getWords() =
        loadWords()
            .map { it.trim().uppercase() }
            .filter { it.isNotEmpty() }
            .toSet()

    fun getWord(date: LocalDate): String {
        val words = getWords()
            .distinct()
            .sorted()
            .deterministicShuffle(seed = 123456789L)

        val dayIndex = date.toEpochDay()
        val wordIndex = dayIndex.mod(words.size)

        return words[wordIndex]
    }

    fun getAllowedWords(): Set<String> = wordsSet

    private fun loadWords(): List<String> {
        return ClassPathResource("files/daily_words.txt")
            .inputStream
            .bufferedReader(Charsets.UTF_8)
            .use { reader ->
                reader.lineSequence()
                    .map { it.trim() }
                    .filter { it.isNotBlank() }
                    .toList()
            }
            .also {
                require(it.isNotEmpty()) {
                    "Daily word dictionary cannot be empty"
                }
            }
    }

    fun List<String>.deterministicShuffle(seed: Long): List<String> {
        val result = toMutableList()
        var state = seed

        for (i in result.lastIndex downTo 1) {
            state = (state * 1664525L + 1013904223L) and 0xFFFFFFFFL

            val j = (state % (i + 1)).toInt()

            val temp = result[i]
            result[i] = result[j]
            result[j] = temp
        }

        return result
    }
}