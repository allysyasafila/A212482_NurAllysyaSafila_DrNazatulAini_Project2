package com.example.a212482_nurallysyasafila_drnazatulaini_project2

import retrofit2.http.GET

interface AdviceApi {

    @GET("advice")
    suspend fun getAdvice(): AdviceResponse
}