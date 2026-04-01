package com.example.myhotel

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class PaymentActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_payment)

        val radioCard = findViewById<RadioButton>(R.id.radioCard)
        val radioQR = findViewById<RadioButton>(R.id.radioPromptPay)
        val btnConfirm = findViewById<Button>(R.id.btnPay)

        btnConfirm.setOnClickListener {
            val intent = Intent(this, SuccessActivity::class.java)
            intent.putExtra("roomName", "Deluxe")
            startActivity(intent)
        }
    }
}