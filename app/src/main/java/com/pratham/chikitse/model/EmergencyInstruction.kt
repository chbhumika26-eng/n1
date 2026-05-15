package com.pratham.chikitse.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class EmergencyStep(
    val stepNumber: Int,
    val instruction: String,
    val instructionKn: String,
    val imageUrl: String? = null,
    val dos: List<String> = emptyList(),
    val dosKn: List<String> = emptyList(),
    val donts: List<String> = emptyList(),
    val dontsKn: List<String> = emptyList(),
    val warning: String? = null,
    val warningKn: String? = null
) : Parcelable

@Parcelize
data class EmergencyInstruction(
    val emergencyId: Int,
    val title: String,
    val titleKn: String,
    val severity: String, // High, Medium, Low
    val steps: List<EmergencyStep>
) : Parcelable
