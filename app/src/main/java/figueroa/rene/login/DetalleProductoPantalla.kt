package figueroa.rene.login

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun DetalleProductoScreen(
    productoId: Int,
    onBackClick: () -> Unit,
    onAddToCart: (Producto) -> Unit
) {
    val producto = Inventario.buscarPorId(productoId)

    if (producto == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Producto no encontrado")
        }
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Start) {
            OutlinedButton(onClick = { onBackClick() }) {
                Text("Regresar")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Icon(
            painter = painterResource(id = producto.imagen),
            contentDescription = producto.nombre,
            modifier = Modifier.size(150.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(text = producto.nombre, style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = "$${producto.precio}", style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = producto.descripcion, style = MaterialTheme.typography.bodyLarge)

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = { onAddToCart(producto) },
            modifier = Modifier.fillMaxWidth().height(50.dp)
        ) {
            Text("Agregar al Carrito")
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 640)
@Composable
fun DetalleProductoScreenPreview() {
    MaterialTheme {
        // Le pasamos el ID 1 para que la vista previa use el primer producto de tu Inventario
        DetalleProductoScreen(productoId = 1, onBackClick = {}, onAddToCart = {})
    }
}