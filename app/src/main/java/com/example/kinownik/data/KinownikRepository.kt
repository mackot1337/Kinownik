package com.example.kinownik.data

import android.content.Context
import kotlinx.coroutines.flow.Flow

class KinownikRepository private constructor(
    private val dao: KinownikDao
) {
    fun titlesToWatch(): Flow<List<Title>> {
        return dao.titlesToWatch()
    }

    fun titles(): Flow<List<Title>> {
        return dao.titles()
    }

    fun title(id: Int): Flow<Title?> {
        return dao.title(id)
    }

    fun sessions(): Flow<List<Session>> {
        return dao.sessions()
    }

    fun sessionsOf(titleId: Int): Flow<List<Session>> {
        return dao.sessionsOf(titleId)
    }

    fun places(): Flow<List<Place>> {
        return dao.places()
    }

    fun genres(): Flow<List<Genre>> {
        return dao.genres()
    }

    fun titleGenres(titleId: Int): Flow<List<TitleGenre>> {
        return dao.titleGenres(titleId)
    }

    suspend fun seedIfEmpty() {
        if (dao.titleCount() > 0) {
            return
        }
        dao.insertSample(
            SampleData.places,
            SampleData.genres,
            SampleData.titles,
            SampleData.sessions,
            SampleData.titleGenres
        )
    }

    suspend fun addTrialTitle() {
        dao.insertTitle(
            Title(
                id = 0,
                tmdbId = null,
                name = "Próbny tytuł",
                year = "2026",
                type = TitleType.MOVIE,
                description = "Dopisany z przycisku. Zostaje po zamknięciu aplikacji.",
                audienceRating = "0",
                myRating = null,
                status = TitleStatus.TO_WATCH,
                runtimeOrSeasons = "90 min",
                posterPath = null,
                trailerKey = null,
                soundtrackPath = null
            )
        )
    }

    companion object {
        private var instance: KinownikRepository? = null

        suspend fun open(context: Context) {
            val current = instance
            if (current != null) {
                return
            }
            val created = KinownikRepository(AppDatabase.open(context).dao())
            instance = created
            created.seedIfEmpty()
        }

        fun get(): KinownikRepository {
            val current = instance
            if (current == null) {
                error("Baza nie jest otwarta")
            }
            return current
        }
    }
}
