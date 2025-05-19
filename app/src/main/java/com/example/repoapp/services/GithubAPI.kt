package com.example.repoapp.services

import com.example.repoapp.repository.model.RepoModel
import com.google.gson.annotations.SerializedName
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface GithubAPI {
    @GET("users/{username}/repos")
    suspend fun getRepos(@Path("username") username: String): Response<List<RepoModel>>

    @GET("repos/{owner}/{repo}/readme")
    suspend fun getReadme(
        @Path("owner") owner: String,
        @Path("repo") repo: String
    ): Response<ReadmeModel>

    data class ReadmeModel(
        @SerializedName("content") val content: String
    )
}