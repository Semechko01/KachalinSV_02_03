package com.example.kachalinsv_2_03

import android.content.Intent
import android.content.SharedPreferences
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.widget.AppCompatButton
import androidx.appcompat.widget.AppCompatEditText

class MainActivity : AppCompatActivity() {
    private lateinit var button : AppCompatButton
    private lateinit var login : AppCompatEditText
    private lateinit var password : AppCompatEditText
    private lateinit var pref : SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        var lg = "ects"
        var ps = "ects2026"
        pref = getSharedPreferences("user", MODE_PRIVATE)
        if(pref.getBoolean("exit",false) == true)
        {
            startActivity(Intent(this, ListContact::class.java))
        }
        button = findViewById(R.id.login_button)
        login = findViewById(R.id.login)
        password = findViewById(R.id.pass)

        button.setOnClickListener {
            if(login.text.toString().length == 0 || password.text.toString().length == 0)
            {
                showAlert("Введите логин и пароль")
                return@setOnClickListener
            }
            if(pref.getString("login", null) == null)
            {
                pref.edit().putString("login",login.text.toString()).putString("password",password.text.toString()).putBoolean("exit",true).apply()
                startActivity(Intent(this, ListContact::class.java))
            }
            else
            {
                if(login.text.toString() == lg && password.text.toString() == ps)
                {
                    pref.edit().putString("login",login.text.toString()).putString("password",password.text.toString()).putBoolean("exit",true).apply()
                    startActivity(Intent(this, ListContact::class.java))
                }
                else
                {
                    showAlert("Неверный логин или пароль")
                    return@setOnClickListener
                }
            }

        }
    }
    fun showAlert(message: String) {
        AlertDialog.Builder(this)
            .setTitle("Выполнено")
            .setMessage(message)
            .setPositiveButton("OK") { dialog, _ -> dialog.dismiss() }
            .setCancelable(false)
            .show()
    }
}