package com.pratham.chikitse.model

import com.pratham.chikitse.R

data class EmergencyItem(
    val id: Int,
    val titleResId: Int,
    val iconResId: Int,
    val colorResId: Int
)

object EmergencyData {
    fun getEmergencyList(): List<EmergencyItem> {
        return listOf(
            EmergencyItem(1, R.string.snake_bite, android.R.drawable.ic_dialog_info, R.color.emergency_red),
            EmergencyItem(2, R.string.heart_attack, android.R.drawable.ic_dialog_alert, R.color.emergency_red),
            EmergencyItem(3, R.string.burns, android.R.drawable.ic_menu_edit, R.color.emergency_orange),
            EmergencyItem(4, R.string.fracture, android.R.drawable.ic_menu_directions, R.color.emergency_orange),
            EmergencyItem(5, R.string.choking, android.R.drawable.ic_menu_help, R.color.emergency_yellow),
            EmergencyItem(6, R.string.poisoning, android.R.drawable.ic_lock_power_off, R.color.emergency_red),
            EmergencyItem(7, R.string.bleeding, android.R.drawable.ic_menu_share, R.color.emergency_red),
            EmergencyItem(8, R.string.electric_shock, android.R.drawable.ic_menu_gallery, R.color.emergency_yellow),
            EmergencyItem(9, R.string.dog_bite, android.R.drawable.ic_menu_view, R.color.emergency_orange),
            EmergencyItem(10, R.string.fainting, android.R.drawable.ic_menu_myplaces, R.color.emergency_blue)
        )
    }
}
