package com.example.appmoduloa2

data class Attraction(
    val id: Int,
    val name: String,
    val publishUsername: String,
    val likes: String,
    val imageRes: Int
)

val baseAttractions = listOf(
    Attraction(id = 0, name = "Nice trip in Paris",   "Username", likes = "121", imageRes = R.drawable.london),
    Attraction(id = 1, name = "Nice trip in Lyon",  "Username", likes = "500", imageRes = R.drawable.kz),
    Attraction(id = 2, name = "Nice trip in Paris",   "Username", likes = "790", imageRes = R.drawable.moscow),
    Attraction(id = 3, name = "Nice trip in Lyon", "Username", likes = "345", imageRes = R.drawable.krgz),
    Attraction(id = 4, name = "Nice trip in Paris",   "Username", likes = "121", imageRes = R.drawable.london),
)