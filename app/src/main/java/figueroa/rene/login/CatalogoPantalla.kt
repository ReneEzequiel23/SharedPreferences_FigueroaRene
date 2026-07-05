package figueroa.rene.login

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun CatalogoScreen(
    onNavigateToCart: () -> Unit,
    onNavigateToDetail: (Int) -> Unit,
    onAddToCart: (Producto) -> Unit
) {
    var searchText by remember { mutableStateOf("") }
    var productosMostrados by remember { mutableStateOf(Inventario.listaProductos) }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = searchText,
                onValueChange = { searchText = it },
                label = { Text("Buscar...") },
                modifier = Modifier.weight(1f)
            )

            Spacer(modifier = Modifier.width(8.dp))

            Button(onClick = {
                productosMostrados = Inventario.filtrarPorNombre(searchText)
            }) {
                Text("Buscar")
            }

            Spacer(modifier = Modifier.width(8.dp))

            Button(onClick = { onNavigateToCart() }, colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)) {
                Text("Carrito")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(productosMostrados) { producto ->
                ProductoItem(
                    producto = producto,
                    onItemClick = { onNavigateToDetail(producto.id) },
                    onAddToCart = { onAddToCart(producto) }
                )
            }
        }
    }
}

@Composable
fun ProductoItem(producto: Producto, onItemClick: () -> Unit, onAddToCart: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onItemClick() },
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(id = producto.imagen),
                contentDescription = producto.nombre,
                modifier = Modifier.size(64.dp)
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(text = producto.nombre, style = MaterialTheme.typography.titleMedium)
                Text(text = "$${producto.precio}", style = MaterialTheme.typography.bodyLarge)
            }

            Spacer(modifier = Modifier.width(8.dp))

            Button(onClick = { onAddToCart() }) {
                Text("Agregar")
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 640)
@Composable
fun CatalogoScreenPreview() {
    MaterialTheme {
        CatalogoScreen(onNavigateToCart = {}, onNavigateToDetail = {}, onAddToCart = {})
    }
}