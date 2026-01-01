package com.trackmyhours.utils.enums

import com.trackmyhours.R

enum class AppDestinations(
    val label: String,
    val icon: Int,
) {
    DASHBOARD("Dashboard", R.drawable.dashboard),
    HORAS("Horas", R.drawable.schedule),
    AUSENCIAS("Ausências", R.drawable.calendar),
    NOTAS("Notas", R.drawable.description),
    CONFIG("Config", R.drawable.settings),
}