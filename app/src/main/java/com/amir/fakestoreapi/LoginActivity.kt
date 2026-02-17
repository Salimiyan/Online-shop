package com.amir.fakestoreapi

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.amir.fakestoreapi.model.UserPass
import com.amir.fakestoreapi.remote.RetrofitHelper
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class LoginActivity : AppCompatActivity() {

    private lateinit var login: Button
    private lateinit var username: EditText
    private lateinit var password: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val sharedPreferences = getSharedPreferences("SharedPref", MODE_PRIVATE)

        login = findViewById(R.id.login)
        username = findViewById(R.id.username)
        password = findViewById(R.id.password)

        username.setText("mor_2314")
        password.setText("83r5^_")

        login.setOnClickListener {

            val user = username.text.toString()
            val pass = password.text.toString()

            val userPass = UserPass(username = user, password = pass)
            GlobalScope.launch {
                try {
                    val response = RetrofitHelper.storeApi.login(userPass)
                    val token = response.token
                    val myEdit = sharedPreferences.edit()
                    myEdit.putString("TOKEN", token)
                    myEdit.apply()

                    val intent = Intent(this@LoginActivity, MainActivity::class.java)
                    startActivity(intent)
                    finish()
                } catch (e: Exception) {
                    withContext(Dispatchers.Main) {
                        Toast.makeText(this@LoginActivity, e.message, Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
    }
}