package com.example.authapp

import android.content.Context
import android.content.SharedPreferences

class PrefManager private constructor(context: Context) {

    private
    val sharedPreferences: SharedPreferences

    companion object {
        private const val PREFS_FILENAME = "AuthAppPrefs"
        private const val KEY_IS_LOGGED_IN = "isLoggedIn"
        private const val KEY_USERNAME = "username"
        private const val KEY_PASSWORD = "password"

        @Volatile
        private var instance: PrefManager? = null

        //fungsi untuk get istance dari prefManager
        fun getInstance(context: Context): PrefManager {
            return instance ?: synchronized(this) {
                instance ?: PrefManager(context.applicationContext).also {
                    instance = it
                }
            }
        }
    }

    init {
        sharedPreferences = context.getSharedPreferences(PREFS_FILENAME,
            Context.MODE_PRIVATE)
    }

    //buat fungsi yang digunakan untuk menyimpan data status user login
    fun setLoggedIn(isLoggedIn: Boolean) {

        //buat editor
        val editor = sharedPreferences.edit()

        //update data by key value
        editor.putBoolean(KEY_IS_LOGGED_IN, isLoggedIn)

        //apply perubahan data
        editor.apply()
    }

    //buat fungsi untuk cek apakak user sudah login atau belum
    fun isLoggedIn(): Boolean {
        //ambil value dari KEY_IS_Logged_IN dengan default value false
        return sharedPreferences.getBoolean(KEY_IS_LOGGED_IN, false)
    }

    //fungsi untuk simpan username
    fun saveUsername(username: String) {
        //buat editor
        val editor = sharedPreferences.edit()

        // update value based on KEY value
        editor.putString(KEY_USERNAME, username)

        //apply perubahan data
        editor.apply()
    }

    //fungsi untuk simpan password
    fun savePassword(password: String) {
        val editor = sharedPreferences.edit()

        editor.putString(KEY_PASSWORD, password)

        editor.apply()
    }

    //fungsi untuk ambil atau baca username
    fun getUsername(): String {
        //kalau ada data return
        //kalau tidak return empty string
        return sharedPreferences.getString(KEY_USERNAME, "")?:""
    }

    //fungsi untuk ambil password
    fun getPassword(): String{
        return sharedPreferences.getString(KEY_PASSWORD,"")?:""
    }

}