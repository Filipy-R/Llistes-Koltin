package Exercicis

import Utiles.*
fun exercici2() {

    val numeros = mutableListOf<Double>()
    var opcion: Int

    do {
        println(GREEN_BRIGHT +"""
            --- MENÚ NÚMEROS ---"  
      1. Añadir número
      2. Eliminar número
      3. Mostrar números
      4. Estadísticas
      5. Mostrar números pares
      6. Mostrar lista ordenada
      0. Salir
        """ + RESET.trimIndent())


        opcion = readInt(
            "Elige una opción:",
            "Opción incorrecta",
            "Hay estar entre 0 y 6",
            0,
            6
        )

        when (opcion) {

            1 -> {
                val num = readFloat(
                    "Introduce un número decimal:",
                    "Número incorrecto"
                )
                numeros.add(num.toDouble())
            }

            2 -> {
                if (numeros.isEmpty()) {
                    println("La lista está vacía")
                } else {
                    val num = readFloat(
                        "Número a eliminar:",
                        "Número incorrecto"
                    )
                    if (numeros.remove(num.toDouble())) {
                        println("Número eliminado")
                    } else {
                        println("El número no existe")
                    }
                }
            }

            3 -> {
                if (numeros.isEmpty()) {
                    println("No hay números")
                } else {
                    println("Números:")
                    for (n in numeros) {
                        println(n)
                    }
                }
            }

            4 -> {
                if (numeros.isNotEmpty()) {
                    val suma = numeros.sum()
                    val max = numeros.maxOrNull()
                    val min = numeros.minOrNull()
                    val media = suma / numeros.size //Or average()

                    println("Suma: $suma")
                    println("Máximo: $max")
                    println("Mínimo: $min")
                    println("Media: $media")
                } else {
                    println("Lista vacía")
                }
            }

            5 -> {
                println("Números pares:")
                for (n in numeros) {
                    if (n % 2 == 0.0) {
                        println(n)
                    }
                }
            }


            6 -> {
                val ordenada = numeros.sorted()
                println("Lista ordenada:")
                for (n in ordenada) {
                    println(n)
                }
            }
        }

    } while (opcion != 0)
}




