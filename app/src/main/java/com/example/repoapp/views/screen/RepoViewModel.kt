package com.example.repoapp.views.screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.repoapp.repository.GithubRepository
import com.example.repoapp.repository.model.RepoModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RepoViewModel @Inject constructor(
    private val repository: GithubRepository
) : ViewModel() {
    private val _repos = MutableStateFlow<List<RepoModel>>(emptyList())
    val repos = _repos

    fun fetchRepos(username: String) {
        viewModelScope.launch {
            repository.getUserRepos(username)
                .collect { repos ->
                    _repos.value = repos
                }
        }
    }
}