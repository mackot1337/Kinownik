package com.example.kinownik.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface KinownikDao {
    @Query("SELECT COUNT(*) FROM Title")
    suspend fun titleCount(): Int

    @Insert
    suspend fun insertPlaces(places: List<Place>)

    @Insert
    suspend fun insertGenres(genres: List<Genre>)

    @Insert
    suspend fun insertTitles(titles: List<Title>)

    @Insert
    suspend fun insertTitle(title: Title)

    @Insert
    suspend fun insertSessions(sessions: List<Session>)

    @Insert
    suspend fun insertTitleGenres(links: List<TitleGenre>)

    @Transaction
    suspend fun insertSample(
        places: List<Place>,
        genres: List<Genre>,
        titles: List<Title>,
        sessions: List<Session>,
        links: List<TitleGenre>
    ) {
        insertPlaces(places)
        insertGenres(genres)
        insertTitles(titles)
        insertSessions(sessions)
        insertTitleGenres(links)
    }

    @Query("SELECT * FROM Title WHERE status = 'TO_WATCH'")
    fun titlesToWatch(): Flow<List<Title>>

    @Query("SELECT * FROM Title")
    fun titles(): Flow<List<Title>>

    @Query("SELECT * FROM Title WHERE id = :id")
    fun title(id: Int): Flow<Title?>

    @Query("SELECT * FROM Session ORDER BY date DESC")
    fun sessions(): Flow<List<Session>>

    @Query("SELECT * FROM Session WHERE titleId = :titleId ORDER BY date DESC")
    fun sessionsOf(titleId: Int): Flow<List<Session>>

    @Query("SELECT * FROM Place")
    fun places(): Flow<List<Place>>

    @Query("SELECT * FROM Genre")
    fun genres(): Flow<List<Genre>>

    @Query("SELECT * FROM TitleGenre WHERE titleId = :titleId")
    fun titleGenres(titleId: Int): Flow<List<TitleGenre>>
}
