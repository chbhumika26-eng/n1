package com.pratham.chikitse

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.pratham.chikitse.data.HospitalData
import com.pratham.chikitse.databinding.ActivityHospitalFinderBinding
import com.pratham.chikitse.ui.HospitalAdapter

class HospitalFinderActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHospitalFinderBinding
    private lateinit var adapter: HospitalAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHospitalFinderBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupRecyclerView()
    }

    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener { finish() }
    }

    private fun setupRecyclerView() {
        adapter = HospitalAdapter(HospitalData.getNearbyHospitals())
        binding.rvHospitals.layoutManager = LinearLayoutManager(this)
        binding.rvHospitals.adapter = adapter
    }
}
