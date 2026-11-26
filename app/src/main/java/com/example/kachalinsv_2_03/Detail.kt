package com.example.kachalinsv_2_03

import android.content.SharedPreferences
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView

class Detail : AppCompatActivity() {
    private lateinit var textView: TextView
    private lateinit var textView2: TextView
    private lateinit var textView3: TextView
    private lateinit var pref: SharedPreferences
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)
        textView = findViewById(R.id.info_n)
        textView2 = findViewById(R.id.info_nn)
        textView3 = findViewById(R.id.info_t)
        pref = getSharedPreferences("j", MODE_PRIVATE)
        textView.setText(pref.getString("f1",""))
        textView2.setText(pref.getString("f2",""))
        textView3.setText(pref.getString("f3",""))
    }
}