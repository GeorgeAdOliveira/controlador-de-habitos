package com.example.controladordehabitos

import android.content.Context
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken


class ProgressoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_progresso)

        // Referências
        val txtTotalHabitos = findViewById<TextView>(R.id.txtTotalHabitos)
        val txtTotalDias = findViewById<TextView>(R.id.txtTotalDias)
        val txtMaiorSequencia = findViewById<TextView>(R.id.txtMaiorSequencia)
        val txtHabitoForte = findViewById<TextView>(R.id.txtHabitoForte)
        val btnVoltar = findViewById<Button>(R.id.btnVoltar)

        // Carregar hábitos
        val habitos = carregarHabitos()

        // Cálculos
        val totalHabitos = habitos.size
        val totalDias = habitos.sumOf { it.streak }
        val maiorSequencia = habitos.maxOfOrNull { it.streak } ?: 0
        val habitoForte = habitos.maxByOrNull { it.streak }?.name ?: "Nenhum"

        // Exibir
        txtTotalHabitos.text = "Total de hábitos: $totalHabitos"
        txtTotalDias.text = "Total de dias cumpridos: $totalDias"
        txtMaiorSequencia.text = "Maior sequência: $maiorSequencia dias"
        txtHabitoForte.text = "Hábito mais forte: $habitoForte"

        // Botão Voltar
        btnVoltar.setOnClickListener {
            finish()
        }
    }

    private fun carregarHabitos(): MutableList<Habit> {
        val shared = getSharedPreferences("habits", Context.MODE_PRIVATE)
        val json = shared.getString("habit_list", null) ?: return mutableListOf()

        val type = object : TypeToken<MutableList<Habit>>() {}.type
        return Gson().fromJson(json, type)

    }
}