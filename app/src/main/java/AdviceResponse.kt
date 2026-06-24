package com.example.a212482_nurallysyasafila_drnazatulaini_project2

data class AdviceResponse(
    val slip: Slip
)

data class Slip(
    val id: Int,
    val advice: String
)