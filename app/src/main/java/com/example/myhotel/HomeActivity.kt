package com.example.myhotel

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val btnBook = findViewById<Button>(R.id.btnBook)

        btnBook.setOnClickListener {
            startActivity(Intent(this, BookingActivity::class.java))
        }
        val btn1 = findViewById<Button>(R.id.btnBook1)
        val btn2 = findViewById<Button>(R.id.btnBook2)
        val btn3 = findViewById<Button>(R.id.btnBook3)

        btn1.setOnClickListener {
            startActivity(Intent(this, BookingActivity::class.java))
        }

        btn2.setOnClickListener {
            startActivity(Intent(this, BookingActivity::class.java))
        }

        btn3.setOnClickListener {
            startActivity(Intent(this, BookingActivity::class.java))
        }
    }
}