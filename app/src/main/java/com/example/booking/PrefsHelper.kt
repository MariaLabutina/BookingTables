package com.example.booking

import android.content.Context

class PrefsHelper(context: Context) {
    // Для обычных SharedPreferences
    private val sharedPrefs = context.getSharedPreferences("my_prefs", Context.MODE_PRIVATE)
    // Сохранение строк
    fun saveStrings(key1: String, value1: String, key2: String, value2: String) {
        sharedPrefs.edit()
            .putString(key1, value1)
            .putString(key2, value2)
            .apply()
    }

    // Загрузка строк
    fun loadStrings(key1: String, key2: String): Pair<String, String> {
        return Pair(
            sharedPrefs.getString(key1, ""),
            sharedPrefs.getString(key2, "")
        ) as Pair<String, String>
    }
}