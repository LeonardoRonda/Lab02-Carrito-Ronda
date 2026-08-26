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
