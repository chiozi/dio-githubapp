package com.example.diogithublistapp.data

import com.google.gson.annotations.SerializedName

data class RepoDTO(
    val id: Long,
    val name: String,
    val description: String?,
    @SerializedName("html_url") val url: String,
    val language: String?
)