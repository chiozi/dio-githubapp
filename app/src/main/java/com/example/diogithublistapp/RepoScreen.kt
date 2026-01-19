package com.example.diogithublistapp

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun RepoScreen(viewModel: RepoViewModel) {
    var username by remember { mutableStateOf("") }
    val state by viewModel.uiState.collectAsState()

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        // Campo de Busca
        TextField(
            value = username,
            onValueChange = { username = it },
            label = { Text("Usuário GitHub") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = { viewModel.searchRepos(username) },
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
        ) {
            Text("Buscar Repositórios")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Área de conteúdo reativa ao estado
        when (val s = state) {
            is UIState.Loading -> CircularProgressIndicator()
            is UIState.Error -> Text(s.message, color = MaterialTheme.colorScheme.error)
            is UIState.Success -> {
                LazyColumn {
                    items(s.list) { repo ->
                        Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                            Column(modifier = Modifier.padding(8.dp)) {
                                Text(repo.name, style = MaterialTheme.typography.titleMedium)
                                Text(repo.description ?: "Sem descrição", style = MaterialTheme.typography.bodySmall)
                                Text("Linguagem: ${repo.language ?: "N/A"}", color = MaterialTheme.colorScheme.primary)
                            }
                        }
                    }
                }
            }
            UIState.Idle -> Text("Digite um nome para começar")
        }
    }
}