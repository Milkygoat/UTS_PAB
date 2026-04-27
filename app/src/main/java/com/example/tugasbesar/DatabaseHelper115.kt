package com.example.tugasbesar

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper115(context115: Context?) : SQLiteOpenHelper(context115, DATABASE_NAME115, null, DATABASE_VERSION115) {

    override fun onCreate(db115: SQLiteDatabase) {
        val createTableUser115 = ("CREATE TABLE " + TABLE_USER115 + " (" +
                COL_USER_ID115 + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_USERNAME115 + " TEXT, " +
                COL_PASSWORD115 + " TEXT)")
        db115.execSQL(createTableUser115)

        val createTableTrans115 = ("CREATE TABLE " + TABLE_TRANS115 + " (" +
                COL_TRANS_ID115 + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_TRANS_USER_ID115 + " INTEGER, " +
                COL_KATEGORI115 + " TEXT, " +
                COL_NOMINAL115 + " REAL, " +
                COL_KETERANGAN115 + " TEXT, " +
                COL_TANGGAL115 + " TEXT)")
        db115.execSQL(createTableTrans115)
    }

    override fun onUpgrade(db115: SQLiteDatabase, oldVersion115: Int, newVersion115: Int) {
        db115.execSQL("DROP TABLE IF EXISTS " + TABLE_USER115)
        db115.execSQL("DROP TABLE IF EXISTS " + TABLE_TRANS115)
        onCreate(db115)
    }

    fun registerUser115(username115: String?, password115: String?): Long {
        val db115 = this.writableDatabase
        val values115 = ContentValues()
        values115.put(COL_USERNAME115, username115)
        values115.put(COL_PASSWORD115, password115)
        return db115.insert(TABLE_USER115, null, values115)
    }

    fun checkUser115(username115: String?, password115: String?): Int {
        val db115 = this.readableDatabase
        val cursor115 = db115.query(
            TABLE_USER115, arrayOf(COL_USER_ID115),
            COL_USERNAME115 + "=? AND " + COL_PASSWORD115 + "=?",
            arrayOf(username115, password115), null, null, null
        )
        var userId115 = -1
        if (cursor115 != null && cursor115.moveToFirst()) {
            userId115 = cursor115.getInt(0)
            cursor115.close()
        }
        return userId115
    }

    fun addTransaction115(userId115: Int, kategori115: String?, nominal115: Double, keterangan115: String?, tanggal115: String?): Long {
        val db115 = this.writableDatabase
        val values115 = ContentValues()
        values115.put(COL_TRANS_USER_ID115, userId115)
        values115.put(COL_KATEGORI115, kategori115)
        values115.put(COL_NOMINAL115, nominal115)
        values115.put(COL_KETERANGAN115, keterangan115)
        values115.put(COL_TANGGAL115, tanggal115)
        return db115.insert(TABLE_TRANS115, null, values115)
    }

    fun getAllTransactions115(userId115: Int): Cursor {
        val db115 = this.readableDatabase
        return db115.rawQuery("SELECT * FROM " + TABLE_TRANS115 + " WHERE " + COL_TRANS_USER_ID115 + "=? ORDER BY " + COL_TRANS_ID115 + " DESC", arrayOf(userId115.toString()))
    }

    fun getTransactionsByCategory115(userId115: Int, kategori115: String?): Cursor {
        val db115 = this.readableDatabase
        return db115.rawQuery("SELECT * FROM " + TABLE_TRANS115 + " WHERE " + COL_TRANS_USER_ID115 + "=? AND " + COL_KATEGORI115 + "=?", arrayOf(userId115.toString(), kategori115))
    }

    fun updateTransaction115(id115: Int, kategori115: String?, nominal115: Double, keterangan115: String?, tanggal115: String?): Int {
        val db115 = this.writableDatabase
        val values115 = ContentValues()
        values115.put(COL_KATEGORI115, kategori115)
        values115.put(COL_NOMINAL115, nominal115)
        values115.put(COL_KETERANGAN115, keterangan115)
        values115.put(COL_TANGGAL115, tanggal115)
        return db115.update(TABLE_TRANS115, values115, COL_TRANS_ID115 + "=?", arrayOf(id115.toString()))
    }

    fun deleteTransaction115(id115: Int): Int {
        val db115 = this.writableDatabase
        return db115.delete(TABLE_TRANS115, COL_TRANS_ID115 + "=?", arrayOf(id115.toString()))
    }

    companion object {
        private const val DATABASE_NAME115 = "ExpenseTracker115.db"
        private const val DATABASE_VERSION115 = 1

        private const val TABLE_USER115 = "users115"
        private const val COL_USER_ID115 = "_id"
        private const val COL_USERNAME115 = "username115"
        private const val COL_PASSWORD115 = "password115"

        private const val TABLE_TRANS115 = "transactions115"
        private const val COL_TRANS_ID115 = "_id"
        private const val COL_TRANS_USER_ID115 = "user_id115"
        private const val COL_KATEGORI115 = "kategori115"
        private const val COL_NOMINAL115 = "nominal115"
        private const val COL_KETERANGAN115 = "keterangan115"
        private const val COL_TANGGAL115 = "tanggal115"
    }
}
