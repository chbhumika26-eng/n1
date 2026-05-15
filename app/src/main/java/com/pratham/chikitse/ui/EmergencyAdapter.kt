package com.pratham.chikitse.ui

import android.content.res.ColorStateList
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.pratham.chikitse.databinding.ItemEmergencyBinding
import com.pratham.chikitse.model.EmergencyItem

class EmergencyAdapter(
    private var items: List<EmergencyItem>,
    private val onItemClick: (EmergencyItem) -> Unit
) : RecyclerView.Adapter<EmergencyAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemEmergencyBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemEmergencyBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.binding.apply {
            tvTitle.text = root.context.getString(item.titleResId)
            ivIcon.setImageResource(item.iconResId)
            
            val color = ContextCompat.getColor(root.context, item.colorResId)
            vIndicator.setBackgroundColor(color)
            iconContainer.backgroundTintList = ColorStateList.valueOf(color)
            
            root.setOnClickListener { onItemClick(item) }
        }
    }

    override fun getItemCount() = items.size

    fun updateList(newList: List<EmergencyItem>) {
        items = newList
        notifyDataSetChanged()
    }
}
