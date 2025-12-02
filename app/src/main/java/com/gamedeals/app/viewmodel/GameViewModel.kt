package com.gamedeals.app.viewmodel

import androidx.lifecycle.*
import com.gamedeals.app.models.Game
import com.gamedeals.app.models.SystemSpecs
import com.gamedeals.app.repository.GameRepository
import kotlinx.coroutines.launch

class GameViewModel : ViewModel() {
    private val repository = GameRepository()

    private val _games = MutableLiveData<List<Game>>(emptyList())
    val games: LiveData<List<Game>> = _games

    private val _loading = MutableLiveData(false)
    val loading: LiveData<Boolean> = _loading

    private val _error = MutableLiveData<String?>(null)
    val error: LiveData<String?> = _error

    private var userSpecs: SystemSpecs = SystemSpecs(16, "GTX 1660", "i5-9400", 500, "Windows 10")

    fun setUserSpecs(specs: SystemSpecs) {
        userSpecs = specs
    }

    fun loadGames() {
        viewModelScope.launch {
            _loading.value = true
            _error.value = null
            try {
                val list = repository.getGames()
                val checked = list.map { repository.checkCompatibility(it, userSpecs) }
                _games.value = checked
            } catch (e: Exception) {
                _error.value = e.message
            } finally {
                _loading.value = false
            }
        }
    }

    fun filterCompatible() {
        _games.value = _games.value?.filter { it.isCompatible }
    }
}
