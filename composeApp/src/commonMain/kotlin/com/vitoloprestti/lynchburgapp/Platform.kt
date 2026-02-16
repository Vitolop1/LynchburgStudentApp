package com.vitoloprestti.lynchburgapp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform