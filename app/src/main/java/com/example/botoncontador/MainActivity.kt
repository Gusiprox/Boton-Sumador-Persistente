package com.example.botoncontador

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    companion object{
        val CONTADOR = "contador"
    }

    var number: Int = 0

    private lateinit var numberText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        numberText = findViewById<TextView>(R.id.numberText)

        if (savedInstanceState!=null) {

            number = savedInstanceState.getInt(CONTADOR, 0)
        }

        reloadText()
    }

    fun addCount(v: View){
        sumar()
        reloadText()

    }

    private fun sumar(){
        number++
    }

    private fun reloadText(){
        numberText.text = number.toString()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt(CONTADOR,number)

    }

}