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
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import figueroa.rene.login.ui.theme.LoginTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.TextButton
import androidx.compose.ui.graphics.Color

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = PreferenceManager(this)
        enableEdgeToEdge()
        setContent {
            LoginTheme {
                var screenState by remember {
                    mutableStateOf(if (prefs.isLoggedIn()) "CATALOGO" else "LOGIN")
                }
                var selectedProductId by remember { mutableStateOf(0) }
                val cartIds = remember { mutableStateListOf<Int>().apply { addAll(prefs.getCart()) } }
                val cartProducts = cartIds.mapNotNull { Inventario.buscarPorId(it) }

                val agregarAlCarrito: (Producto) -> Unit = { producto ->
                    cartIds.add(producto.id)
                    prefs.saveCart(cartIds)
                }

                when (screenState) {
                    "LOGIN" -> {
                        LoginPantalla (onLoginClick = {
                            prefs.saveLoginStatus(true)
                            screenState = "CATALOGO"
                        })
                    }
                    "CATALOGO" -> {
                        Column(modifier = Modifier.fillMaxSize()) {
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(8.dp),
                                horizontalArrangement = Arrangement.End
                            ) {
                                TextButton(onClick = {
                                    prefs.logout()
                                    screenState = "LOGIN"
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

