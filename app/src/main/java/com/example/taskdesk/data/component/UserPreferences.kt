package com.example.notenest.component
import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.first
import androidx.datastore.preferences.preferencesDataStore


val Context.dataStore by preferencesDataStore(name = "user_prefs")

class UserPreferences(private val context: Context) {
    companion object {
        private val LAST_RESET_DATE = stringPreferencesKey("last_reset_date")
    }

    suspend fun getLastResetDate(): String? {
        val prefs = context.dataStore.data.first()
        return prefs[LAST_RESET_DATE]
    }

    suspend fun setLastResetDate(date: String) {
        context.dataStore.edit { prefs ->
            prefs[LAST_RESET_DATE] = date
        }
    }
}
