package com.example.gestionstockpoivronrouge

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class MainActivity : Activity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val intentHome = Intent(this, HomeActivity::class.java)
        val btlogin: Button? = findViewById<Button>(R.id.connection)
        if (btlogin != null) {
            btlogin.setOnClickListener(View.OnClickListener {
                val mail = findViewById<View>(R.id.mail) as EditText
                val password = findViewById<View>(R.id.password) as EditText
                val email: String = mail!!.getText().toString()
                val psd: String = password!!.getText().toString()
                mail.setText("")
                password.setText("")
                if (email == "admin@gmail.com" && psd == "1234") {
                    Toast.makeText(this@MainActivity, "Connection reussi", Toast.LENGTH_SHORT).show()
                    startActivity(intentHome)
                } else {
                    Toast.makeText(
                        this@MainActivity,
                        "Email ou Password Incorrect !",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            })
        }
    }
}
