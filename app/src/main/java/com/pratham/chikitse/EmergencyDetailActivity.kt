package com.pratham.chikitse

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayoutMediator
import com.pratham.chikitse.data.EmergencyDataProvider
import com.pratham.chikitse.databinding.ActivityEmergencyDetailBinding
import com.pratham.chikitse.model.EmergencyInstruction
import com.pratham.chikitse.ui.StepPagerAdapter
import com.pratham.chikitse.util.AudioGuideHelper
import com.pratham.chikitse.util.TTSManager
import java.util.*

class EmergencyDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEmergencyDetailBinding
    private lateinit var ttsManager: TTSManager
    private var currentPosition = 0
    private var isAudioPlaying = false
    private var currentInstruction: EmergencyInstruction? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEmergencyDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val emergencyId = intent.getIntExtra(EXTRA_EMERGENCY_ID, -1)
        currentInstruction = EmergencyDataProvider.getInstructions(emergencyId)

        if (currentInstruction == null) {
            finish()
            return
        }

        ttsManager = TTSManager(this)
        setupUI(currentInstruction!!)
        setupViewPager(currentInstruction!!)
        setupAudioControls()
    }

    private fun setupUI(instruction: com.pratham.chikitse.model.EmergencyInstruction) {
        val isKannada = Locale.getDefault().language == "kn"
        binding.toolbar.title = if (isKannada) instruction.titleKn else instruction.title
        binding.tvSeverity.text = "${instruction.severity.uppercase()} EMERGENCY"
        
        binding.toolbar.setNavigationOnClickListener { finish() }
    }

    private fun setupViewPager(instruction: com.pratham.chikitse.model.EmergencyInstruction) {
        val adapter = StepPagerAdapter(this, instruction.steps)
        binding.viewPager.adapter = adapter

        TabLayoutMediator(binding.tabLayout, binding.viewPager) { _, _ -> }.attach()

        binding.viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                currentPosition = position
                updateNavigationButtons(position, instruction.steps.size)
                if (isAudioPlaying) {
                    speakCurrentStep()
                }
            }
        })

        binding.btnNext.setOnClickListener {
            if (currentPosition < instruction.steps.size - 1) {
                binding.viewPager.currentItem = currentPosition + 1
            } else {
                finish() // Completed steps
            }
        }

        binding.btnPrevious.setOnClickListener {
            if (currentPosition > 0) {
                binding.viewPager.currentItem = currentPosition - 1
            }
        }
    }

    private fun setupAudioControls() {
        binding.fabAudioPlayPause.setOnClickListener {
            if (isAudioPlaying) {
                pauseAudio()
            } else {
                playAudio()
            }
        }

        binding.btnAudioStop.setOnClickListener {
            stopAudio()
        }

        binding.btnAudioReplay.setOnClickListener {
            speakCurrentStep()
        }
        
        // Ensure TTS language matches the current app locale
        updateTTSLanguage()
    }

    private fun updateTTSLanguage() {
        val currentLocale = resources.configuration.locales.get(0)
        ttsManager.setLanguage(currentLocale)
    }

    private fun playAudio() {
        isAudioPlaying = true
        binding.fabAudioPlayPause.setImageResource(android.R.drawable.ic_media_pause)
        binding.tvAudioStatus.text = if (isKannadaMode()) "ಓದುತ್ತಿದೆ..." else "Reading..."
        speakCurrentStep()
    }

    private fun pauseAudio() {
        isAudioPlaying = false
        binding.fabAudioPlayPause.setImageResource(android.R.drawable.ic_media_play)
        binding.tvAudioStatus.text = if (isKannadaMode()) "ನಿಂತಿದೆ" else "Paused"
        ttsManager.pause()
    }

    private fun stopAudio() {
        isAudioPlaying = false
        binding.fabAudioPlayPause.setImageResource(android.R.drawable.ic_media_play)
        binding.tvAudioStatus.text = if (isKannadaMode()) "ಧ್ವನಿ ಮೋಡ್" else "Audio Mode"
        ttsManager.stop()
    }

    private fun isKannadaMode(): Boolean {
        return resources.configuration.locales.get(0).language == "kn"
    }

    private fun speakCurrentStep() {
        val instruction = currentInstruction ?: return
        val step = instruction.steps[currentPosition]
        val isKannada = isKannadaMode()
        
        // Double check TTS language before speaking
        updateTTSLanguage()

        val textToSpeak = AudioGuideHelper.formatStepForSpeech(step, isKannada)
        ttsManager.speak(textToSpeak)
    }

    override fun onDestroy() {
        super.onDestroy()
        ttsManager.release()
    }

    private fun updateNavigationButtons(position: Int, total: Int) {
        binding.btnPrevious.visibility = if (position == 0) View.GONE else View.VISIBLE
        binding.btnNext.text = if (position == total - 1) "Finish" else "Next"
    }

    companion object {
        const val EXTRA_EMERGENCY_ID = "extra_emergency_id"
    }
}
