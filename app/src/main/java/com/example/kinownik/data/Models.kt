package com.example.kinownik.data

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

enum class TitleType {
    MOVIE,
    SERIES
}

enum class TitleStatus {
    TO_WATCH,
    IN_PROGRESS,
    WATCHED
}

@Entity
data class Place(
    @PrimaryKey(autoGenerate = true) val id: Int,
    val name: String,
    val latitude: Double?,
    val longitude: Double?
)

@Entity
data class Genre(
    @PrimaryKey(autoGenerate = true) val id: Int,
    val name: String,
    val tmdbId: Int?
)

@Entity
data class Title(
    @PrimaryKey(autoGenerate = true) val id: Int,
    val tmdbId: Int?,
    val name: String,
    val year: String,
    val type: TitleType,
    val description: String,
    val audienceRating: String,
    val myRating: Int?,
    val status: TitleStatus,
    val runtimeOrSeasons: String,
    val posterPath: String?,
    val trailerKey: String?,
    val soundtrackPath: String?
)

@Entity(
    foreignKeys = [
        ForeignKey(entity = Title::class, parentColumns = ["id"], childColumns = ["titleId"]),
        ForeignKey(entity = Place::class, parentColumns = ["id"], childColumns = ["placeId"])
    ],
    indices = [Index("titleId"), Index("placeId")]
)
data class Session(
    @PrimaryKey(autoGenerate = true) val id: Int,
    val titleId: Int,
    val date: String,
    val watchedRange: String,
    val placeId: Int?,
    val photoPath: String?
)

@Entity(
    primaryKeys = ["titleId", "genreId"],
    foreignKeys = [
        ForeignKey(entity = Title::class, parentColumns = ["id"], childColumns = ["titleId"]),
        ForeignKey(entity = Genre::class, parentColumns = ["id"], childColumns = ["genreId"])
    ],
    indices = [Index("genreId")]
)
data class TitleGenre(
    val titleId: Int,
    val genreId: Int
)

fun typeLabel(type: TitleType): String {
    return when (type) {
        TitleType.MOVIE -> "film"
        TitleType.SERIES -> "serial"
    }
}

fun statusLabel(status: TitleStatus): String {
    return when (status) {
        TitleStatus.TO_WATCH -> "Do obejrzenia"
        TitleStatus.IN_PROGRESS -> "W trakcie"
        TitleStatus.WATCHED -> "Obejrzane"
    }
}

fun dateInPolish(date: String): String {
    val parts = date.split("-")
    if (parts.size != 3) {
        return date
    }
    return "${parts[2]}.${parts[1]}.${parts[0]}"
}

fun monthName(date: String): String {
    val parts = date.split("-")
    if (parts.size != 3) {
        return date
    }
    val month = when (parts[1]) {
        "01" -> "styczeń"
        "02" -> "luty"
        "03" -> "marzec"
        "04" -> "kwiecień"
        "05" -> "maj"
        "06" -> "czerwiec"
        "07" -> "lipiec"
        "08" -> "sierpień"
        "09" -> "wrzesień"
        "10" -> "październik"
        "11" -> "listopad"
        "12" -> "grudzień"
        else -> parts[1]
    }
    return "$month ${parts[0]}"
}
