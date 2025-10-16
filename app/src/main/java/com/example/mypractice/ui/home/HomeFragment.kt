package com.example.mypractice.ui.home

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mypractice.databinding.FragmentHomeBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class HomeFragment : Fragment() {

    private var _b: FragmentHomeBinding? = null
    private val b get() = _b!!
    private val vm: HomeViewModel by viewModels()
    private lateinit var adapter: MovieAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _b = FragmentHomeBinding.inflate(inflater, container, false)
        return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        Log.d("HomeFragment", "onViewCreated called")
        adapter = MovieAdapter(onClick = { movie ->
            // navigate via SafeArgs - assume we pass movie id and title
            val action = HomeFragmentDirections.actionHomeFragmentToMovieDetailsFragment(movie.title, movie.id)
            findNavController().navigate(action)
        })
        b.recyclerViewMovies.layoutManager = LinearLayoutManager(requireContext())
        b.recyclerViewMovies.adapter = adapter

        vm.moviesLiveData.observe(viewLifecycleOwner) { list ->
            adapter.submitList(list)
        }

        // trigger network refresh (refresh will update DB -> Flow -> LiveData)
        vm.refresh()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _b = null
    }
}
