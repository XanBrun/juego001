
package com.rolmultijugador.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.rolmultijugador.R
import com.rolmultijugador.models.Monster

class MonsterAdapter(private val monsters: List<Monster>) : RecyclerView.Adapter<MonsterAdapter.MonsterViewHolder>() {
    class MonsterViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvName: TextView = view.findViewById(R.id.tvMonsterName)
        val tvHp: TextView = view.findViewById(R.id.tvMonsterHp)
        val tvAttack: TextView = view.findViewById(R.id.tvMonsterAttack)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MonsterViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.monster_row, parent, false)
        return MonsterViewHolder(view)
    }

    override fun onBindViewHolder(holder: MonsterViewHolder, position: Int) {
        val monster = monsters[position]
        holder.tvName.text = "☠ ${monster.name}"
        holder.tvHp.text = "HP: ${monster.hp}"
        holder.tvAttack.text = "Attack: ${monster.attack}"
    }

    override fun getItemCount() = monsters.size
}
