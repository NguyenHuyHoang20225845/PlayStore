package com.example.playstore

data class AppItem(
    val iconResId: Int,       // ID tài nguyên Drawable cho icon
    val title: String,
    val category: String,
    val rating: Double,
    val size: String
)