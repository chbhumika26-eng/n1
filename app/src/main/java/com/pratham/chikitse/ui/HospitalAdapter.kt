package com.pratham.chikitse.ui

import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.pratham.chikitse.data.Hospital
import com.pratham.chikitse.databinding.ItemHospitalBinding

class HospitalAdapter(
    private var hospitals: List<Hospital>
) : RecyclerView.Adapter<HospitalAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemHospitalBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemHospitalBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val hospital = hospitals[position]
        holder.binding.apply {
            tvHospitalName.text = hospital.name
            tvAddress.text = hospital.address
            tvDistance.text = hospital.distance
            tvStatus.text = if (hospital.is24x7) "24x7 Available" else "Standard Hours"
            tvStatus.setBackgroundColor(if (hospital.is24x7) 0xFFE8F5E9.toInt() else 0xFFFFF3E0.toInt())
            tvStatus.setTextColor(if (hospital.is24x7) 0xFF2E7D32.toInt() else 0xFFE65100.toInt())

            btnCallHospital.setOnClickListener {
                val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:${hospital.phone}"))
                root.context.startActivity(intent)
            }

            btnOpenMap.setOnClickListener {
                val gmmIntentUri = Uri.parse("geo:${hospital.latitude},${hospital.longitude}?q=${Uri.encode(hospital.name)}")
                val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
                mapIntent.setPackage("com.google.android.apps.maps")
                root.context.startActivity(mapIntent)
            }
        }
    }

    override fun getItemCount() = hospitals.size

    fun updateList(newList: List<Hospital>) {
        hospitals = newList
        notifyDataSetChanged()
    }
}
