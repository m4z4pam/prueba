package com.gamedeals.app

import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.gamedeals.app.adapters.GameAdapter
import com.gamedeals.app.databinding.ActivityMainBinding
import com.gamedeals.app.models.SystemSpecs
import com.gamedeals.app.viewmodel.GameViewModel

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var vm: GameViewModel
    private lateinit var adapter: GameAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        vm = ViewModelProvider(this)[GameViewModel::class.java]
        adapter = GameAdapter(emptyList()) { game ->
            val status = if (game.isCompatible) "Compatible" else game.compatibilityReason
            Toast.makeText(this, "${game.title} - $status", Toast.LENGTH_LONG).show()

        }

        binding.rvGames.layoutManager = LinearLayoutManager(this)
        binding.rvGames.adapter = adapter

        setupButtons()
        observeViewModel()
        loadSavedSpecs()
    }

    private fun setupButtons() {
        binding.btnLoad.setOnClickListener {
            val ram = binding.etRam.text.toString().toIntOrNull() ?: 8
            val storage = binding.etStorage.text.toString().toIntOrNull() ?: 256
            val gpu = binding.etGpu.text.toString().ifBlank { "GTX 960" }
            val cpu = binding.etCpu.text.toString().ifBlank { "i5" }
            val specs = SystemSpecs(ram, gpu, cpu, storage, "Windows")
            saveSpecs(specs)
            vm.setUserSpecs(specs)
            vm.loadGames()
        }

        binding.btnCompatible.setOnClickListener {
            vm.filterCompatible()
        }

        binding.btnAll.setOnClickListener {
            vm.loadGames()
        }
    }

    private fun observeViewModel() {
        vm.games.observe(this) { list ->
            adapter.update(list)
            binding.tvCount.text = "Juegos: ${'$'}{list.size}"
        }
        vm.loading.observe(this) { loading ->
            binding.progressBar.visibility = if (loading) View.VISIBLE else View.GONE
        }
        vm.error.observe(this) { err ->
            err?.let { Toast.makeText(this, it, Toast.LENGTH_LONG).show() }
        }
    }

    private fun saveSpecs(specs: SystemSpecs) {
        val pref = getSharedPreferences("gd_prefs", Context.MODE_PRIVATE)
        pref.edit().putInt("ram", specs.ram).putInt("storage", specs.storage)
            .putString("gpu", specs.gpu).putString("cpu", specs.cpu).apply()
    }

    private fun loadSavedSpecs() {
        val pref = getSharedPreferences("gd_prefs", Context.MODE_PRIVATE)
        val ram = pref.getInt("ram", 16)
        val storage = pref.getInt("storage", 500)
        val gpu = pref.getString("gpu", "GTX 1660") ?: "GTX 1660"
        val cpu = pref.getString("cpu", "i5-9400") ?: "i5-9400"
        binding.etRam.setText(ram.toString())
        binding.etStorage.setText(storage.toString())
        binding.etGpu.setText(gpu)
        binding.etCpu.setText(cpu)
        vm.setUserSpecs(SystemSpecs(ram, gpu, cpu, storage, "Windows"))
        vm.loadGames()
    }
}
