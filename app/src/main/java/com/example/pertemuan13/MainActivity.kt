package com.example.pertemuan13

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.pertemuan13.ui.theme.Pertemuan13Theme
import com.example.pertemuan13.uicontroller.route.DataSiswaApp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Pertemuan13Theme {
                DataSiswaApp()
            }
        }
    }
}
