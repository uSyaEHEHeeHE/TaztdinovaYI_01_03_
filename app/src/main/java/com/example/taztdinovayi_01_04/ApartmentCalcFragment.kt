package com.example.taztdinovayi_01_04

import android.graphics.Typeface
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.widget.AppCompatButton
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment

class ApartmentCalcFragment : Fragment() {

    private var selectedIndex = 0

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_apartment_calc, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val backMenuButton = view.findViewById<FrameLayout>(R.id.backMenuButton)
        val selectedApartmentText = view.findViewById<TextView>(R.id.selectedApartmentText)
        val apartmentPickerBox = view.findViewById<LinearLayout>(R.id.apartmentPickerBox)
        val optionViews = listOf<TextView>(
            view.findViewById(R.id.optionType1),
            view.findViewById(R.id.optionType2),
            view.findViewById(R.id.optionType3),
            view.findViewById(R.id.optionType4)
        )
        val metersInput = view.findViewById<EditText>(R.id.metersInput)
        val calcButton = view.findViewById<AppCompatButton>(R.id.calcButton)
        val calcResultLabel = view.findViewById<TextView>(R.id.calcResultLabel)

        fun updateSelection(index: Int) {
            selectedIndex = index
            selectedApartmentText.text = optionViews[index].text
            for (i in optionViews.indices) {
                if (i == index) {
                    optionViews[i].setTypeface(null, Typeface.BOLD)
                    optionViews[i].setBackgroundColor(
                        ContextCompat.getColor(requireContext(), R.color.selected_row)
                    )
                } else {
                    optionViews[i].setTypeface(null, Typeface.NORMAL)
                    optionViews[i].setBackgroundColor(
                        ContextCompat.getColor(requireContext(), R.color.white)
                    )
                }
            }
        }

        updateSelection(selectedIndex)

        for (i in optionViews.indices) {
            optionViews[i].setOnClickListener {
                updateSelection(i)
            }
        }

        selectedApartmentText.setOnClickListener {
            if (apartmentPickerBox.visibility == View.VISIBLE) {
                apartmentPickerBox.visibility = View.GONE
            } else {
                apartmentPickerBox.visibility = View.VISIBLE
            }
        }

        backMenuButton.setOnClickListener {
            parentFragmentManager.popBackStack()
        }

        calcButton.setOnClickListener {
            val rawMeters = metersInput.text.toString().trim().replace(',', '.')
            val meters = rawMeters.toDoubleOrNull()

            if (meters == null || meters <= 0.0) {
                Toast.makeText(requireContext(), R.string.msg_invalid_meters, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val coef = when (selectedIndex) {
                0 -> 1.4
                1 -> 1.0
                2 -> 0.8
                else -> 1.1
            }

            val resultThousands = (METER_PRICE_RUB * meters * coef) / 1000.0
            calcResultLabel.text = getString(R.string.format_cost, resultThousands)

            val resultFragment = CalcResultFragment.newInstance(rawMeters, resultThousands)
            parentFragmentManager.beginTransaction()
                .replace(R.id.mainFragmentContainer, resultFragment)
                .addToBackStack(null)
                .commit()
        }
    }

    companion object {
        private const val METER_PRICE_RUB = 100000.0
    }
}
