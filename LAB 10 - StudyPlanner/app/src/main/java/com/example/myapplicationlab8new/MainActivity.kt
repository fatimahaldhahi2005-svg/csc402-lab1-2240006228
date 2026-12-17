
package com.example.myapplicationlab8new

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.myapplicationlab8new.ui.theme.MyApplicationLAB8NEWTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            MyApplicationLAB8NEWTheme {
                TodayRoute()
            }
        }
    }
}
