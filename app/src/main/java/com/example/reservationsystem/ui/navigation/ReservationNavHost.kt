package com.example.reservationsystem.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.example.reservationsystem.ui.calendar.CalendarScreen
import com.example.reservationsystem.ui.selectcar.SelectCarScreen

@Composable
fun ReservationNavHost(
    navigator: Navigator,
    modifier: Modifier = Modifier,
) {

    NavDisplay(
        backStack = navigator.backStack,
        modifier = modifier,
        entryProvider = entryProvider {
            entry<ReservationDestination.SelectCar> {
                SelectCarScreen()
            }
            entry<ReservationDestination.Calendar> { destination ->
                CalendarScreen(
                    carId = destination.carId,
                )
            }
        },
    )
}