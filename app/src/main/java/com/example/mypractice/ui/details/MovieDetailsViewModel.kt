package com.example.mypractice.ui.details

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mypractice.model.Movie
import com.example.mypractice.repository.MovieRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MovieDetailsViewModel @Inject constructor(
    private val repo: MovieRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _movie = MutableLiveData<Movie?>()
    val movie: LiveData<Movie?> = _movie

    init {
        val movieIdArg = savedStateHandle.get<Int>("movieId") // if you pass ID via SafeArgs
        val titleArg = savedStateHandle.get<String>("movieTitle") // fallback if you passed title
        // load details using id if present; otherwise you can show title only
        if (movieIdArg != null) {
            viewModelScope.launch {
                _movie.value = repo.getMovieDetails(movieIdArg)
            }
        } else if (titleArg != null) {
            // create a light movie from title
            _movie.value = Movie(-1, titleArg, null, null, null, false)
        }
    }

    fun toggleBookmark() {
        val m = _movie.value ?: return
        if (m.id == -1) return // cannot bookmark no-id
        viewModelScope.launch {
            repo.setBookmarked(m.id, !m.isBookmarked)
            // update local view (best to re-fetch from DB in real app)
            _movie.value = repo.getMovieDetails(m.id)
        }
    }
}
