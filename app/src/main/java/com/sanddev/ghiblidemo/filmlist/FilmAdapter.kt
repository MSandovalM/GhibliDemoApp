package com.sanddev.ghiblidemo.filmlist

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil3.load
import coil3.request.crossfade
import coil3.request.placeholder
import com.sanddev.ghiblidemo.R
import com.sanddev.ghiblidemo.databinding.FilmListItemBinding
import com.sanddev.ghiblidemo.models.Film

class FilmAdapter : ListAdapter<Film, FilmAdapter.FilmViewHolder>(DiffCallback) {

    companion object DiffCallback : DiffUtil.ItemCallback<Film>() {
        override fun areItemsTheSame(
            oldItem: Film,
            newItem: Film
        ): Boolean {
            return oldItem === newItem
        }

        override fun areContentsTheSame(
            oldItem: Film,
            newItem: Film
        ): Boolean {
            return oldItem.id == newItem.id
        }
    }

    private var onItemClickListener: ((Film) -> Unit)? = null
    fun setOnItemClickListener(onItemClickListener: (Film) -> Unit) {
        this.onItemClickListener = onItemClickListener
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): FilmViewHolder {
        val binding =
            FilmListItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return FilmViewHolder(binding)
    }

    override fun onBindViewHolder(filmViewHolder: FilmViewHolder, position: Int) {
        val film = getItem(position)
        filmViewHolder.bind(film)
    }

    inner class FilmViewHolder(val binding: FilmListItemBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(film: Film) {
            binding.filmListItemLayout.setOnClickListener {
                onItemClickListener?.invoke(film)
            }

            binding.filmTitle.text = film.title
            binding.filmShotDescription.text = film.description.toShort(40)
            binding.filmYear.text = film.releaseDate
            binding.filmRating.text = film.rtScore
            binding.filmImage.load(film.image) {
                crossfade(true)
                placeholder(android.R.color.darker_gray)
            }
        }
    }
}

private fun String.toShort(max: Int): String {
    val clean = trim().replace(Regex("\\s+"), " ")
    return if (clean.length <= max) clean else clean.take(max).trimEnd() + "…"
}