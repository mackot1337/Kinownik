package com.example.kinownik.viewmodels

import androidx.lifecycle.ViewModel
import com.example.kinownik.data.KinownikRepository
import com.example.kinownik.data.Place
import com.example.kinownik.data.Session
import com.example.kinownik.data.Title
import kotlinx.coroutines.flow.MutableStateFlow

class LibraryViewModel : ViewModel() {
    private val repo = KinownikRepository.get()
    val sessions = repo.sessions()
    val titles = repo.titles()
    val places = repo.places()
    val query = MutableStateFlow("")

    fun visibleSessions(
        sessions: List<Session>,
        titles: List<Title>,
        query: String
    ): List<Session> {
        val text = query.trim()
        val result = ArrayList<Session>()
        for (session in sessions) {
            val name = titleName(titles, session.titleId)
            val matches = text.isEmpty() || name.contains(text, ignoreCase = true)
            if (matches) {
                result.add(session)
            }
        }
        return result
    }

    fun titleOf(titles: List<Title>, titleId: Int): Title? {
        for (title in titles) {
            if (title.id == titleId) {
                return title
            }
        }
        return null
    }

    fun titleName(titles: List<Title>, titleId: Int): String {
        val title = titleOf(titles, titleId)
        if (title == null) {
            return ""
        }
        return title.name
    }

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
}
