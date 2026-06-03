package com.softserveacademy.projectlab01

import androidx.compose.ui.graphics.painter.Painter

data class User(
    val name: String,
    val image: Painter,
    val lastSeen: Int
)
