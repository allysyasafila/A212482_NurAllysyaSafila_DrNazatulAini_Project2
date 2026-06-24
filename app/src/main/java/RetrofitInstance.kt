package com.example.a212482_nurallysyasafila_drnazatulaini_project2

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {

    private val retrofit = Retrofit.Builder()
        .baseUrl("https://api.adviceslip.com/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val api: AdviceApi =
        retrofit.create(AdviceApi::class.java)
}