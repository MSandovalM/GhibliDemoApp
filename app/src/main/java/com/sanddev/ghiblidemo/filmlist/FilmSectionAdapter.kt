package com.sanddev.ghiblidemo.filmlist

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.sanddev.ghiblidemo.databinding.ItemFilmSectionBinding
import com.sanddev.ghiblidemo.models.Film

class FilmSectionAdapter(
    private val onFilmClick: (Film) -> Unit
) : ListAdapter<FilmSection, FilmSectionAdapter.SectionVH>(DiffCallback) {

    companion object DiffCallback : DiffUtil.ItemCallback<FilmSection>() {
        override fun areItemsTheSame(oldItem: FilmSection, newItem: FilmSection) =
            oldItem.title == newItem.title

        override fun areContentsTheSame(oldItem: FilmSection, newItem: FilmSection) =
            oldItem == newItem
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SectionVH {
        val binding =
            ItemFilmSectionBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return SectionVH(binding, onFilmClick)
    }

    override fun onBindViewHolder(holder: SectionVH, position: Int) {
        holder.bind(getItem(position))
    }

    class SectionVH(
        private val binding: ItemFilmSectionBinding,
        private val onFilmClick: (Film) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        private val filmAdapter = FilmAdapter()

        init {
            binding.sectionRecycler.layoutManager =
                LinearLayoutManager(binding.root.context, LinearLayoutManager.HORIZONTAL, false)

            binding.sectionRecycler.adapter = filmAdapter

            filmAdapter.setOnItemClickListener { film ->
                onFilmClick(film)
            }
        }

        fun bind(section: FilmSection) {
            binding.sectionTitle.text = section.title
            filmAdapter.submitList(section.films)
        }
    }

}