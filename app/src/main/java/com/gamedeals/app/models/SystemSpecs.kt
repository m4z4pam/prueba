package com.gamedeals.app.models

data class SystemSpecs(
    val ram: Int, // GB
    val gpu: String,
    val cpu: String,
    val storage: Int, // GB
    val os: String
)
