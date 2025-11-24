package com.example.playstore

data class CategoryItem(
    val title: String, // Ví dụ: "Suggested for you"
    val isSponsored: Boolean,
    val apps: List<AppItem> // Danh sách các ứng dụng/game
)