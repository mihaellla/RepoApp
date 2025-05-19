package com.example.repoapp.views.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.repoapp.repository.model.RepoModel

@Composable
fun RepoAppScreen( viewModel: RepoViewModel = hiltViewModel() ) {
    val repoList by viewModel.repos.collectAsState()
    var username by remember { mutableStateOf("") }

    Column(modifier = Modifier
    .fillMaxSize()
    .padding(16.dp)) {

        OutlinedTextField(
            value = username,
            onValueChange = { username = it },
            label = { Text("GitHub Username") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                if (username.isNotBlank()) {
                    viewModel.fetchRepos(username)
                }
            },
            modifier = Modifier.align(Alignment.End)
        ) {
            Text("Search")
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (repoList.isEmpty()) {
            Text("No repositories to display")
        } else {
            LazyColumn {
                items(repoList) { repo ->
                    RepoItem(repo)
                }
            }
        }
    }
}

@Composable
fun RepoItem(repo: RepoModel) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = repo.name)
            repo.description?.let {
                Text(text = it)
            }
            Text(text = "${repo.numOfStart}")
        }
    }
}
