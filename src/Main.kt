import Exercicis.*
import Utiles.BLUE_BRIGHT
import Utiles.RESET
import Utiles.readInt

fun main() {
    var continuar: Boolean = true
    do {
        println(
            BLUE_BRIGHT +   """
                MENÚ
    0. Salir
    1. Números(Gestión de numeros)
    2. Amazon(Control de paquetes)
    3. ****
    """ + RESET .trimIndent()
        )

        when (readInt("Introduz una opción >", "Error, tipo incorrecto!!", "Error, valor no existente!!", 0, 3)) {
            0 -> {
                println("Saliendo...")
                continuar = false
            }
            1 -> exercici2()
            2 -> exercici3()
            3-> exercici5()
        }
    }while (continuar )


}