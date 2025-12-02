package com.gamedeals.app.network

import com.gamedeals.app.models.Game
import retrofit2.http.GET
import retrofit2.http.Query

interface CheapSharkService {
    @GET("deals")
    suspend fun getDeals(
        @Query("storeID") storeID: Int = 1,
        @Query("upperPrice") upperPrice: Int = 30,
        @Query("pageSize") pageSize: Int = 60,
        @Query("onSale") onSale: Int = 1
    ): List<Game>
}
