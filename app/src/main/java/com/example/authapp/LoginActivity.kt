package com.example.authapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.authapp.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    private lateinit var prefManager: PrefManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityLoginBinding.inflate(layoutInflater)
        prefManager = PrefManager.getInstance(this)

        setContentView(binding.root)

        with(binding){

            txtRegister.setOnClickListener {
                var intent = Intent(this@LoginActivity, RegisterActivity::class.java)
                startActivity(intent)
                finish()
            }

            //Handle login user
            //bandingkan username dan password dengan yang ada di sharedpreferences
            btnLogin.setOnClickListener {
                //ambil username password input dari user
                var usernameInput = edtUsername.text.toString()
                var passwordInput = edtPassword.text.toString()
                var username = prefManager.getUsername()
                var password = prefManager.getPassword()

                //cek kalau empty harusnya show toast error
                if (usernameInput.isEmpty() || passwordInput.isEmpty()){
                    Toast.makeText(
                        this@LoginActivity,
                        "Username dan Password harus diisi",
                        Toast.LENGTH_SHORT
                    ).show()
                }else if (usernameInput == username && passwordInput == password ){
                    prefManager.setLoggedIn(true)

                    var intent = Intent(this@LoginActivity, MainActivity::class.java)
                    startActivity(intent)
                    finish()
                }
            }

        }

    }
}