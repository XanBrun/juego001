
package com.rolmultijugador.models

import org.json.JSONArray
import org.json.JSONObject

data class Monster(val id: Int, val name: String, val hp: Int, val attack: Int) {
    companion object {
        fun fromJson(json: String): List<Monster> {
            val arr = JSONArray(json)
            val list = mutableListOf<Monster>()
            for (i in 0 until arr.length()) {
                val obj: JSONObject = arr.getJSONObject(i)
                list.add(Monster(obj.getInt("id"), obj.getString("name"), obj.getInt("hp"), obj.getInt("attack")))
            }
            return list
        }
    }
}
