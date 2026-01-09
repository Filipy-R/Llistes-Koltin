package Exercicis

import Class.Paquet
import Utiles.*

fun exercici3() {

    val paquetes =  mutableListOf(
        Paquet(1, "Marc Rovira", "Carrer Major 10, BCN", "2023-10-01", "2023-10-03", false),
        Paquet(2, "Laia Sanz", "Av. Diagonal 450, BCN", "2023-10-05", null, true),
        Paquet(3, "Jordi Mas", "Placa Catalunya 5, GIRONA", "2023-10-06", "2023-10-08", false),
        Paquet(4, "Anna Pou", "Carrer Nou 12, TGN", "2023-10-10", null, true),
        Paquet(5, "Pau Gasol", "Via Augusta 22, BCN", "2023-10-12", null, false)
    )
    var opcion: Int

    do {
        println(
            BLUE_BRIGHT + """
            --- MENÚ AMAZON ---
       1. Añadir paquete
       2. Mostrar todos los paquetes
       3. Marcar paquete como entregado
       4. Mostrar paquetes pendientes
       5. Mostrar paquetes delicados pendientes
       6. Contar entregados y pendientes
       7. Más opciones (Ex 4)
       0. Salir
        """ + RESET.trimIndent()
        )


        opcion = readInt(
            "Elige una opción:", "Opción incorrecta", "Hay estar entre 0 y 6", 0, 7
        )

        when (opcion) {

            1 -> {
                val id = readInt("ID del paquete:", "ID incorrecto")
                val direccion = readWord("Dirección de entrega:", "Error")
                val fechaCompra = readWord("Fecha de compra:", "Error")
                val destinatari = readWord("Destinatario:", "Error")
                val delicado = readInt("¿Es delicado?(1=Sí, 0=No)", "Error", "Hay de ser 0 o 1", 0, 1) == 1

                        // Crear una copia de la Mutable es mejor que hacer el cambio directamente
                paquetes.add(
                    Paquet(
                        id, destinatari, direccion, fechaCompra, null, delicado
                    )
                )
            }

            2 -> {
                for (p in paquetes) {
                    println(p)
                }
            }

            3 -> {
                // No volver a cambiar la data de entrega.
                val id = readInt("ID del paquete entregado:", "Error")

                /**
                 * Ejemplo 2
                 */
                var paquete: Paquet? = null //Hago referencia a mi class Paquet que puede ser nullable y la inicio como null.
                for (p in paquetes) {
                    if (p.id == id) {
                        paquete = p
                    }
                }

                if (paquete != null) {
                    paquete.dataEntrega = readWord("Fecha de entrega:", "Error")
                    println("Paquete marcado como entregado!")
                } else {
                    println("Paquete no encontrado!")
                }
            }

            4 -> {
                println("Paquetes pendientes:")
                for (p in paquetes) {
                    if (p.dataEntrega == null) {
                        println(p)
                    }
                }
            }

            5 -> {
                println("Paquetes delicados pendientes:")
                for (p in paquetes) {
                    if (p.esDelicado && p.dataEntrega == null) {
                        println(p)
                    }else{
                        println("No hay paquetes delicados pendientes")
                    }
                }

            }

            6 -> {
                var entregados = 0
                var pendientes = 0

                for (p in paquetes) {
                    if (p.dataEntrega == null) {
                        pendientes++
                    } else {
                        entregados++
                    }
                }

                println("Entregados: $entregados")
                println("Pendientes: $pendientes")
            }
            7 -> {
                var opcion: Int
                do {
                    println(
                        BLUE_BRIGHT + """
                  --- MENÚ AMAZON ---
       1. Buscar paquetes (Nombre destinatario)
       2. Mostrar todos los paquetes entregados.
       3. Mostrar todos los paquetes delicados.
       4. Mostrar el número de paquetes entregados y pendentes.
       0. Salir
        """ + RESET.trimIndent()
                    )
                    opcion = readInt(
                        "Elige una opción:", "Opción incorrecta", "Hay estar entre 0 y 6", 0, 4
                    )

                    when(opcion){
                        1 -> {
                            val destinatario = readWord("Destinatario del paquete entregado:", "Error")
                            var paquete: Paquet? = null //Hago referencia a mi class Paquet que puede ser nullable y la inicio como null.
                            for (p in paquetes) {
                                if (p.destinatari == destinatario) {
                                    paquete = p
                                    println("Paquetes del destinatario: $destinatario")
                                    val paquetDestinatario = paquetes.find { it.destinatari == destinatario }
                                    if (paquetDestinatario != null) {
                                        for (p in paquetes) {
                                            if (p.destinatari == destinatario) {
                                                println(p)
                                            }
                                        }
                                    }
                                }else {
                                    println("No hay paquete con el destinatario: $destinatario entregado")
                                }
                            }

                        }

                        2 -> {
                            println("Paquetes entregados:")
                            for (p in paquetes) {
                                if (p.dataEntrega != null) {
                                    println(p)
                                } else {
                                    println("No hay paquetes entregados!")
                                }
                            }
                        }

                        3 -> {
                            println("Paquetes delicados:")
                            for (p in paquetes) {
                                if (p.esDelicado) {
                                    println(p)
                                }else{
                                    println("No hay paquetes delicados!")
                                }
                            }

                        }

                        4 -> {
                            var entregados = 0
                            var pendientes = 0

                            for (p in paquetes) {
                                if (p.dataEntrega == null) {
                                    pendientes++
                                } else {
                                    entregados++
                                }
                            }

                            println("Entregados: $entregados")
                            println("Pendientes: $pendientes")
                        }
                    }
                }while (opcion != 0)
            }
        }

    } while (opcion != 0)
}





