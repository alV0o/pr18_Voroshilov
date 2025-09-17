package com.example.pr18_voroshilov

import android.content.SharedPreferences
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    lateinit var pref:SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }

    fun firstClick(view: View) {
        Snackbar.make(view, R.string.first_message, Snackbar.LENGTH_LONG).show()
    }

    fun secondClick(view: View) {
        val snackbar = Snackbar.make(view, R.string.second_message, Snackbar.LENGTH_LONG)
        snackbar.setAction(R.string.second_message2, View.OnClickListener {
            Snackbar.make(view, R.string.second_message3, Snackbar.LENGTH_LONG).show()
        })
        snackbar.show()
    }

    fun thirdClick(view: View) {
        pref = getPreferences(MODE_PRIVATE)
        val count = pref.getInt("countMemory", 0) + 1
        Snackbar.make(view, "Вы нажали $count раз", Snackbar.LENGTH_LONG).show()

        val ed = pref.edit()
        ed.putInt("countMemory", count)
        ed.apply()

    }

}