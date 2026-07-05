package figueroa.rene.login

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.tooling.preview.Preview
import figueroa.rene.login.ui.theme.LoginTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.TextButton
import androidx.compose.ui.graphics.Color

import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import figueroa.rene.login.ui.theme.LoginTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Instanciamos el nuevo DataStoreManager
        val dataStoreManager = DataStoreManager(this)
        enableEdgeToEdge()

        setContent {
            LoginTheme {
                // Creamos un alcance de corrutina para poder ejecutar las funciones de guardado
                val scope = rememberCoroutineScope()

                // Recolectamos los flujos de DataStore como Estados de Compose
                val isLoggedInState by dataStoreManager.isLoggedIn.collectAsState(initial = false)
                val savedCartIds by dataStoreManager.cartItems.collectAsState(initial = emptyList())

                // Estado de la pantalla actual
                var screenState by remember { mutableStateOf("LOGIN") }

                // Cada vez que cambie el estado de loggeo en el DataStore, actualizamos la pantalla
                LaunchedEffect(isLoggedInState) {
                    screenState = if (isLoggedInState) "CATALOGO" else "LOGIN"
                }

                // Lista mutable para el carrito en la UI
                val cartIds = remember { mutableStateListOf<Int>() }

                // Sincronizamos la lista de la UI con lo que venga del DataStore
                LaunchedEffect(savedCartIds) {
                    cartIds.clear()
                    cartIds.addAll(savedCartIds)
                }

                // Mapeamos los IDs a objetos Producto reales
                val cartProducts = cartIds.mapNotNull { Inventario.buscarPorId(it) }

                // Función para agregar al carrito usando Corrutinas
                val agregarAlCarrito: (Producto) -> Unit = { producto ->
                    cartIds.add(producto.id)
                    scope.launch {
                        dataStoreManager.saveCart(cartIds)
                    }
                }

                var selectedProductId by remember { mutableStateOf(0) }

                when (screenState) {
                    "LOGIN" -> {
                        LoginPantalla (onLoginClick = {
                            scope.launch {
                                dataStoreManager.saveLoginStatus(true)
                            }
                        })
                    }
                    "CATALOGO" -> {
                        Column(modifier = Modifier.fillMaxSize()) {
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(8.dp),
                                horizontalArrangement = Arrangement.End
                            ) {
                                TextButton(onClick = {
                                    scope.launch {
                                        dataStoreManager.logout()
                                    }
                                }) {
                                    Text("Cerrar Sesión")
                                }
                            }
                            CatalogoScreen(
                                onNavigateToCart = { screenState = "CARRITO" },
                                onNavigateToDetail = { id ->
                                    selectedProductId = id
                                    screenState = "DETALLE"
                                },
                                onAddToCart = agregarAlCarrito
                            )
                        }
                    }
                    "DETALLE" -> {
                        DetalleProductoScreen(
                            productoId = selectedProductId,
                            onBackClick = { screenState = "CATALOGO" },
                            onAddToCart = agregarAlCarrito
                        )
                    }
                    "CARRITO" -> {
                        CarritoScreen(
                            carrito = cartProducts,
                            onBackClick = { screenState = "CATALOGO" }
                        )
                    }
                }
            }
        }
    }
}

