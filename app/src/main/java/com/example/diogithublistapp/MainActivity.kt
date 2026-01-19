package com.example.diogithublistapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent


import androidx.hilt.navigation.compose.hiltViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // hiltViewModel() providencia automaticamente a instância correta do ViewModel
            val viewModel: RepoViewModel = hiltViewModel()
            RepoScreen(viewModel = viewModel)
        }
    }
}