package com.example.marsphotos.network

import com.example.marsphotos.model.MarsPhoto
import retrofit2.http.GET

interface InvizimalsApiService {
    @GET("invizimals")
    suspend fun getInvizimals(): List<MarsPhoto>
}