package com.example.controladordehabitos

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.controladordehabitos.databinding.ActivityMainBinding
import android.content.Context
import android.content.Intent
import androidx.appcompat.app.AlertDialog
import android.widget.EditText
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: HabitAdapter
    private val habits = mutableListOf<Habit>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        loadHabits()

        adapter = HabitAdapter(habits) {
            saveHabits()
        }

        binding.recyclerHabitos.layoutManager = LinearLayoutManager(this)
        binding.recyclerHabitos.adapter = adapter

        binding.btnAddHabito.setOnClickListener {
            showAddHabitDialog()
        }

        binding.btnProgresso.setOnClickListener {
            val intent = Intent(this, ProgressoActivity::class.java)
            startActivity(intent)
        }

    }

    private fun showAddHabitDialog() {
        val editText = EditText(this)
        editText.hint = "Nome do hábito"

        AlertDialog.Builder(this)
            .setTitle("Novo Hábito")
            .setView(editText)
            .setPositiveButton("Adicionar") { _, _ ->
                val name = editText.text.toString()
                if (name.isNotBlank()) {
                    habits.add(Habit(name))
                    adapter.notifyItemInserted(habits.size - 1)
                    saveHabits()
                }
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    private fun saveHabits() {
        val shared = getSharedPreferences("habits", Context.MODE_PRIVATE)
        val editor = shared.edit()
        val json = Gson().toJson(habits)
        editor.putString("habit_list", json)
        editor.apply()
    }
    private fun loadHabits() {
        val shared = getSharedPreferences("habits", Context.MODE_PRIVATE)
        val json = shared.getString("habit_list", null)

        if (json != null) {
            val type = object : TypeToken<MutableList<Habit>>() {}.type
            val loadedList: MutableList<Habit> = Gson().fromJson(json, type)
            habits.addAll(loadedList)
        }
    }
}
