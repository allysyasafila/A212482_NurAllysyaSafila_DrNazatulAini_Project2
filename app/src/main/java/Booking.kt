package com.example.a212482_nurallysyasafila_drnazatulaini_project2

data class Booking( // stores booking data
    val date: String,
    val time: String,
    val clinic: String,
    val service: String = ""
)
