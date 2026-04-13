package com.example.flowtest

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// Extension property
val Context.dataStore by preferencesDataStore(name = "user_prefs")

class UserManager(private val context: Context) {

    companion object {
        val USER_NAME = stringPreferencesKey("USER_NAME")
        val USER_AGE = intPreferencesKey("USER_AGE")
    }


    suspend fun storeUser(age: Int, name: String) {
        context.dataStore.edit {
            it[USER_NAME] = name
            it[USER_AGE] = age
        }
    }


    val userNameFlow: Flow<String> = context.dataStore.data
        .map { preferences ->
            preferences[USER_NAME] ?: ""
        }


    val userAgeFlow: Flow<Int> = context.dataStore.data
        .map { preferences ->
            preferences[USER_AGE] ?: 0
        }
}