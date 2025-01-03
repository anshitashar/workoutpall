package com.example.workoutpall

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class PasswordResetActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var emailEditText: EditText
    private lateinit var resetButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_password_reset)

        auth = FirebaseAuth.getInstance()
        emailEditText = findViewById(R.id.email)
        resetButton = findViewById(R.id.resetButton)

        resetButton.setOnClickListener {
            val emailAddress = emailEditText.text.toString()

            if (emailAddress.isNotEmpty()) {
                sendPasswordResetEmail(emailAddress)
            } else {
                Toast.makeText(this, "Please enter a valid email address", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun sendPasswordResetEmail(emailAddress: String) {
        auth.sendPasswordResetEmail(emailAddress)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    Log.d("PasswordReset", "Email sent.")
                    Toast.makeText(this, "Password reset email sent", Toast.LENGTH_SHORT).show()
                } else {
                    Log.e("PasswordReset", "Error sending password reset email", task.exception)
                    Toast.makeText(this, "Error sending email: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
                }
            }
    }
}