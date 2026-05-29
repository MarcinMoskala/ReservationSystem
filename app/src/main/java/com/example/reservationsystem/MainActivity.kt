package com.example.reservationsystem

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.reservationsystem.ui.navigation.Navigator
import com.example.reservationsystem.ui.navigation.ReservationNavHost
import com.example.reservationsystem.ui.theme.ReservationSystemTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var navigator: Navigator
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ReservationSystemTheme {
                ReservationNavHost(navigator = navigator)
            }
        }
    }
}
