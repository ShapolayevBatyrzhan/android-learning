package com.example.trainjun.quote

import kotlinx.coroutines.delay
import java.io.IOException
import kotlin.random.Random
import kotlin.time.Duration.Companion.milliseconds

class QuoteRepository {
    private val quotes = listOf<String>("dsadsadas", "dsadsadsa", "21ewerfgdsdsaxcz", "bvcbcdsa")
     suspend fun getQuotes(): List<String> {
        delay(2000.milliseconds)

        if (Random.nextInt(3) == 0) throw IOException("Нет сети")

        return quotes.shuffled()
    }
}