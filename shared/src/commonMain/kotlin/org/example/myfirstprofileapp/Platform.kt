package org.example.myfirstprofileapp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform