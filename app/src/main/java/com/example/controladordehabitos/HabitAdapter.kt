package com.example.controladordehabitos

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.RecyclerView
import java.time.LocalDate
import com.example.controladordehabitos.databinding.ItemHabitoBinding

class HabitAdapter(
    private val habits: MutableList<Habit>,
    private val onHabitUpdated: () -> Unit
) : RecyclerView.Adapter<HabitAdapter.HabitViewHolder>() {

    inner class HabitViewHolder(val binding: ItemHabitoBinding)
        : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HabitViewHolder {
        val binding = ItemHabitoBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return HabitViewHolder(binding)
    }

    override fun getItemCount(): Int = habits.size

    override fun onBindViewHolder(holder: HabitViewHolder, position: Int) {
        val habit = habits[position]
        val today = LocalDate.now().toString()

        holder.binding.txtNomeHabito.text = habit.name
        holder.binding.txtDias.text = "Dias seguidos: ${habit.streak}"

        // Se já cumpriu hoje → desabilita o botão
        if (habit.lastCompleted == today) {
            holder.binding.btnCumprir.isEnabled = false
            holder.binding.btnCumprir.text = "Concluído ✅"
        } else {
            holder.binding.btnCumprir.isEnabled = true
            holder.binding.btnCumprir.text = "Cumprir Hoje ✅"
        }

        // Excluir o habito
        holder.binding.btnExcluir.setOnClickListener {
            AlertDialog.Builder(holder.itemView.context)
                .setTitle("Excluir hábito")
                .setMessage("Tem certeza que deseja excluir '${habit.name}'?")
                .setPositiveButton("Sim") { _, _ ->
                    habits.removeAt(position)
                    notifyItemRemoved(position)
                    notifyItemRangeChanged(position, habits.size)
                    onHabitUpdated() // salva alterações
                }
                .setNegativeButton("Cancelar", null)
                .show()
        }

        holder.binding.btnCumprir.setOnClickListener {
            // Se for novo dia, aumenta o streak
            if (habit.lastCompleted != today) {
                habit.streak++
                habit.lastCompleted = today
            }

            notifyItemChanged(position)
            onHabitUpdated()    // salva no SharedPreferences
        }
    }
}
