package com.example.mypractice.ui.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.mypractice.model.Movie
import com.example.mypractice.repository.MovieRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repo: MovieRepository
) : ViewModel() {

    // Expose LiveData backed by Flow of cached movies (shows now playing/trending mixed)
    val moviesLiveData: LiveData<List<Movie>> = repo.observeNowPlaying()
        .asLiveData()

    // Trigger a refresh from network (called on fragment start)
    fun refresh() {
        viewModelScope.launch {
            try {
                repo.refreshNowPlaying()
                repo.refreshTrending()
            } catch (t: Throwable) {
                // handle/error reporting
            }
        }
    }
}