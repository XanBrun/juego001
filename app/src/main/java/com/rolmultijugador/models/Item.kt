
package com.rolmultijugador.models

import org.json.JSONArray
import org.json.JSONObject

data class Item(val id: Int, val name: String, val category: String, val power: Int) {
    companion object {
        fun fromJson(json: String): List<Item> {
            val arr = JSONArray(json)
            val list = mutableListOf<Item>()
            for (i in 0 until arr.length()) {
                val obj: JSONObject = arr.getJSONObject(i)
                list.add(Item(obj.getInt("id"), obj.getString("name"), obj.getString("category"), obj.getInt("power")))
            }
            return list
        }
    }
}
