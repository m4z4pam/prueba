package com.gamedeals.app.models

data class GameRequirements(
    val minRam: Int,
    val recRam: Int,
    val minGpu: String,
    val recGpu: String,
    val minCpu: String,
    val recCpu: String,
    val storage: Int
)
