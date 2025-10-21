package com.example.authapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.authapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var prefManager: PrefManager
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)

        //cek apakah user sudah login apa belum?
        //jika belum, maka arahkan user ke halaman login

        //prefManager dipanggil untuk mengetahui status

        prefManager = PrefManager.getInstance(this)

        cekLoginStatus()

        setContentView(binding.root)

        with(binding){

            //ambil data username
            var username = prefManager.getUsername()
            //set to text
            txtUsername.text = "Login sebagai: ${username}"

            //handle user logout
            btnLogout.setOnClickListener {
                //set login false
                prefManager.setLoggedIn(false)
                // check status untuk redirect user
                cekLoginStatus()

            }
        }
    }

    fun cekLoginStatus(){
        //jika belum login, arahkan ke halam login
        //jika sudah login, biarkam akses main activity
        var isLoggedIn = prefManager.isLoggedIn()
        if (!isLoggedIn){
            //arahkan ke halaman login
            var intent = Intent(this@MainActivity, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}