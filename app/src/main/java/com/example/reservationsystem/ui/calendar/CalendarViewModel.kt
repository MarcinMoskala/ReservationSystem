package com.example.reservationsystem.ui.calendar

import androidx.lifecycle.ViewModel
import com.example.reservationsystem.ui.navigation.Navigator
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class CalendarViewModel @Inject constructor(
    private val navigator: Navigator,
) : ViewModel() {

    private val _uiState = MutableStateFlow(CalendarUiState())
    val uiState: StateFlow<CalendarUiState> = _uiState

    fun setCarId(carId: String) {
        _uiState.update { it.copy(carId = carId) }
    }

    fun onBack() {
        navigator.onBack()
    }
}

data class CalendarUiState(
    val carId: String = "",
)
