package com.example.lab12

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.lab12.ui.theme.Lab12Theme

// Fatimah Al Aseel - Section 03

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        createReminderChannel(this)
        scheduleDailyReminder(this)
        enableEdgeToEdge()
        setContent {
            Lab12Theme {
                TodayRoute()
            }
        }
    }
}
