package com.example.authapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.authapp.databinding.ActivityRegisterBinding

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding

    private lateinit var prefManager: PrefManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityRegisterBinding.inflate(layoutInflater)
        prefManager = PrefManager.getInstance(this)

        setContentView(binding.root)

        with(binding){

            //ketika user klik login
            txtLogin.setOnClickListener {
                var intent = Intent(this@RegisterActivity, LoginActivity::class.java)

                startActivity(intent)
                finish()
            }

            //handle proses register
            btnRegister.setOnClickListener {
                //ambil username dan password inputan dari user
                var username = edtUsername.text.toString()
                var password = edtPassword.text.toString()
                var passeordConfirm = edtPasswordConfirm.text.toString()

                //validasi username, password dan passwordConfirm
                //jika kosong dimunculkan toast
                if (username.isEmpty() || password.isEmpty() || passeordConfirm.isEmpty()) {
                    Toast.makeText(
                        this@RegisterActivity,
                        "Semua form harus diisi",
                        Toast.LENGTH_SHORT
                    ).show()
                } else if (password != passeordConfirm){
                    //jika password dan retype password tidak sama
                    Toast.makeText(
                        this@RegisterActivity,
                        "Password dan Confirm Password tidak sama",
                        Toast.LENGTH_SHORT
                    ).show()
                }else{
                    //simpan data username dan password ke sharedpreferences
                    prefManager.saveUsername(username)
                    prefManager.savePassword(password)

                    // set login ke true, karena register berhasil
                    prefManager.setLoggedIn(true)

                    //handle sukses register
                    checkLoginStatus()
                }
            }

        }
    }

    //cek apakah register berhasil
    fun checkLoginStatus(){
        val isLoggedIn = prefManager.isLoggedIn()

        //jika berhasil arahkan ke main activity
        //jika gagal, munculkan toast dan tetap di halaman RaegisterActivity
        if (isLoggedIn){
            //show Toast
            Toast.makeText(
                this@RegisterActivity,
                "Register berhasil",
                Toast.LENGTH_SHORT
            ).show()

            //arahkan user ke main activity
            var intent = Intent(this@RegisterActivity, MainActivity::class.java)
            startActivity(intent)
            finish()
        } else{
            Toast.makeText(
                this@RegisterActivity,
                "Register gagal",
                Toast.LENGTH_SHORT
            ).show()
        }

    }
}