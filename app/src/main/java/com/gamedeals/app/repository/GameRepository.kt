package com.gamedeals.app.repository

import com.gamedeals.app.models.Game
import com.gamedeals.app.models.GameRequirements
import com.gamedeals.app.models.SystemSpecs
import com.gamedeals.app.network.RetrofitClient

class GameRepository {
    private val api = RetrofitClient.service

    suspend fun getGames(): List<Game> {
        return try {
            api.getDeals()
        } catch (e: Exception) {
            emptyList()
        }
    }

    fun checkCompatibility(game: Game, specs: SystemSpecs): Game {
        val requirements = getGameRequirements(game.title)

        val isCompatible = specs.ram >= requirements.minRam && specs.storage >= requirements.storage
        val reason = if (!isCompatible) {
            val parts = mutableListOf<String>()
            if (specs.ram < requirements.minRam) parts.add("RAM ${requirements.minRam}GB")
            if (specs.storage < requirements.storage) parts.add("Almacenamiento ${requirements.storage}GB")
            "Requiere: ${parts.joinToString(", ")}"
        } else ""

        return game.copy(
            isCompatible = isCompatible,
            compatibilityReason = reason
        )
    }

    private fun getGameRequirements(title: String): GameRequirements {
        val base = (title.length % 8) + 4
        val storage = when {
            title.contains("Call", ignoreCase = true) -> 80
            title.contains("Cyber", ignoreCase = true) -> 70
            else -> 30 + (title.length % 50)
        }
        return GameRequirements(
            minRam = base,
            recRam = base + 4,
            minGpu = "GTX 960",
            recGpu = "GTX 1060",
            minCpu = "i5",
            recCpu = "i7",
            storage = storage
        )
    }
}
