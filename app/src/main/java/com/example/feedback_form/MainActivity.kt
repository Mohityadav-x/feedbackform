package com.example.feedback_form

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.textfield.TextInputLayout
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import com.google.android.material.textfield.TextInputEditText
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import android.content.Intent
import com.example.feedback_form.R

class MainActivity : AppCompatActivity() {
    lateinit var database : DatabaseReference
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)
        val signup=findViewById<Button>(R.id.btnsignup)
        val etname=findViewById<TextInputEditText>(R.id.etname)
        val etmail=findViewById<TextInputEditText>(R.id.etmail)
        val etfb=findViewById<TextInputEditText>(R.id.etfeedback)

        signup.setOnClickListener {

            val name = etname.text.toString().trim()
            val mail = etmail.text.toString().trim()
            val fb = etfb.text.toString().trim()

            if (name.isEmpty() || mail.isEmpty() || fb.isEmpty()){
                Toast.makeText(this, "Please Fill the Credentials", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(mail).matches()){
                Toast.makeText(this, "Please enter a valid email", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val database = FirebaseDatabase.getInstance().getReference("user")

            val safeEmail = mail.replace(".", ",")

            val user = mapOf(
                "name" to name,
                "email" to mail,
                "Feedback" to fb
            )

            database.child(safeEmail).setValue(user)
                .addOnSuccessListener {
                    Toast.makeText(this, "Thank you for your feedback!", Toast.LENGTH_SHORT).show()
                    etname.text?.clear()
                    etmail.text?.clear()
                    etfb.text?.clear()
                }
                .addOnFailureListener {
                    Toast.makeText(this, "Failed", Toast.LENGTH_SHORT).show()
                }
        }

        }
    }
