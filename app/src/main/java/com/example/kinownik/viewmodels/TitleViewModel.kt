package com.example.kinownik.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.kinownik.data.Genre
import com.example.kinownik.data.KinownikRepository
import com.example.kinownik.data.Place
import com.example.kinownik.data.TitleGenre

class TitleViewModel(private val titleId: Int) : ViewModel() {
    private val repo = KinownikRepository.get()
    val title = repo.title(titleId)
    val sessions = repo.sessionsOf(titleId)
    val places = repo.places()
    val genres = repo.genres()
    val titleGenres = repo.titleGenres(titleId)

    fun placeName(places: List<Place>, placeId: Int?): String {
        if (placeId == null) {
            return ""
        }
        for (place in places) {
            if (place.id == placeId) {
                return place.name
            }
        }
        return ""
    }

    fun genreNames(genres: List<Genre>, links: List<TitleGenre>): String {
        var text = ""
        for (link in links) {
            if (link.titleId != titleId) {
                continue
            }
            for (genre in genres) {
                if (genre.id != link.genreId) {
                    continue
                }
                if (text.isEmpty()) {
                    text = genre.name
                } else {
                    text = text + ", " + genre.name
                }
            }
        }
        return text
    }
}

class TitleViewModelFactory(private val titleId: Int) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        @Suppress("UNCHECKED_CAST")
        return TitleViewModel(titleId) as T
    }
}
