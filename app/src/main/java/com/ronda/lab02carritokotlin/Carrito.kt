package com.ronda.lab02carritokotlin

data class Producto(
    val nombre: String,
    val precio: Double,
    val cantidad: Int
)
fun main() {
    println("=========================================")
    println(" CARRITO DE COMPRAS - TIENDA TECSUP ")
    println("=========================================")

    val nombreCliente = "Leonardo Ronda"
    val carrito = mutableListOf<Producto>()
    println("Cliente: $nombreCliente")
    println()

    carrito.add(Producto("Macbook air", 4500.0, 1))
    carrito.add(Producto("Samsung S25", 4390.0, 2))
    carrito.add(Producto("Ipad mini", 2500.0, 1))
    carrito.add(Producto("Bateria portatil Ugreen 50 000 mA", 345.5, 2))

    for (producto in carrito) {
        println("Producto agregado: ${producto.nombre}")
        println("Precio: S/${producto.precio}  Cant: ${producto.cantidad}")
    }

    val sub = calcularSubtotal(carrito)
    val i = calcularIGV(sub)
    val total = calcularTotal(sub,i)

    println("=========================================")
    println("Subtotal: S/ $sub")
    println("IGV (18%). S/ $i")
    println("TOTAL : S/ $total")
    println("=========================================")

}
fun calcularSubtotal(productos: List<Producto>): Double {
    var subtotal = 0.0
    for (p in productos) {
        subtotal += p.precio * p.cantidad
    }
    return subtotal
}
fun calcularIGV(subtotal: Double): Double {
    val igv = subtotal * 0.18
    return igv
}
fun calcularTotal(subtotal: Double, igv: Double): Double {
    return subtotal + igv
}
