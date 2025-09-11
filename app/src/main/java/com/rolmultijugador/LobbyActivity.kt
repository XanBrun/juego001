
package com.rolmultijugador

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class LobbyActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lobby)

        val recyclerPlayers = findViewById<RecyclerView>(R.id.recyclerPlayers)
        recyclerPlayers.layoutManager = LinearLayoutManager(this)
        // Placeholder vacío
    }
}
