/*
 * ### Archivo: Main.kt ###
 * Autor: Juan Camilo Agudelo (Jagudelo14)
 * Correo: camiloagu1401@gmail.com
 * Formación: Tecnólogo ADSO - SENA
 * Ficha: 3186662
 * Fecha: 2026-12-07
 * Descripción: Programa de ejemplo que suma el total de unas prendas
 */

// ### Modelo ###
data class Prenda(val nombre: String, val precio: Int)

// ### Lógica ###
fun calcularTotal(prendas: List<Prenda>): Int = prendas.sumOf { it.precio }

// ### Principal ###
fun main() {
    // datos de ejemplo
    val prendas = listOf(
        Prenda("Hoodie", 90000),
        Prenda("Camiseta", 45000),
    )

    prendas.forEach { println("${it.nombre}: $${it.precio}") }
    println("Total: $${calcularTotal(prendas)}")
}
