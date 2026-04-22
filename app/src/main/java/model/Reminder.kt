package com.example.utptam_2417051036

data class Reminder(
    val title: String,
    val subtitle: String,
    val icon: Int,
    var isChecked: Boolean = false
)