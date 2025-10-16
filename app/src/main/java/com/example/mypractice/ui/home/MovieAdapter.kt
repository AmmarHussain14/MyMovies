package com.example.mypractice.ui.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.mypractice.databinding.ItemMovieBinding
import com.example.mypractice.model.Movie

class MovieAdapter(
    private var items: List<Movie> = emptyList(),
    private val onClick: (Movie) -> Unit
) : RecyclerView.Adapter<MovieAdapter.ViewHolder>() {

    inner class ViewHolder(private val b: ItemMovieBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(m: Movie) {
            b.tvTitle.text = m.title
            b.tvYear.text = m.releaseDate ?: ""
            val url = m.posterFullUrl()
            Glide.with(b.ivPoster.context).load(url).into(b.ivPoster)
            b.root.setOnClickListener { onClick(m) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val b = ItemMovieBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(b)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) = holder.bind(items[position])
    override fun getItemCount() = items.size

    fun submitList(list: List<Movie>) {
        items = list
        notifyDataSetChanged()
    }
}
