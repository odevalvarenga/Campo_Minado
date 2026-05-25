package com.example.campominado

import android.os.Bundle
import android.widget.Button
import android.widget.GridLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class GameActivity : AppCompatActivity() {

    var pontos = 0
    var gameOver = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_game)

        val txtNome = findViewById<TextView>(R.id.txtNome)
        val txtPontos = findViewById<TextView>(R.id.txtPontos)
        val grid = findViewById<GridLayout>(R.id.grid)

        val nome = intent.getStringExtra("nome")

        txtNome.text = nome

        for(i in 0 until 9){

            val botao = Button(this)

            botao.text = "?"

            botao.setBackgroundColor(
                resources.getColor(R.color.roxo)
            )

            botao.setTextColor(
                resources.getColor(R.color.branco)
            )

            val params = GridLayout.LayoutParams()

            params.width = 220
            params.height = 220

            params.setMargins(10,10,10,10)

            botao.layoutParams = params

            botao.setOnClickListener {

                if(gameOver) return@setOnClickListener

                botao.isEnabled = false

                if(i == 2 || i == 7){

                    botao.text = "💣"

                    gameOver = true

                    Toast.makeText(
                        this,
                        "GAME OVER",
                        Toast.LENGTH_LONG
                    ).show()

                }else{

                    botao.text = "✔"

                    pontos += 10

                    txtPontos.text = "Pontos: $pontos"
                }
            }

            grid.addView(botao)
        }
    }
}