package com.pratham.chikitse

import android.content.Intent
import android.content.res.Configuration
import android.net.Uri
import android.os.Bundle
import android.os.VibrationEffect
import android.os.Vibrator
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.pratham.chikitse.databinding.ActivityMainBinding
import com.pratham.chikitse.model.EmergencyData
import com.pratham.chikitse.ui.EmergencyAdapter
import java.util.*

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: EmergencyAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupListeners()
    }

    private fun setupRecyclerView() {
        adapter = EmergencyAdapter(EmergencyData.getEmergencyList()) { item ->
            val intent = Intent(this, EmergencyDetailActivity::class.java).apply {
                putExtra(EmergencyDetailActivity.EXTRA_EMERGENCY_ID, item.id)
            }
            startActivity(intent)
        }
        binding.rvEmergency.layoutManager = GridLayoutManager(this, 2)
        binding.rvEmergency.adapter = adapter
    }

    private fun setupListeners() {
        binding.btnLanguageToggle.setOnClickListener {
            toggleLanguage()
        }

        binding.searchBar.setOnClickListener {
            startActivity(Intent(this, EmergencyContactsActivity::class.java))
        }

        binding.btnHospitalFinder.setOnClickListener {
            startActivity(Intent(this, HospitalFinderActivity::class.java))
        }

        binding.btnSOS.setOnClickListener {
            triggerSOS()
        }
    }

    private fun triggerSOS() {
        // Vibration feedback
        val vibrator = getSystemService(VIBRATOR_SERVICE) as Vibrator
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            vibrator.vibrate(VibrationEffect.createOneShot(500, VibrationEffect.DEFAULT_AMPLITUDE))
        } else {
            @Suppress("DEPRECATION")
            vibrator.vibrate(500)
        }

        AlertDialog.Builder(this)
            .setTitle("Emergency SOS")
            .setMessage("Do you want to call an ambulance (108) immediately?")
            .setPositiveButton("CALL NOW") { _, _ ->
                val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:108"))
                startActivity(intent)
            }
            .setNegativeButton("CANCEL", null)
            .show()
    }

    private fun toggleLanguage() {
        val currentLang = resources.configuration.locales.get(0).language
        val nextLang = if (currentLang == "kn") "en" else "kn"
        
        setLocale(nextLang)
        recreate()
    }

    private fun setLocale(lang: String) {
        val locale = Locale(lang)
        Locale.setDefault(locale)
        val config = resources.configuration
        config.setLocale(locale)
        
        // Update both resources and application context for global consistency
        resources.updateConfiguration(config, resources.displayMetrics)
        applicationContext.resources.updateConfiguration(config, resources.displayMetrics)
        
        // Save preference or update AppCompat for API 33+ compatibility if needed
        // For now, this ensures the recreated activity sees the new locale
    }
}
