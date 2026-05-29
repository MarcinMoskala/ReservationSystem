package com.example.reservationsystem.ui.selectcar

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.example.reservationsystem.R
import com.example.reservationsystem.ui.theme.ReservationSystemTheme
import kotlinx.coroutines.flow.update

@Preview
@Composable
fun SelectCarScreen(
    viewModel: SelectCarViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    SelectCarScreen(
        uiState = uiState,
        onCarClick = viewModel::onCarClick,
        onRefresh = viewModel::refresh,
        onNext = viewModel::onNext,
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SelectCarScreen(
    uiState: SelectCarUiState,
    onCarClick: (carId: String) -> Unit,
    onRefresh: () -> Unit,
    onNext: (carId: String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        bottomBar = {
            uiState.selectedCarId?.let { carId ->
                Button(
                    onClick = { onNext(carId) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                ) {
                    Text(text = "Next")
                }
            }
        },
        modifier = modifier,
    ) { contentPadding ->
        PullToRefreshBox(
            isRefreshing = uiState.loading,
            onRefresh = onRefresh,
            modifier = Modifier
                .fillMaxSize()
                .padding(contentPadding),
        ) {
            when {
                uiState.loading && uiState.cars.isEmpty() -> LoadingSelectCarScreen()
                uiState.cars.isEmpty() -> EmptySelectCarScreen()
                else -> LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                ) {
                    items(
                        items = uiState.cars,
                        key = { it.id },
                    ) { car ->
                        CarItem(
                            car = car,
                            isSelected = car.id == uiState.selectedCarId,
                            onClick = { onCarClick(car.id) },
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun CarItem(
    car: CarUi,
    isSelected: Boolean,
    onClick: () -> Unit,
) {
    val imageModifier = Modifier
        .size(100.dp)
        .padding(8.dp)
        .clip(CircleShape)

    val backgroundColor = if (isSelected) {
        MaterialTheme.colorScheme.primaryContainer
    } else {
        MaterialTheme.colorScheme.surfaceVariant
    }

    Card(
        modifier = Modifier
            .padding(4.dp)
            .clickable(onClick = onClick),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .background(backgroundColor),
        ) {
            if (LocalInspectionMode.current) {
                Image(
                    painter = painterResource(id = R.drawable.car),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = imageModifier,
                )
            } else {
                AsyncImage(
                    model = car.imageUrl,
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = imageModifier,
                    placeholder = painterResource(id = R.drawable.car),
                )
            }
            Column(
                verticalArrangement = Arrangement.Center,
                modifier = Modifier
                    .weight(1f)
                    .padding(8.dp),
            ) {
                Text(
                    text = car.name,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                    text = car.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }
        }
    }
}

@Composable
private fun LoadingSelectCarScreen() {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier.fillMaxSize(),
    ) {
        CircularProgressIndicator()
    }
}

@Composable
private fun EmptySelectCarScreen() {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier.fillMaxSize(),
    ) {
        Text(
            text = "No cars available",
            modifier = Modifier.padding(16.dp),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface,
        )
    }
}

@Preview
@Preview(name = "Dark", uiMode = Configuration.UI_MODE_NIGHT_YES)
@Preview(name = "Auto", device = "id:automotive_ultrawide")
@Composable
private fun SelectCarScreenSelectedCarPreview() {
    ReservationSystemTheme {
        SelectCarScreen(
            uiState = SelectCarUiState(
                selectedCarId = "car-2",
                cars = listOf(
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
                ),
            ),
            onCarClick = {},
            onRefresh = {},
            onNext = {},
        )
    }
}

@Preview
@Preview(name = "Dark", uiMode = Configuration.UI_MODE_NIGHT_YES)
@Preview(name = "Auto", device = "id:automotive_ultrawide")
@Composable
private fun SelectCarScreenPreview() {
    ReservationSystemTheme {
        SelectCarScreen(
            uiState = SelectCarUiState(
                cars = listOf(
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
                ),
            ),
            onCarClick = {},
            onRefresh = {},
            onNext = {},
        )
    }
}

@Preview
@Composable
private fun LoadingSelectCarScreenPreview() {
    SelectCarScreen(
        uiState = SelectCarUiState(loading = true),
        onCarClick = {},
        onRefresh = {},
        onNext = {},
    )
}

@Preview
@Composable
private fun EmptySelectCarScreenPreview() {
    SelectCarScreen(
        uiState = SelectCarUiState(),
        onCarClick = {},
        onRefresh = {},
        onNext = {},
    )
}
