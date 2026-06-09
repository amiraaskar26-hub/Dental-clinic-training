package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import com.example.data.AppDatabase
import com.example.data.TopicRepository
import com.example.ui.screens.MainScreen
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.viewmodel.TrainerViewModel
import com.example.ui.viewmodel.TrainerViewModelFactory

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()

    // Initialize Database and Repository
    val database = AppDatabase.getDatabase(applicationContext)
    val repository = TopicRepository(database.topicDao(), database.lmsDao())

    // Instantiate TrainerViewModel via Factory
    val viewModel = ViewModelProvider(
        this,
        TrainerViewModelFactory(repository)
    )[TrainerViewModel::class.java]

    setContent {
      MyApplicationTheme {
        MainScreen(viewModel = viewModel)
      }
    }
  }
}

