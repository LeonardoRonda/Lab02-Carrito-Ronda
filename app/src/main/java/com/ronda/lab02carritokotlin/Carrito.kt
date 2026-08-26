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
    }

}
