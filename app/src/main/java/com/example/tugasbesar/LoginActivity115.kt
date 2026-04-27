package com.example.tugasbesar

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity115 : AppCompatActivity() {
    private lateinit var etUsername115: EditText
    private lateinit var etPassword115: EditText
    private lateinit var btnLogin115: Button
    private lateinit var btnRegister115: Button
    private lateinit var dbHelper115: DatabaseHelper115

    override fun onCreate(savedInstanceState115: Bundle?) {
        super.onCreate(savedInstanceState115)
        setContentView(R.layout.activity_login0115)

        dbHelper115 = DatabaseHelper115(this)
        etUsername115 = findViewById(R.id.etUsername115)
        etPassword115 = findViewById(R.id.etPassword115)
        btnLogin115 = findViewById(R.id.btnLogin115)
        btnRegister115 = findViewById(R.id.btnRegister115)

        btnLogin115.setOnClickListener {
            val username115 = etUsername115.text.toString()
            val password115 = etPassword115.text.toString()
            val userId115 = dbHelper115.checkUser115(username115, password115)
            if (userId115 != -1) {
                val intent115 = Intent(this@LoginActivity115, MainActivity115::class.java)
                intent115.putExtra("USER_ID115", userId115)
                startActivity(intent115)
                finish()
            } else {
                Toast.makeText(this@LoginActivity115, "Login Gagal", Toast.LENGTH_SHORT).show()
            }
        }

        btnRegister115.setOnClickListener {
            val username115 = etUsername115.text.toString()
            val password115 = etPassword115.text.toString()
            if (dbHelper115.registerUser115(username115, password115) != -1L) {
                Toast.makeText(this@LoginActivity115, "Registrasi Berhasil", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this@LoginActivity115, "Registrasi Gagal", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
