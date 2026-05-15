package com.pratham.chikitse.data

import com.pratham.chikitse.model.EmergencyInstruction
import com.pratham.chikitse.model.EmergencyStep

object EmergencyDataProvider {
    fun getInstructions(id: Int): EmergencyInstruction? {
        return allInstructions.find { it.emergencyId == id }
    }

    private val allInstructions = listOf(
        EmergencyInstruction(
            emergencyId = 1, // Snake Bite
            title = "Snake Bite",
            titleKn = "ಹಾವು ಕಡಿತ",
            severity = "High",
            steps = listOf(
                EmergencyStep(
                    1,
                    "Keep the victim calm and restrict movement.",
                    "ಸಂತ್ರಸ್ತರನ್ನು ಶಾಂತವಾಗಿರಿಸಿ ಮತ್ತು ಚಲನೆಯನ್ನು ನಿರ್ಬಂಧಿಸಿ.",
                    dos = listOf("Keep the bite area below heart level", "Remove rings or tight clothing"),
                    dosKn = listOf("ಕಡಿತದ ಪ್ರದೇಶವನ್ನು ಹೃದಯದ ಮಟ್ಟಕ್ಕಿಂತ ಕೆಳಗೆ ಇರಿಸಿ", "ಉಂಗುರಗಳು ಅಥವಾ ಬಿಗಿಯಾದ ಬಟ್ಟೆಗಳನ್ನು ತೆಗೆದುಹಾಕಿ"),
                    warning = "Do not try to suck the venom out!",
                    warningKn = "ವಿಷವನ್ನು ಹೀರಲು ಪ್ರಯತ್ನಿಸಬೇಡಿ!"
                ),
                EmergencyStep(
                    2,
                    "Clean the wound gently with soap and water.",
                    "ಗಾಯವನ್ನು ಸೋಪು ಮತ್ತು ನೀರಿನಿಂದ ಮೃದುವಾಗಿ ಸ್ವಚ್ಛಗೊಳಿಸಿ.",
                    donts = listOf("Do not use a tourniquet", "Do not apply ice"),
                    dontsKn = listOf("ಟೂರ್ನಿಕೆಟ್ ಬಳಸಬೇಡಿ", "ಐಸ್ ಹಚ್ಚಬೇಡಿ")
                )
            )
        ),
        EmergencyInstruction(
            emergencyId = 2, // Heart Attack
            title = "Heart Attack",
            titleKn = "ಹೃದಯಾಘಾತ",
            severity = "Critical",
            steps = listOf(
                EmergencyStep(
                    1,
                    "Call for an ambulance immediately.",
                    "ತಕ್ಷಣ ಅಂಬ್ಯುಲೆನ್ಸ್ ಗೆ ಕರೆ ಮಾಡಿ.",
                    dos = listOf("Make the person sit and rest", "Loosen tight clothing"),
                    dosKn = listOf("ವ್ಯಕ್ತಿಯನ್ನು ಕುಳಿತುಕೊಳ್ಳುವಂತೆ ಮಾಡಿ ಮತ್ತು ವಿಶ್ರಾಂತಿ ನೀಡಲು ತಿಳಿಸಿ", "ಬಿಗಿಯಾದ ಬಟ್ಟೆಯನ್ನು ಸಡಿಲಗೊಳಿಸಿ")
                ),
                EmergencyStep(
                    2,
                    "If conscious, give one adult aspirin (325mg) if not allergic.",
                    "ಪ್ರಜ್ಞೆ ಇದ್ದರೆ, ಅಲರ್ಜಿ ಇಲ್ಲದಿದ್ದರೆ ಒಂದು ಆಸ್ಪಿರಿನ್ ಮಾತ್ರೆ ನೀಡಿ."
                )
            )
        ),
        EmergencyInstruction(
            emergencyId = 3, // Burns
            title = "Burns",
            titleKn = "ಸುಟ್ಟ ಗಾಯಗಳು",
            severity = "Medium",
            steps = listOf(
                EmergencyStep(
                    1,
                    "Run cool (not cold) water over the burn for 10-20 minutes.",
                    "ಸುಟ್ಟ ಗಾಯದ ಮೇಲೆ 10-20 ನಿಮಿಷಗಳ ಕಾಲ ತಂಪಾದ (ತಣ್ಣನೆಯಲ್ಲ) ನೀರನ್ನು ಹಾಕಿ.",
                    donts = listOf("Do not use ice", "Do not apply butter or ointments"),
                    dontsKn = listOf("ಐಸ್ ಬಳಸಬೇಡಿ", "ಬೆಣ್ಣೆ ಅಥವಾ ಮುಲಾಮುಗಳನ್ನು ಹಚ್ಚಬೇಡಿ")
                )
            )
        ),
        EmergencyInstruction(
            emergencyId = 4, // Fracture
            title = "Fracture",
            titleKn = "ಮೂಳೆ ಮುರಿತ",
            severity = "Medium",
            steps = listOf(
                EmergencyStep(
                    1,
                    "Do not move the person except to avoid further injury.",
                    "ಹೆಚ್ಚಿನ ಗಾಯವಾಗುವುದನ್ನು ತಪ್ಪಿಸಲು ಹೊರತುಪಡಿಸಿ ವ್ಯಕ್ತಿಯನ್ನು ಚಲಿಸಬೇಡಿ.",
                    dos = listOf("Apply a splint to support the area", "Apply ice to reduce swelling"),
                    dosKn = listOf("ಪ್ರದೇಶವನ್ನು ಬೆಂಬಲಿಸಲು ಸ್ಪ್ಲಿಂಟ್ ಬಳಸಿ", "ಊತವನ್ನು ಕಡಿಮೆ ಮಾಡಲು ಐಸ್ ಹಚ್ಚಿ")
                )
            )
        ),
        EmergencyInstruction(
            emergencyId = 5, // Choking
            title = "Choking",
            titleKn = "ಉಸಿರುಗಟ್ಟುವಿಕೆ",
            severity = "Critical",
            steps = listOf(
                EmergencyStep(
                    1,
                    "Perform the Heimlich maneuver (Abdominal thrusts).",
                    "ಹೈಮ್ಲಿಕ್ ಮ್ಯಾನುವರ್ (ಹೊಟ್ಟೆಯ ಒತ್ತಡ) ನಿರ್ವಹಿಸಿ.",
                    dos = listOf("Stand behind the person", "Give 5 quick upward thrusts"),
                    dosKn = listOf("ವ್ಯಕ್ತಿಯ ಹಿಂದೆ ನಿಂತುಕೊಳ್ಳಿ", "5 ವೇಗದ ಮೇಲ್ಮುಖ ಒತ್ತಡಗಳನ್ನು ನೀಡಿ")
                )
            )
        ),
        EmergencyInstruction(
            emergencyId = 6, // Poisoning
            title = "Poisoning",
            titleKn = "ವಿಷ ಸೇವನೆ",
            severity = "High",
            steps = listOf(
                EmergencyStep(
                    1,
                    "Try to identify what was swallowed.",
                    "ಏನು ಸೇವಿಸಲಾಗಿದೆ ಎಂಬುದನ್ನು ಗುರುತಿಸಲು ಪ್ರಯತ್ನಿಸಿ.",
                    donts = listOf("Do not induce vomiting unless told by a pro", "Do not give anything by mouth"),
                    dontsKn = listOf("ವೈದ್ಯರು ತಿಳಿಸದ ಹೊರತು ವಾಂತಿ ಮಾಡಿಸಬೇಡಿ", "ಬಾಯಿಯ ಮೂಲಕ ಏನನ್ನೂ ನೀಡಬೇಡಿ")
                )
            )
        ),
        EmergencyInstruction(
            emergencyId = 7, // Bleeding
            title = "Bleeding",
            titleKn = "ರಕ್ತಸ್ರಾವ",
            severity = "High",
            steps = listOf(
                EmergencyStep(
                    1,
                    "Apply direct pressure with a clean cloth.",
                    "ಶುದ್ಧ ಬಟ್ಟೆಯಿಂದ ನೇರ ಒತ್ತಡವನ್ನು ಹಾಕಿ.",
                    dos = listOf("Elevate the wound if possible", "Apply more cloth if it soaks through"),
                    dosKn = listOf("ಸಾಧ್ಯವಾದರೆ ಗಾಯವನ್ನು ಎತ್ತರಿಸಿ", "ರಕ್ತ ಹೆಚ್ಚಿದ್ದರೆ ಹೆಚ್ಚಿನ ಬಟ್ಟೆಯನ್ನು ಬಳಸಿ")
                )
            )
        ),
        EmergencyInstruction(
            emergencyId = 8, // Electric Shock
            title = "Electric Shock",
            titleKn = "ವಿದ್ಯುತ್ ಆಘಾತ",
            severity = "Critical",
            steps = listOf(
                EmergencyStep(
                    1,
                    "Turn off the source of electricity if possible.",
                    "ಸಾಧ್ಯವಾದರೆ ವಿದ್ಯುತ್ ಮೂಲವನ್ನು ಆಫ್ ಮಾಡಿ.",
                    warning = "Do not touch the person if they are still in contact with current!",
                    warningKn = "ವ್ಯಕ್ತಿಯು ಇನ್ನೂ ವಿದ್ಯುತ್ ಸಂಪರ್ಕದಲ್ಲಿದ್ದರೆ ಅವರನ್ನು ಮುಟ್ಟಬೇಡಿ!"
                )
            )
        ),
        EmergencyInstruction(
            emergencyId = 9, // Dog Bite
            title = "Dog Bite",
            titleKn = "ನಾಯಿ ಕಡಿತ",
            severity = "Medium",
            steps = listOf(
                EmergencyStep(
                    1,
                    "Wash the wound with soap and warm water.",
                    "ಸೋಪು ಮತ್ತು ಬೆಚ್ಚಗಿನ ನೀರಿನಿಂದ ಗಾಯವನ್ನು ತೊಳೆಯಿರಿ.",
                    dos = listOf("Apply an antibiotic ointment", "Cover with a clean bandage"),
                    dosKn = listOf("ಆಂಟಿಬಯೋಟಿಕ್ ಮುಲಾಮು ಹಚ್ಚಿ", "ಶುದ್ಧ ಬ್ಯಾಂಡೇಜ್‌ನಿಂದ ಮುಚ್ಚಿ")
                )
            )
        ),
        EmergencyInstruction(
            emergencyId = 10, // Fainting
            title = "Fainting",
            titleKn = "ಪ್ರಜ್ಞೆ ತಪ್ಪುವುದು",
            severity = "Low",
            steps = listOf(
                EmergencyStep(
                    1,
                    "Lay the person on their back and elevate legs.",
                    "ವ್ಯಕ್ತಿಯನ್ನು ಬೆನ್ನಿನ ಮೇಲೆ ಮಲಗಿಸಿ ಮತ್ತು ಕಾಲುಗಳನ್ನು ಎತ್ತರಿಸಿ.",
                    dos = listOf("Loosen belts or collars", "Ensure plenty of fresh air"),
                    dosKn = listOf("ಬೆಲ್ಟ್ ಅಥವಾ ಕಾಲರ್ ಗಳನ್ನು ಸಡಿಲಗೊಳಿಸಿ", "ತಾಜಾ ಗಾಳಿ ಇರುವಂತೆ ನೋಡಿಕೊಳ್ಳಿ")
                )
            )
        )
    )
}
