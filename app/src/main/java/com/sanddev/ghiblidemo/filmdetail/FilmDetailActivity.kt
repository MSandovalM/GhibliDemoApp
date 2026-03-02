package com.sanddev.ghiblidemo.filmdetail

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.os.BundleCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import coil3.load
import com.sanddev.ghiblidemo.R
import com.sanddev.ghiblidemo.databinding.ActivityFilmDetailBinding
import com.sanddev.ghiblidemo.models.Film
import androidx.core.view.isGone

class FilmDetailActivity : AppCompatActivity() {

    companion object {
        const val FILM_KEY = "film_key"
    }

    private lateinit var binding: ActivityFilmDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityFilmDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val extras = intent?.extras
        val film = extras?.let { data ->
            BundleCompat.getParcelable(data, FILM_KEY, Film::class.java)
        }

        if (film == null) {
            Toast.makeText(this, getString(R.string.error_showing_film), Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        binding.filmImage.load(film.image)
        binding.film = film

        binding.buttonMoreDetails.setOnClickListener {
            if (binding.layoutMoreDetails.isGone) {
                binding.layoutMoreDetails.visibility = View.VISIBLE
                binding.layoutMoreDetails.alpha = 0f
                binding.layoutMoreDetails.animate().alpha(1f).setDuration(300).start()
                binding.buttonMoreDetails.text = getString(R.string.less_details_film)
            } else {
                binding.layoutMoreDetails.animate().alpha(0f).setDuration(200)
                    .withEndAction { binding.layoutMoreDetails.visibility = View.GONE }.start()
                binding.buttonMoreDetails.text = getString(R.string.more_details_film)
            }
        }

        binding.buttonCloseDetail.setOnClickListener {
            finish()
        }
    }
}