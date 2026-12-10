package com.apps.rickmorty.ui.detail

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import com.apps.rickmorty.R
import com.apps.rickmorty.core.domain.model.Resource
import com.apps.rickmorty.core.domain.model.RmCharacter
import com.apps.rickmorty.databinding.ActivityDetailBinding
import com.bumptech.glide.Glide
import org.koin.androidx.viewmodel.ext.android.viewModel

class DetailActivity : AppCompatActivity() {

    private val viewModel: DetailViewModel by viewModel()
    private lateinit var binding: ActivityDetailBinding

    private var current: RmCharacter? = null
    private var isFav = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { _, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            binding.root.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val id = intent.getIntExtra(EXTRA_ID, -1)
        if (id == -1) {
            finish()
            return
        }

        viewModel.detail(id).observe(this) { res ->
            when (res) {
                is Resource.Loading -> binding.progress.isVisible = true
                is Resource.Success -> {
                    binding.progress.isVisible = false
                    binding.tvError.isVisible = false
                    current = res.data
                    binding.fabFavorite.isEnabled = true
                    show(res.data)
                }
                is Resource.Error -> {
                    binding.progress.isVisible = false
                    binding.tvError.isVisible = true
                    binding.tvError.text = res.message
                }
            }
        }

        viewModel.isFavorite(id).observe(this) { fav ->
            isFav = fav
            binding.fabFavorite.setImageResource(
                if (fav) R.drawable.ic_favorite else R.drawable.ic_favorite_border
            )
        }

        binding.fabFavorite.setOnClickListener {
            current?.let { viewModel.setFavorite(it, !isFav) }
        }
    }

    private fun show(c: RmCharacter) {
        binding.tvName.text = c.name
        binding.tvDetail.text = """
            Status: ${c.status}
            Spesies: ${c.species}
            Gender: ${c.gender}
            Asal: ${c.origin}
            Lokasi: ${c.location}
            Jumlah episode: ${c.episodeCount}
        """.trimIndent()
        Glide.with(this).load(c.image).into(binding.ivImage)
    }

    companion object {
        const val EXTRA_ID = "extra_id"
    }
}
