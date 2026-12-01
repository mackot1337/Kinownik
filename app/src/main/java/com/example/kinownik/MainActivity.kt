package com.example.kinownik

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import com.example.kinownik.data.KinownikRepository
import com.example.kinownik.ui.KinownikApp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.runBlocking

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        runBlocking(Dispatchers.IO) {
            KinownikRepository.open(applicationContext)
        }
        setContent {
            MaterialTheme {
                KinownikApp()
            }
        }
    }
}
