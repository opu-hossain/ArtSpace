package com.example.artspace

data class Artwork(
    val imageResId: Int,
    val title: String,
    val artist: String,
    val year: String
)

val artworkList = listOf(
    Artwork(R.drawable.car, "Carrrrrrrrr", "Tomas Ludlow", "2019"),
    Artwork(R.drawable.car_2, "Carrrrr2222", "Tomas Ludlow", "2020"),
    Artwork(R.drawable.car_3, "Carrrrr3333", "Tomas Ludlow", "2021"),
    Artwork(R.drawable.car_4, "Carrrrr4444", "Tomas Ludlow", "2022"),
    Artwork(R.drawable.car_5, "Carrrrr5555", "Tomas Ludlow", "2023"),
    Artwork(R.drawable.car_6, "Carrrrr6666", "Tomas Ludlow", "2024")
)
