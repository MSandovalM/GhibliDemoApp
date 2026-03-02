package com.sanddev.ghiblidemo.filmlist

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.snackbar.Snackbar
import com.sanddev.ghiblidemo.R
import com.sanddev.ghiblidemo.api.ApiResponseStatus
import com.sanddev.ghiblidemo.databinding.ActivityFilmListBinding
import com.sanddev.ghiblidemo.filmdetail.FilmDetailActivity
import com.sanddev.ghiblidemo.filmdetail.FilmDetailActivity.Companion.FILM_KEY
import com.sanddev.ghiblidemo.models.Film
import androidx.core.graphics.toColorInt


class FilmListActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFilmListBinding
    private val filmListViewModel: FilmListViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityFilmListBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupRecycler()
        setupSwipeRefresh()
        observeViewModel()

    }

    private fun setupRecycler() {
        binding.filmRecycler.layoutManager = LinearLayoutManager(this)

        val sectionAdapter = FilmSectionAdapter { film ->
            val intent = Intent(this, FilmDetailActivity::class.java)
            intent.putExtra(FILM_KEY, film)
            startActivity(intent)
        }
        binding.filmRecycler.adapter = sectionAdapter
    }

    private fun setupSwipeRefresh() {
        binding.swipeRefresh.setColorSchemeColors(
            getColor(android.R.color.white)
        )
        binding.swipeRefresh.setProgressBackgroundColorSchemeColor(
            "#8B5E3C".toColorInt()
        )

        binding.swipeRefresh.setOnRefreshListener {
            filmListViewModel.getFilmCollection()
        }
    }

    private fun observeViewModel() {
        filmListViewModel.filmList.observe(this) { filmList ->
            val sections = buildSections(filmList)
            (binding.filmRecycler.adapter as FilmSectionAdapter).submitList(sections)
        }

        filmListViewModel.status.observe(this) { status ->
            when (status) {
                is ApiResponseStatus.Loading -> {
                    val isFirstLoad = (binding.filmRecycler.adapter as FilmSectionAdapter).currentList.isEmpty()
                    binding.loadingWheel.visibility = if (isFirstLoad) View.VISIBLE else View.GONE
                }

                is ApiResponseStatus.Success -> {
                    binding.loadingWheel.visibility = View.GONE
                    binding.swipeRefresh.isRefreshing = false
                }

                is ApiResponseStatus.Error -> {
                    binding.loadingWheel.visibility = View.GONE
                    binding.swipeRefresh.isRefreshing = false
                    showErrorSnackBar(status.messageId)
                }
            }
        }
    }

    private fun showErrorSnackBar(messageId: Int) {
        Snackbar.make(binding.root, messageId, Snackbar.LENGTH_INDEFINITE)
            .setAction(R.string.retry) {
                filmListViewModel.getFilmCollection()
            }
            .setBackgroundTint("#1A1209".toColorInt())
            .setTextColor("#F5F0E8".toColorInt())
            .setActionTextColor("#8B5E3C".toColorInt())
            .show()
    }

    private fun buildSections(allFilms: List<Film>): List<FilmSection> {
        val recent = allFilms
            .sortedByDescending { it.releaseDate.toIntOrNull() ?: 0 }
            .take(10)

        val topRated = allFilms
            .sortedByDescending { it.rtScore.toIntOrNull() ?: 0 }
            .take(10)

        val hiddenGems = allFilms
            .sortedByDescending { it.rtScore.toIntOrNull() ?: 0 }
            .filterNot { f -> topRated.any { it.id == f.id } }
            .filterNot { f -> recent.any { it.id == f.id } }
            .take(10)

        return listOf(
            FilmSection(getString(R.string.recent_section), recent),
            FilmSection(getString(R.string.ranked_section), topRated),
            FilmSection(getString(R.string.hidden_section), hiddenGems)
        )
    }
}