package com.example.reservationsystem.ui.navigation

import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class Navigator @Inject constructor() {
    val backStack = NavBackStack<ReservationDestination>(ReservationDestination.SelectCar)

    fun navigateToCalendar(carId: String) {
        backStack.add(ReservationDestination.Calendar(carId))
    }

    fun onBack() {
        backStack.removeLastOrNull()
    }
}

sealed interface ReservationDestination : NavKey {
    @Serializable
    data object SelectCar : ReservationDestination

    @Serializable
    data class Calendar(val carId: String) : ReservationDestination
}
