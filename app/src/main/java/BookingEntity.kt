package com.example.a212482_nurallysyasafila_drnazatulaini_project2

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bookings")
data class BookingEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val date: String,
    val time: String,
    val clinic: String,
    val service: String
)