
package com.rolmultijugador

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.rolmultijugador.models.Monster
import com.rolmultijugador.adapters.MonsterAdapter
import java.io.InputStream

class BestiaryActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bestiary)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerBestiary)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val monsters = loadMonsters()
        recyclerView.adapter = MonsterAdapter(monsters)
    }

    private fun loadMonsters(): List<Monster> {
        val jsonStream: InputStream = assets.open("bestiary.json")
        val json = jsonStream.bufferedReader().use { it.readText() }
        return Monster.fromJson(json)
    }
}
