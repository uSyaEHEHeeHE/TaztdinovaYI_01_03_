package com.example.taztdinovayi_01_04

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.widget.AppCompatButton
import androidx.fragment.app.Fragment

class AuthFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_auth, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val loginInput = view.findViewById<EditText>(R.id.loginInput)
        val passwordInput = view.findViewById<EditText>(R.id.passwordInput)
        val signInButton = view.findViewById<AppCompatButton>(R.id.signInButton)

        signInButton.setOnClickListener {
            val login = loginInput.text.toString().trim()
            val password = passwordInput.text.toString().trim()

            if (login.isEmpty() || password.isEmpty()) {
                Toast.makeText(requireContext(), R.string.msg_empty_credentials, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            parentFragmentManager.beginTransaction()
                .replace(R.id.mainFragmentContainer, ApartmentCalcFragment())
                .addToBackStack(null)
                .commit()
        }
    }
}
