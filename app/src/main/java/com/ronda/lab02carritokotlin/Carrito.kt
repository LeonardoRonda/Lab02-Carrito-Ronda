package com.ronda.lab02carritokotlin

import java.security.KeyStore

data class Producto(
    val nombre: String,
    val precio: Double,
    val cantidad: Int
)
fun main() {

    println("Escribe el nombre del cliente")
    val nombreCliente = readln()
    val carrito = mutableListOf<Producto>()

    var opcion: Int

    do {
        println("1. Agregar producto")
        println("2. Imprimir boleta")
        println("3. Salir")
        print("Selecciona una opción: ")
        opcion = readln().toIntOrNull() ?: 0
        if (opcion == 1) {
            println("Ingresa el nombre del producto: ")
            val nombreP = readln()
            println("Ingresa el precio: ")
            val precioP = readln().toDouble()
            println("Ingresa la cantidad: ")
            val cantidadP = readln().toInt()
            carrito.add(Producto(nombreP, precioP, cantidadP))
        } else {
            println("=========================================")
            println(" CARRITO DE COMPRAS - TIENDA TECSUP ")
            println("=========================================")

            println("Cliente: $nombreCliente")
            println()

            val sub = calcularSubtotal(carrito)
            val i = calcularIGV(sub)
            val total = calcularTotal(sub,i)


            mostrarDetalle( carrito)
            println(String.format("%-20s %d", "Cantidad de productos:", carrito.size))
            println(String.format("%-20s S/ %8.2f", "Subtotal:", sub))
            println(String.format("%-20s S/ %8.2f", "IGV:", i))
            println(String.format("%-20s S/ %8.2f", "TOTAL A PAGAR:", total))
            println("=========================================")

            val masCaro = carrito.maxByOrNull { it.precio }
            if (masCaro != null) {
                println("Producto mas caro: ${masCaro.nombre} " +
                        String.format("(S/ %.2f)", masCaro.precio))
            }

            val dsct = calcularDescuento(total)
            val totalDsct = total - dsct
            println(String.format("%-20s S/ %8.2f", "Descuento:", dsct))
            println(String.format("%-20s S/ %8.2f", "TOTAL CON DESCUENTO:", totalDsct))


        }
    } while (opcion != 3) // Se repite hasta que el usuario marque 3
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

fun mostrarDetalle(productos: List<Producto>) {
    println("--------- DETALLE DEL CARRITO ---------")
    var a = 1
    for (p in productos) {
        val importe = p.precio * p.cantidad
        println(String.format("%d. %-20s x%d S/ %8.2f", a, p.nombre, p.cantidad, importe))
        a++
    }
    println("---------------------------------------")
}
fun calcularDescuento(total: Double): Double {
    return when {
        total > 5000 -> total * 0.10
        total > 3000 -> total * 0.05
        else -> 0.0
    }
}
