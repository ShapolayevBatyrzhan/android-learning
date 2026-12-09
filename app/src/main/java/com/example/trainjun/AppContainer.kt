package com.example.trainjun

import android.content.Context
import androidx.room.Room
import com.example.trainjun.movie.MovieRepository
import com.example.trainjun.movie.TvMazeApi
import com.example.trainjun.notes.AppDatabase
import com.example.trainjun.notes.NoteRepository
import com.example.trainjun.quote.QuoteRepository
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

class AppContainer(context: Context) {
    private val database = Room.databaseBuilder(
        context,
        AppDatabase::class.java,
        "app_database"
    ).build()

    private val json = Json { ignoreUnknownKeys = true }

    private val retrofit = Retrofit.Builder()
        .baseUrl("https://api.tvmaze.com/")
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .build()

    private val tvApi = retrofit.create(TvMazeApi::class.java)

    val noteRepository = NoteRepository(database.noteDao())
    val movieRepository = MovieRepository(api = tvApi)

    val quoteRepository = QuoteRepository()
}