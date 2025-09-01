package com.example.moviehub

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform