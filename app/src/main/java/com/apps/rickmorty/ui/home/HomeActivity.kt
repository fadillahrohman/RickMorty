package com.apps.rickmorty.ui.home

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import androidx.recyclerview.widget.GridLayoutManager
import com.apps.rickmorty.R
import com.apps.rickmorty.core.domain.model.Resource
import com.apps.rickmorty.databinding.ActivityHomeBinding
import com.apps.rickmorty.ui.detail.DetailActivity
import com.google.android.play.core.splitinstall.SplitInstallManagerFactory
import com.google.android.play.core.splitinstall.SplitInstallRequest
import com.google.android.play.core.splitinstall.SplitInstallSessionState
import com.google.android.play.core.splitinstall.SplitInstallStateUpdatedListener
import com.google.android.play.core.splitinstall.model.SplitInstallSessionStatus
import org.koin.androidx.viewmodel.ext.android.viewModel

class HomeActivity : AppCompatActivity() {

    private val viewModel: HomeViewModel by viewModel()
    private lateinit var binding: ActivityHomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { _, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            binding.root.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.toolbar.inflateMenu(R.menu.menu_home)
        binding.toolbar.setOnMenuItemClickListener { menuItem: MenuItem ->
            if (menuItem.itemId == R.id.action_favorite) {
                openFavorite()
            }
            true
        }

        val adapter = CharacterAdapter { character ->
            val intent = Intent(this, DetailActivity::class.java).apply {
                putExtra(DetailActivity.EXTRA_ID, character.id)
            }
            startActivity(intent)
        }
        binding.rvCharacters.layoutManager = GridLayoutManager(this, 2)
        binding.rvCharacters.adapter = adapter

        viewModel.characters.observe(this) { res ->
            when (res) {
                is Resource.Loading -> {
                    binding.progress.isVisible = true
                    binding.tvError.isVisible = false
                }
                is Resource.Success -> {
                    binding.progress.isVisible = false
                    binding.tvError.isVisible = res.data.isEmpty()
                    binding.tvError.text = if (res.data.isEmpty()) "Data kosong" else ""
                    adapter.submitList(res.data)
                }
                is Resource.Error -> {
                    binding.progress.isVisible = false
                    binding.tvError.isVisible = true
                    binding.tvError.text = res.message
                }
            }
        }
    }

    private fun openFavorite() {
        val manager = SplitInstallManagerFactory.create(this)
        if (manager.installedModules.contains("favorite")) {
            startFavorite()
            return
        }

        val listener = object : SplitInstallStateUpdatedListener {
            override fun onStateUpdate(state: SplitInstallSessionState) {
                when (state.status()) {
                    SplitInstallSessionStatus.INSTALLED -> {
                        manager.unregisterListener(this)
                        startFavorite()
                    }
                    SplitInstallSessionStatus.FAILED,
                    SplitInstallSessionStatus.CANCELED -> {
                        manager.unregisterListener(this)
                        Toast.makeText(this@HomeActivity, "Gagal memuat modul favorite", Toast.LENGTH_SHORT).show()
                    }
                    else -> {}
                }
            }
        }
        manager.registerListener(listener)

        val request = SplitInstallRequest.newBuilder()
            .addModule("favorite")
            .build()
        manager.startInstall(request)
    }

    private fun startFavorite() {
        try {
            val intent = Intent(this, Class.forName("com.apps.rickmorty.favorite.FavoriteActivity"))
            startActivity(intent)
        } catch (_: ClassNotFoundException) {
            Toast.makeText(this, "Modul favorite tidak ditemukan", Toast.LENGTH_SHORT).show()
        }
    }
}
