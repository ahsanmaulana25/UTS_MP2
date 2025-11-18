package com.example.uts_mp2

import android.content.Context

class SharedPrefManager(context: Context) {
    private val PREF_NAME = "UserPrefs"
    private val KEY_NAMA = "nama"
    private val KEY_USIA = "usia"
    private val KEY_JK = "jenis_kelamin"
    private val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

    fun saveData(nama: String, usia: String, jenisKelamin: String) {
        prefs.edit().apply {
            putString(KEY_NAMA, nama)
            putString(KEY_USIA, usia)
            putString(KEY_JK, jenisKelamin)
            apply()
        }
    }

    fun getNama(): String? = prefs.getString(KEY_NAMA, "")
    fun getUsia(): String? = prefs.getString(KEY_USIA, "")
    fun getJenisKelamin(): String? = prefs.getString(KEY_JK, "")
}