
package com.rolmultijugador

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.rolmultijugador.models.PlayerCharacter

class CharacterCreationActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_character_creation)

        val etName = findViewById<EditText>(R.id.etName)
        val btnCreate = findViewById<Button>(R.id.btnCreate)
        btnCreate.setOnClickListener {
            val name = etName.text.toString()
            if(name.isNotBlank()) {
                val character = PlayerCharacter(name, 10, 5, 5)
                Toast.makeText(this, "Personaje $name creado!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
