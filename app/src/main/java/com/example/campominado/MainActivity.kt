package com.example.campominado

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        val edtNome = findViewById<EditText>(R.id.edtNome)
        val btnJogar = findViewById<Button>(R.id.btnJogar)
        val btnHistorico = findViewById<Button>(R.id.btnHistorico)

        btnJogar.setOnClickListener {

            val intent = Intent(this, GameActivity::class.java)

            intent.putExtra(
                "nome",
                edtNome.text.toString()
            )

            startActivity(intent)
        }

        btnHistorico.setOnClickListener {

            startActivity(
                Intent(this, HistoricoActivity::class.java)
            )
        }
    }
}