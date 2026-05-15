package com.pratham.chikitse.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.pratham.chikitse.databinding.FragmentEmergencyStepBinding
import com.pratham.chikitse.model.EmergencyStep
import java.util.*

class EmergencyStepFragment : Fragment() {

    private var _binding: FragmentEmergencyStepBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentEmergencyStepBinding.inflate(inflater, container, false)
        return binding.root
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val step = arguments?.getParcelable<EmergencyStep>(ARG_STEP) ?: return
        val isKannada = Locale.getDefault().language == "kn"

        binding.apply {
            tvStepNumber.text = step.stepNumber.toString()
            tvInstruction.text = if (isKannada) step.instructionKn else step.instruction

            // Warning
            val warning = if (isKannada) step.warningKn else step.warning
            if (warning != null) {
                warningCard.visibility = View.VISIBLE
                tvWarning.text = warning
            }

            // Do's

            dosContainer.removeAllViews()
            val dosList = if (isKannada) step.dosKn else step.dos
            if (dosList.isNotEmpty()) {
                tvDosTitle.visibility = View.VISIBLE
                dosList.forEach { itemText ->
                    val textView = TextView(requireContext()).apply {
                        text = "• $itemText"
                        setPadding(0, 8, 0, 8)
                        textSize = 16f
                    }
                    dosContainer.addView(textView)
                }
            }

            // Don'ts
            dontsContainer.removeAllViews()
            val dontsList = if (isKannada) step.dontsKn else step.donts
            if (dontsList.isNotEmpty()) {
                tvDontsTitle.visibility = View.VISIBLE
                dontsList.forEach { itemText ->
                    val textView = TextView(requireContext()).apply {
                        text = "• $itemText"
                        setPadding(0, 8, 0, 8)
                        textSize = 16f
                    }
                    dontsContainer.addView(textView)
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        private const val ARG_STEP = "arg_step"

        fun newInstance(step: EmergencyStep) = EmergencyStepFragment().apply {
            arguments = Bundle().apply {
                putParcelable(ARG_STEP, step)
            }
        }
    }
}
