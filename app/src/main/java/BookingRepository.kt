package com.example.a212482_nurallysyasafila_drnazatulaini_project2

import kotlinx.coroutines.flow.Flow

class BookingRepository(private val bookingDao: BookingDao) {

    val allBookings: Flow<List<BookingEntity>> = bookingDao.getAllBookings()

    suspend fun insertBooking(booking: BookingEntity) {
        bookingDao.insert(booking)
    }
}