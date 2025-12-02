package com.example.localdatastoragesqllite

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.localdatastoragesqllite.data.local.database.TaskDatabase
import com.example.localdatastoragesqllite.data.repository.TaskRepository
import com.example.localdatastoragesqllite.ui.screen.TaskScreen
import com.example.localdatastoragesqllite.ui.theme.LocalDataStorageSqlLiteTheme
import com.example.localdatastoragesqllite.ui.viewmodel.TaskViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        // Initialize database
        val database = TaskDatabase.getDatabase(applicationContext)
        val repository = TaskRepository(database.taskDao())
        val viewModel = TaskViewModel(repository)
        
        setContent {
            LocalDataStorageSqlLiteTheme {
                TaskScreen(viewModel = viewModel)
            }
        }
    }
}