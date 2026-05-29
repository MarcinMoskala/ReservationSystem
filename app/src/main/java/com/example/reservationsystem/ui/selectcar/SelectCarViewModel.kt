package com.example.reservationsystem.ui.selectcar

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.reservationsystem.data.Car
import com.example.reservationsystem.data.CarRepository
import com.example.reservationsystem.ui.navigation.Navigator
import com.example.reservationsystem.ui.navigation.ReservationDestination
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SelectCarViewModel @Inject constructor(
    private val carRepository: CarRepository,
    private val navigator: Navigator,
) : ViewModel() {

    private val _uiState = MutableStateFlow(SelectCarUiState())
    val uiState: StateFlow<SelectCarUiState> = _uiState

    init {
        refresh()
    }

    fun refresh() {
        _uiState.update { it.copy(loading = true) }
        viewModelScope.launch {
            val cars = carRepository.getCars().map { it.toUi() }
            _uiState.update { it.copy(loading = false, cars = cars) }
        }
    }

    fun onCarClick(carId: String) {
        _uiState.update { state ->
            state.copy(
                selectedCarId = if (state.selectedCarId == carId) null else carId,
            )
        }
    }

    fun onNext(carId: String) {
        navigator.navigateToCalendar(carId)
    }
}

data class SelectCarUiState(
    val loading: Boolean = false,
    val selectedCarId: String? = null,
    val cars: List<CarUi> = emptyList(),
)
//sealed class SelectCarUiState {
//    data object Loading
//    data class Loaded(
//        val selectedCarId: String? = null,
//        val cars: List<CarUi> = emptyList(),
//    )
//}

data class CarUi(
    val id: String,
    val name: String,
    val imageUrl: String,
    val description: String,
)

private fun Car.toUi() = CarUi(
    id = id,
    name = name,
    imageUrl = imageUrl,
    description = description,
)