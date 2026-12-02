package com.example.taztdinovayi_01_04

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.widget.AppCompatButton
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager

class CalcResultFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_calc_result, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val metersText = arguments?.getString(ARG_METERS).orEmpty()
        val costThousands = arguments?.getDouble(ARG_COST, 0.0) ?: 0.0

        view.findViewById<TextView>(R.id.metersSummaryText).text =
            getString(R.string.format_meters, metersText)
        view.findViewById<TextView>(R.id.totalResultText).text =
            getString(R.string.format_cost, costThousands)

        view.findViewById<AppCompatButton>(R.id.toRegistrationButton).setOnClickListener {
            parentFragmentManager.popBackStack(null, FragmentManager.POP_BACK_STACK_INCLUSIVE)
        }
    }

    companion object {
        private const val ARG_METERS = "arg_meters"
        private const val ARG_COST = "arg_cost"

        fun newInstance(metersText: String, costThousands: Double): CalcResultFragment {
            val fragment = CalcResultFragment()
            val args = Bundle()
            args.putString(ARG_METERS, metersText)
            args.putDouble(ARG_COST, costThousands)
            fragment.arguments = args
            return fragment
        }
    }
}
