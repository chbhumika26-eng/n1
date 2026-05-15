package com.pratham.chikitse.util

import com.pratham.chikitse.model.EmergencyStep
import java.util.*

object AudioGuideHelper {

    fun formatStepForSpeech(step: EmergencyStep, isKannada: Boolean): String {
        val instruction = if (isKannada) step.instructionKn else step.instruction
        val warning = if (isKannada) step.warningKn else step.warning
        
        val sb = StringBuilder()
        sb.append(if (isKannada) "ಹಂತ ${step.stepNumber}. " else "Step ${step.stepNumber}. ")
        sb.append(instruction)
        sb.append(". ")
        
        if (warning != null) {
            sb.append(if (isKannada) "ಎಚ್ಚರಿಕೆ! " else "Warning! ")
            sb.append(warning)
            sb.append(". ")
        }
        
        // Add a small pause at the end
        sb.append(" ")
        
        return sb.toString()
    }
}
