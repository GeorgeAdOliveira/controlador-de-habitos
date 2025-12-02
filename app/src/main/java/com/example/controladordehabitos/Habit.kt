package com.example.controladordehabitos

data class Habit(
    val name: String,
    var streak: Int = 0,
    var lastCompleted: String = ""
)
