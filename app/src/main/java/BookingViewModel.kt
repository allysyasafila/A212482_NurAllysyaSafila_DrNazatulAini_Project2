package com.example.a212482_nurallysyasafila_drnazatulaini_project2

import android.app.Application
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class BookingViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: BookingRepository

    val allBookingsState: StateFlow<List<BookingEntity>>

    var transientBooking = mutableStateOf<BookingEntity?>(null)

    init {

        val bookingDao = AppDatabase
            .getDatabase(application)
            .bookingDao()

        repository = BookingRepository(bookingDao)

        allBookingsState = repository.allBookings.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    }

    fun setTransientBooking(
        d: String,
        t: String,
        c: String,
        s: String
    ) {
        transientBooking.value = BookingEntity(
            date = d,
            time = t,
            clinic = c,
            service = s
        )
    }

    fun updateTransientService(serviceName: String) {
        transientBooking.value =
            transientBooking.value?.copy(
                service = serviceName
            )
    }

    fun saveBookingToRoom() {
        transientBooking.value?.let { entity ->
            viewModelScope.launch {
                repository.insertBooking(entity)
            }
        }
    }
}