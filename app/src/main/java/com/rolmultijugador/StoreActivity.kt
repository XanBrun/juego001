
package com.rolmultijugador

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.rolmultijugador.models.Item
import com.rolmultijugador.adapters.ItemAdapter
import java.io.InputStream

class StoreActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_store)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerStore)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val items = loadItems()
        recyclerView.adapter = ItemAdapter(items)
    }

    private fun loadItems(): List<Item> {
        val jsonStream: InputStream = assets.open("items.json")
        val json = jsonStream.bufferedReader().use { it.readText() }
        return Item.fromJson(json)
    }
}
