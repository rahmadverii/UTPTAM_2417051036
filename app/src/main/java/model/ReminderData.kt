package com.example.utptam_2417051036

object ReminderData {
    fun getReminders(): List<Reminder> {
        return listOf(
            Reminder("Feed Pet", "Give healthy food", R.drawable.feed),
            Reminder("Walk Pet", "Morning exercise", R.drawable.walk),
            Reminder("Bath Pet", "Keep them clean", R.drawable.bath),
            Reminder("Vaccination", "Checkup & shots", R.drawable.vaccine)
        )
    }
}