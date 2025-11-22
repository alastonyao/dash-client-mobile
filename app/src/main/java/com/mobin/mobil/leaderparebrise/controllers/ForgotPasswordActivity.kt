package com.mobin.mobil.leaderparebrise.controllers

import android.os.Bundle
import android.text.InputType
import android.view.View.GONE
import android.widget.Toast
import com.leaderparebrise.R
import com.leaderparebrise.databinding.ActivityLoginBinding
import com.mobin.mobil.leaderparebrise.api.APIMobil
import com.mobin.mobil.leaderparebrise.interfaces.OnEmailRequestListener
import com.mobin.mobil.leaderparebrise.utils.SLeekUI
import com.mobin.mobil.leaderparebrise.utils.SLeekUI.updateUI

class ForgotPasswordActivity : BaseActivity() {

    private val binding by lazy { ActivityLoginBinding.inflate(layoutInflater) }

    private fun recoverPassword(email: String) {


        SLeekUI.updateUI(binding.login, R.string.requesting, R.string.req_password)
        APIMobil.forgotPassword(object : OnEmailRequestListener {

            override fun onForgotPasswordApiResponse(message: String) {
                if (message.contains("Erreur"))
                    updateUI(binding.login, R.string.email_not_found, R.string.req_password)
                else
                    updateUI(binding.login, message.replace("\u00E0", ""), R.string.req_password)
            }


        }, email)
    }

    override fun setEvents() {
        binding.login.setOnClickListener {

            val email = binding.name.text.toString()
            if (SLeekUI.isValidEmail(email)) {
                recoverPassword(email)
            } else
                Toast.makeText(this, R.string.wrong_email, Toast.LENGTH_SHORT).show()
        }
    }

    override fun initViews() {

        binding.name.inputType = InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS
        binding.name.hint = getString(R.string.email)

        binding.label1.setImageResource(R.drawable.email)
        binding.input2.visibility = GONE
        binding.fp.visibility = GONE
        binding.login.setText(R.string.req_password)

    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
    }

    override fun onResume() {
        super.onResume()

        //checkLocation(this)
    }
}
