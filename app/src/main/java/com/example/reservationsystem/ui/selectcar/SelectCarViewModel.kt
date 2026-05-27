package com.example.reservationsystem.ui.selectcar

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class SelectCarViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(
        SelectCarUiState(
            cars = demoCars,
        )
    )
    val uiState: StateFlow<SelectCarUiState> = _uiState

    fun onCarClick(carId: String) {
        _uiState.update { state ->
            state.copy(
                selectedCarId = if (state.selectedCarId == carId) null else carId,
            )
        }
    }

    companion object {
        private val demoCars = listOf(
            CarUi(
                id = "car-1",
                name = "Car 1",
                imageUrl = "https://media.architecturaldigest.com/photos/66a914f1a958d12e0cc94a8e/16:9/w_1920,c_limit/DSC_5903.jpg",
                description = "Description for Car 1",
            ),
            CarUi(
                id = "car-2",
                name = "Car 2",
                imageUrl = "https://img.magnific.com/premium-vector/blue-car-flat-style-illustration-isolated-white-background_108231-795.jpg?semt=ais_hybrid&w=740&q=80",
                description = "Description for Car 2",
            ),
            CarUi(
                id = "car-3",
                name = "Car 3",
                imageUrl = "https://content.api.news/v3/images/bin/247f9a5eb248d170a565c5850090685e",
                description = "Description for Car 3",
            ),
            CarUi(
                id = "car-4",
                name = "Car 4",
                imageUrl = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQJro0A1CWbPg_negbklIsCGvncchxIOLTlQA&s",
                description = "Description for Car 4",
            ),
        )
    }
}

data class SelectCarUiState(
    val selectedCarId: String? = null,
    val cars: List<CarUi> = emptyList(),
)
