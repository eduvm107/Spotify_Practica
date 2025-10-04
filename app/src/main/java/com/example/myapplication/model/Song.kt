package com.example.myapplication.model

data class Song(
    val id: Int,
    val title: String,
    val artist: String,
    val album: String,
    val duration: Int, // Duration in seconds
    val imageUrl: String
)
