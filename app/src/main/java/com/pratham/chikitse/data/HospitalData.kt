package com.pratham.chikitse.data

data class Hospital(
    val id: Int,
    val name: String,
    val address: String,
    val phone: String,
    val distance: String,
    val is24x7: Boolean,
    val latitude: Double,
    val longitude: Double
)

object HospitalData {
    fun getNearbyHospitals(): List<Hospital> {
        return listOf(
            Hospital(1, "District General Hospital", "MG Road, District Center", "+91 9876543210", "1.2 km", true, 12.9716, 77.5946),
            Hospital(2, "Rural Health Center", "Village Main Road", "+91 9876543211", "3.5 km", false, 12.9720, 77.5950),
            Hospital(3, "St. Mary's Medical Clinic", "High Street, North Block", "+91 9876543212", "5.1 km", true, 12.9730, 77.5960),
            Hospital(4, "Community Trauma Center", "Highway junction", "+91 9876543213", "8.7 km", true, 12.9740, 77.5970),
            Hospital(5, "Ayush Rural Clinic", "Primary School Lane", "+91 9876543214", "10.2 km", false, 12.9750, 77.5980)
        )
    }
}
