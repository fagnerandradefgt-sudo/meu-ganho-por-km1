
package com.fagner.meuganho

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val tela = LinearLayout(this)
        tela.orientation = LinearLayout.VERTICAL
        tela.gravity = Gravity.CENTER
        tela.setPadding(32, 32, 32, 32)
        tela.setBackgroundColor(Color.rgb(18, 24, 38))

        val titulo = TextView(this)
        titulo.text = "MEU GANHO POR KM"
        titulo.textSize = 28f
        titulo.setTextColor(Color.WHITE)
        titulo.gravity = Gravity.CENTER

        val descricao = TextView(this)
        descricao.text = "\nControle seus ganhos na Uber, 99 e inDrive."
        descricao.textSize = 18f
        descricao.setTextColor(Color.WHITE)
        descricao.gravity = Gravity.CENTER

        tela.addView(titulo)
        tela.addView(descricao)

        setContentView(tela)
    }
}
