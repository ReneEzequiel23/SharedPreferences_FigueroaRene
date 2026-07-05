package figueroa.rene.login
import android.content.Context
import android.content.SharedPreferences

class PreferenceManager(context: Context) {
    private val sharedPreferences: SharedPreferences
    = context.getSharedPreferences("user_prefs", Context.MODE_PRIVATE)

    fun saveLoginStatus(isLoggedIn: Boolean) {
        sharedPreferences.edit().putBoolean("is_logged_in", isLoggedIn).apply()
    }

    fun isLoggedIn(): Boolean {
        return sharedPreferences.getBoolean("is_logged_in", false)
    }

    fun logout() {
        sharedPreferences.edit().clear().apply()
    }

    fun saveCart(cartIds: List<Int>) {
        val cartString = cartIds.joinToString(",")
        sharedPreferences.edit().putString("cart_items", cartString).apply()
    }

    // Lee el texto y lo vuelve a convertir en una lista de números
    fun getCart(): List<Int> {
        val cartString = sharedPreferences.getString("cart_items", "") ?: ""
        if (cartString.isEmpty()) return emptyList()
        // Separa por comas y convierte a Enteros
        return cartString.split(",").mapNotNull { it.toIntOrNull() }
    }
}