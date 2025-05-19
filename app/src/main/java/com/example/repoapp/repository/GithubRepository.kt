package com.example.repoapp.repository

import android.util.Base64
import com.example.repoapp.repository.model.RepoModel
import com.example.repoapp.services.RetrofitClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GithubRepository @Inject constructor()  {
    suspend fun getUserRepos(username: String): Flow<List<RepoModel>> = flow {
        val response = RetrofitClient.getInstance().getRepos(username)
        if (response.isSuccessful) {
            val repos = response.body()
            if (!repos.isNullOrEmpty()) {
                emit(repos)
            } else {
                throw Exception("No repositories found.")
            }
        } else {
            throw Exception("User not found: ${response.code()}")
        }
    }.catch { e ->
        emit(emptyList())
    }.flowOn(Dispatchers.IO)

    suspend fun getRepoReadme(owner: String, repo: String): Flow<String> = flow {
        val response = RetrofitClient.getInstance().getReadme(owner, repo)
        if (response.isSuccessful) {
            val encoded = response.body()?.content ?: ""
            val decoded = String(Base64.decode(encoded, Base64.DEFAULT))
            emit(decoded)
        } else {
            throw Exception("Failed to load README")
        }
    }.flowOn(Dispatchers.IO)
}