package com.rafael.loginappavaliacao.ui.home

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.rafael.loginappavaliacao.R

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val welcomeTextView = findViewById<TextView>(R.id.text_welcome)

        val intent = intent

        val userName = intent.getStringExtra("USER_NAME")

        if (userName != null) {
            welcomeTextView.text = "Bem vindo, $userName!"
        } else {
            welcomeTextView.text = "Bem vindo, Rafael!"
        }
    }
}