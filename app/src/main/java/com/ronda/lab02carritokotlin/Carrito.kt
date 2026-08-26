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

}
