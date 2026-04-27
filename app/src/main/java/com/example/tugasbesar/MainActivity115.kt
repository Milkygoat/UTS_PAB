package com.example.tugasbesar

import android.content.Intent
import android.database.Cursor
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import android.widget.SimpleCursorAdapter
import android.widget.Spinner
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.text.NumberFormat
import java.util.ArrayList
import java.util.Locale

class MainActivity115 : AppCompatActivity() {
    private lateinit var lvTransactions115: ListView
    private lateinit var spFilter115: Spinner
    private lateinit var btnAdd115: Button
    private lateinit var dbHelper115: DatabaseHelper115
    private var userId115 = 0

    override fun onCreate(savedInstanceState115: Bundle?) {
        super.onCreate(savedInstanceState115)
        setContentView(R.layout.activity_main0115)

        dbHelper115 = DatabaseHelper115(this)
        userId115 = getIntent().getIntExtra("USER_ID115", -1)

        lvTransactions115 = findViewById(R.id.lvTransactions115)
        spFilter115 = findViewById(R.id.spFilter115)
        btnAdd115 = findViewById(R.id.btnAdd115)

        setupFilter115()
        loadTransactions115(null)

        btnAdd115.setOnClickListener {
            val intent115 = Intent(this@MainActivity115, AddEditActivity115::class.java)
            intent115.putExtra("USER_ID115", userId115)
            startActivity(intent115)
        }

        lvTransactions115.onItemClickListener = AdapterView.OnItemClickListener { parent115, view115, position115, id115 ->
            val cursor115 = parent115.getItemAtPosition(position115) as Cursor
            val intent115 = Intent(this@MainActivity115, AddEditActivity115::class.java)
            intent115.putExtra("USER_ID115", userId115)
            intent115.putExtra("TRANS_ID115", cursor115.getInt(cursor115.getColumnIndexOrThrow("_id")))
            intent115.putExtra("KATEGORI115", cursor115.getString(cursor115.getColumnIndexOrThrow("kategori115")))
            intent115.putExtra("NOMINAL115", cursor115.getDouble(cursor115.getColumnIndexOrThrow("nominal115")))
            intent115.putExtra("KETERANGAN115", cursor115.getString(cursor115.getColumnIndexOrThrow("keterangan115")))
            intent115.putExtra("TANGGAL115", cursor115.getString(cursor115.getColumnIndexOrThrow("tanggal115")))
            startActivity(intent115)
        }

        spFilter115.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent115: AdapterView<*>, view115: View?, position115: Int, id115: Long) {
                val selected115 = parent115.getItemAtPosition(position115).toString()
                if (selected115 == "Semua Kategori") {
                    loadTransactions115(null)
                } else {
                    loadTransactions115(selected115)
                }
            }

            override fun onNothingSelected(parent115: AdapterView<*>?) {}
        }
    }

    override fun onResume() {
        super.onResume()
        loadTransactions115(null)
        setupFilter115()
    }

    private fun setupFilter115() {
        val categories115: MutableList<String> = ArrayList()
        categories115.add("Semua Kategori")
        val cursor115 = dbHelper115.getAllTransactions115(userId115)
        if (cursor115.moveToFirst()) {
            do {
                val cat115 = cursor115.getString(cursor115.getColumnIndexOrThrow("kategori115"))
                if (!categories115.contains(cat115)) {
                    categories115.add(cat115)
                }
            } while (cursor115.moveToNext())
        }
        cursor115.close()

        val adapter115 = ArrayAdapter(this, android.R.layout.simple_spinner_item, categories115)
        adapter115.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spFilter115.adapter = adapter115
    }

    private fun loadTransactions115(filter115: String?) {
        val cursor115: Cursor = if (filter115 == null) {
            dbHelper115.getAllTransactions115(userId115)
        } else {
            dbHelper115.getTransactionsByCategory115(userId115, filter115)
        }

        val from115 = arrayOf("kategori115", "nominal115", "keterangan115", "tanggal115")
        val to115 = intArrayOf(R.id.tvKategori115, R.id.tvNominal115, R.id.tvKeterangan115, R.id.tvTanggal115)

        val adapter115 = SimpleCursorAdapter(this, R.layout.item_transaction0115, cursor115, from115, to115, 0)

        adapter115.viewBinder = SimpleCursorAdapter.ViewBinder { view, cursor, columnIndex ->
            if (view.id == R.id.tvNominal115) {
                val nominal = cursor.getDouble(columnIndex)
                val format = NumberFormat.getCurrencyInstance(Locale("id", "ID"))
                (view as TextView).text = format.format(nominal)
                return@ViewBinder true
            }
            false
        }

        lvTransactions115.adapter = adapter115
    }
}
