package com.rafael.loginappavaliacao.ui.login

import android.content.Intent
import android.content.res.ColorStateList
import android.os.Bundle
import android.util.Patterns
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.addTextChangedListener
import com.rafael.loginappavaliacao.R
import com.rafael.loginappavaliacao.databinding.ActivityLoginBinding
import com.rafael.loginappavaliacao.ui.home.HomeActivity

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupListeners()
        updateLoginButtonState()
    }

    private fun setupListeners() = with(binding) {
        editTextEmail.addTextChangedListener {
            validateEmail(showError = true)
            updateLoginButtonState()
        }

        editTextPassword.addTextChangedListener {
            validatePassword(showError = true)
            updateLoginButtonState()
        }

        buttonLogin.setOnClickListener {
            val emailOk = validateEmail(showError = true)
            val passwordOk = validatePassword(showError = true)

            if (!emailOk || !passwordOk) {
                updateLoginButtonState()
                return@setOnClickListener
            }

            val intent = Intent(this@LoginActivity, HomeActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    private fun validateEmail(showError: Boolean = true): Boolean = with(binding) {
        val email = editTextEmail.text?.toString()?.trim().orEmpty()
        val isValid = Patterns.EMAIL_ADDRESS.matcher(email).matches()

        if (showError) {
            textInputLayoutEmail.error = if (isValid) null else "Insira um e-mail válido"
        } else if (isValid) {
            textInputLayoutEmail.error = null
        }

        return isValid
    }

    private fun validatePassword(showError: Boolean = true): Boolean = with(binding) {
        val password = editTextPassword.text?.toString().orEmpty()
        val isValid = password.length >= 6

        if (showError) {
            textInputLayoutPassword.error =
                if (isValid) null else "A senha deve ter pelo menos 6 caracteres"
        } else if (isValid) {
            textInputLayoutPassword.error = null
        }

        return isValid
    }

    private fun updateLoginButtonState() = with(binding) {
        val isEmailValid = validateEmail(showError = false)
        val isPasswordValid = validatePassword(showError = false)

        val enabled = isEmailValid && isPasswordValid
        buttonLogin.isEnabled = enabled

        val context = buttonLogin.context
        val backgroundColor = if (enabled) {
            ContextCompat.getColor(context, R.color.enabled_button)
        } else {
            ContextCompat.getColor(context, R.color.disabled_button)
        }

        val textColor = if (enabled) {
            ContextCompat.getColor(context, R.color.white)
        } else {
            ContextCompat.getColor(context, R.color.disabled_text_button)
        }

        buttonLogin.backgroundTintList = ColorStateList.valueOf(backgroundColor)
        buttonLogin.setTextColor(textColor)
    }
}