package com.example.myhotel

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.*

class BookingActivity : AppCompatActivity() {

    private var checkInDate: Calendar? = null
    private var checkOutDate: Calendar? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_booking)

        val checkIn = findViewById<EditText>(R.id.etCheckIn)
        val checkOut = findViewById<EditText>(R.id.etCheckOut)
        val btn = findViewById<Button>(R.id.btnConfirm)

        val firstName = findViewById<EditText>(R.id.etFirstName)
        val lastName = findViewById<EditText>(R.id.etLastName)
        val phone = findViewById<EditText>(R.id.etPhone)
        val email = findViewById<EditText>(R.id.etEmail)

        val pricePerNight = 1500

        checkIn.setOnClickListener {
            showDatePicker(checkIn, true)
        }


        checkOut.setOnClickListener {
            showDatePicker(checkOut, false)
        }


        btn.setOnClickListener {

            if (checkInDate == null || checkOutDate == null) {
                Toast.makeText(this, "Please select date", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val nights = calculateNights()

            if (nights <= 0) {
                Toast.makeText(this, "Invalid date", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val total = nights * pricePerNight

            val intent = Intent(this, PaymentActivity::class.java)

            intent.putExtra("firstName", firstName.text.toString())
            intent.putExtra("lastName", lastName.text.toString())
            intent.putExtra("phone", phone.text.toString())
            intent.putExtra("email", email.text.toString())

            intent.putExtra("nights", nights)
            intent.putExtra("total", total)

            startActivity(intent)
        }
    }

    private fun showDatePicker(editText: EditText, isCheckIn: Boolean) {
        val cal = Calendar.getInstance()

        val dialog = DatePickerDialog(this,
            { _, year, month, day ->
                cal.set(year, month, day)

                val format = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                editText.setText(format.format(cal.time))

                if (isCheckIn) {
                    checkInDate = cal.clone() as Calendar
                } else {
                    checkOutDate = cal.clone() as Calendar
                }
            },
            cal.get(Calendar.YEAR),
            cal.get(Calendar.MONTH),
            cal.get(Calendar.DAY_OF_MONTH)
        )

        dialog.show()
    }

    private fun calculateNights(): Int {
        val diff = checkOutDate!!.timeInMillis - checkInDate!!.timeInMillis
        return (diff / (1000 * 60 * 60 * 24)).toInt()
    }
}