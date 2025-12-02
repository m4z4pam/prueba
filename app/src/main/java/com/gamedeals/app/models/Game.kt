package com.gamedeals.app.models

import com.google.gson.annotations.SerializedName

data class Game(
    @SerializedName("dealID") val dealID: String,
    @SerializedName("title") val title: String,
    @SerializedName("normalPrice") val normalPrice: String,
    @SerializedName("salePrice") val salePrice: String,
    @SerializedName("savings") val savings: String,
    @SerializedName("thumb") val thumb: String,
    @SerializedName("steamRatingPercent") val steamRatingPercent: String?,
    // local fields
    val isCompatible: Boolean = true,
    val compatibilityReason: String = ""
)
