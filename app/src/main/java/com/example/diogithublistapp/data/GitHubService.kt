package com.example.diogithublistapp.data

import retrofit2.http.GET
import retrofit2.http.Path

/**
 * Interface que define os endpoints da API do GitHub que o Retrofit vai consumir.
 */
interface GitHubService {
    @GET("users/{user}/repos")
    suspend fun getUserRepos(
        @Path("user") user: String
    ): List<RepoDTO>
}