package com.example.mypractice.ui.details

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.navArgs
import com.bumptech.glide.Glide
import com.example.mypractice.databinding.FragmentMovieDetailsBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MovieDetailsFragment : Fragment() {

    private var _b: FragmentMovieDetailsBinding? = null
    private val b get() = _b!!
    private val args: MovieDetailsFragmentArgs by navArgs()
    private val vm: MovieDetailsViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _b = FragmentMovieDetailsBinding.inflate(inflater, container, false)
        return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        vm.movie.observe(viewLifecycleOwner) { movie ->
            if (movie == null) return@observe
            b.tvTitle.text = movie.title
            b.tvOverview.text = movie.overview
            b.tvRelease.text = movie.releaseDate ?: ""
            Glide.with(b.ivPoster.context).load(movie.posterFullUrl()).into(b.ivPoster)
            b.btnBookmark.text = if (movie.isBookmarked) "Unbookmark" else "Bookmark"
            b.btnBookmark.setOnClickListener {
                vm.toggleBookmark()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _b = null
    }
}
