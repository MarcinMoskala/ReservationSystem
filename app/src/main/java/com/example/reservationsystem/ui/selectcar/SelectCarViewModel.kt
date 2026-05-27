package com.example.reservationsystem.ui.selectcar

import androidx.lifecycle.ViewModel
import com.example.reservationsystem.data.Car
import com.example.reservationsystem.data.CarRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class SelectCarViewModel @Inject constructor(
    carRepository: CarRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        SelectCarUiState(cars = carRepository.getCars().map { it.toUi() })
    )
    val uiState: StateFlow<SelectCarUiState> = _uiState

    fun onCarClick(carId: String) {
        _uiState.update { state ->
            state.copy(
                selectedCarId = if (state.selectedCarId == carId) null else carId,
            )
        }
    }
}

data class SelectCarUiState(
    val selectedCarId: String? = null,
    val cars: List<CarUi> = emptyList(),
)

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