package com.example.kachalinsv_2_03

import android.content.Intent
import android.content.SharedPreferences
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.widget.AppCompatButton

class ListContact : AppCompatActivity() {
    private lateinit var button : AppCompatButton
    private lateinit var listView: ListView
    private lateinit var pref : SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_list_contact)
        pref = getSharedPreferences("j", MODE_PRIVATE)
        var pref2 = getSharedPreferences("user", MODE_PRIVATE)
        button = findViewById(R.id.outbutton)
        listView = findViewById(R.id.listview)
        val myItems2 = arrayOf(
            Contact("Матвей", "89125287682","Все отлично") ,
            Contact("Никита", "83258972893","Привет всем"),
            Contact("Ваня", "89353732356","День замечательный"),
            Contact("Тимофей", "8923727463","Приятная погода"),
            Contact("Ярик", "8372834242","Хороший день"),
        )
        val myItems = arrayOf("Матвей", "Никита", "Ваня","Тимофей","Ярик")
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, myItems)
        listView.adapter = adapter

        button.setOnClickListener {
            pref2.edit().putString("login","").putString("password","").putBoolean("exit",false).apply()
            startActivity(Intent(this,MainActivity::class.java))
        }
        listView.setOnItemClickListener { _, _, position, _ ->
            val clickedItem = myItems[position]
            val obj = myItems2[position]
            pref.edit().putString("f1",obj.name).putString("f2",obj.telefon).putString("f3",obj.title).apply()
            startActivity(Intent(this,Detail::class.java))

        }
    }
}