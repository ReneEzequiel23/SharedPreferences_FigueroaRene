package figueroa.rene.login

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "user_prefs")

class DataStoreManager(private val context: Context) {

    companion object {
        val IS_LOGGED_IN = booleanPreferencesKey("is_logged_in")
        val CART_ITEMS = stringPreferencesKey("cart_items")
    }

    val isLoggedIn: Flow<Boolean> = context.dataStore.data.map { preferences ->
        preferences[IS_LOGGED_IN] ?: false
    }

    suspend fun saveLoginStatus(isLoggedIn: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[IS_LOGGED_IN] = isLoggedIn
        }
    }

    val cartItems: Flow<List<Int>> = context.dataStore.data.map { preferences ->
        val cartString = preferences[CART_ITEMS] ?: ""
        if (cartString.isEmpty()) emptyList()
        else cartString.split(",").mapNotNull { it.toIntOrNull() }
    }

    suspend fun saveCart(cartIds: List<Int>) {
        val cartString = cartIds.joinToString(",")
        context.dataStore.edit { preferences ->
            preferences[CART_ITEMS] = cartString
        }
    }

    suspend fun logout() {
        context.dataStore.edit { preferences ->
            preferences.clear()
        }
    }
}