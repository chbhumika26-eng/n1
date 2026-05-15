package com.pratham.chikitse.ui

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.pratham.chikitse.model.EmergencyStep

class StepPagerAdapter(
    activity: FragmentActivity,
    private val steps: List<EmergencyStep>
) : FragmentStateAdapter(activity) {

    override fun getItemCount(): Int = steps.size

    override fun createFragment(position: Int): Fragment {
        return EmergencyStepFragment.newInstance(steps[position])
    }
}
