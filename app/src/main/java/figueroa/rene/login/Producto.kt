package figueroa.rene.login

data class Producto(
    val id: Int,
    val nombre: String,
    val precio: Double,
    val imagen: Int, // Usamos Int para usar imágenes de los recursos de Android (R.drawable)
    val descripcion: String
)

object Inventario {
    val listaProductos = listOf(
        Producto(1, "Laptop Gamer", 15999.99, android.R.drawable.ic_menu_compass, "Laptop con procesador de última generación y tarjeta gráfica dedicada."),
        Producto(2, "Mouse Inalámbrico", 599.50, android.R.drawable.ic_menu_agenda, "Mouse ergonómico con sensor óptico de alta precisión."),
        Producto(3, "Teclado Mecánico RGB", 1249.00, android.R.drawable.ic_menu_manage, "Teclado con switches mecánicos ideal para escritura y juego."),
        Producto(4, "Audífonos Gamer", 899.00, android.R.drawable.ic_menu_call, "Audífonos con sonido envolvente y micrófono con cancelación de ruido.")
    )

    fun filtrarPorNombre(busqueda: String): List<Producto> {
        if (busqueda.isBlank()) {
            return listaProductos
        }
        return listaProductos.filter { it.nombre.contains(busqueda, ignoreCase = true) }
    }

    fun buscarPorId(idBuscar: Int): Producto? {
        return listaProductos.find { it.id == idBuscar }
    }
}