package com.example.tugasbesar

import android.app.DatePickerDialog
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.Calendar

class AddEditActivity115 : AppCompatActivity() {
    private lateinit var etKategori115: EditText
    private lateinit var etNominal115: EditText
    private lateinit var etKeterangan115: EditText
    private lateinit var etTanggal115: EditText
    private lateinit var btnSave115: Button
    private lateinit var btnDelete115: Button
    private lateinit var tvTitle115: TextView
    private lateinit var dbHelper115: DatabaseHelper115
    private var userId115 = 0
    private var transId115 = -1

    override fun onCreate(savedInstanceState115: Bundle?) {
        super.onCreate(savedInstanceState115)
        setContentView(R.layout.activity_add_edit0115)

        dbHelper115 = DatabaseHelper115(this)
        etKategori115 = findViewById(R.id.etKategori115)
        etNominal115 = findViewById(R.id.etNominal115)
        etKeterangan115 = findViewById(R.id.etKeterangan115)
        etTanggal115 = findViewById(R.id.etTanggal115)
        btnSave115 = findViewById(R.id.btnSave115)
        btnDelete115 = findViewById(R.id.btnDelete115)
        tvTitle115 = findViewById(R.id.tvTitle115)

        etTanggal115.isFocusable = false
        etTanggal115.isClickable = true
        etTanggal115.setOnClickListener { showDatePickerDialog() }

        userId115 = intent.getIntExtra("USER_ID115", -1)
        if (intent.hasExtra("TRANS_ID115")) {
            transId115 = intent.getIntExtra("TRANS_ID115", -1)
            etKategori115.setText(intent.getStringExtra("KATEGORI115"))
            etNominal115.setText(intent.getDoubleExtra("NOMINAL115", 0.0).toString())
            etKeterangan115.setText(intent.getStringExtra("KETERANGAN115"))
            etTanggal115.setText(intent.getStringExtra("TANGGAL115"))
            tvTitle115.text = "Edit Transaksi"
            btnDelete115.visibility = View.VISIBLE
        }

        btnSave115.setOnClickListener {
            val kategori115 = etKategori115.text.toString()
            val nominal115 = etNominal115.text.toString().toDouble()
            val keterangan115 = etKeterangan115.text.toString()
            val tanggal115 = etTanggal115.text.toString()

            if (transId115 == -1) {
                dbHelper115.addTransaction115(userId115, kategori115, nominal115, keterangan115, tanggal115)
                Toast.makeText(this@AddEditActivity115, "Berhasil Tambah", Toast.LENGTH_SHORT).show()
            } else {
                dbHelper115.updateTransaction115(transId115, kategori115, nominal115, keterangan115, tanggal115)
                Toast.makeText(this@AddEditActivity115, "Berhasil Update", Toast.LENGTH_SHORT).show()
            }
            finish()
        }

        btnDelete115.setOnClickListener {
            dbHelper115.deleteTransaction115(transId115)
            Toast.makeText(this@AddEditActivity115, "Berhasil Hapus", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    private fun showDatePickerDialog() {
        val c = Calendar.getInstance()
        val year = c[Calendar.YEAR]
        val month = c[Calendar.MONTH]
        val day = c[Calendar.DAY_OF_MONTH]

        val datePickerDialog = DatePickerDialog(this,
            { _, year1, monthOfYear, dayOfMonth ->
                etTanggal115.setText(year1.toString() + "-" + String.format("%02d", monthOfYear + 1) + "-" + String.format("%02d", dayOfMonth))
            }, year, month, day
        )
        datePickerDialog.show()
    }
}
