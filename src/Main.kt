fun main(){
    val opcionError: String = "La opcion no es valida, intente de nuevo"
    val mensajeOperacion: String = "Bienvenido\n¿Que operacion desear hacer?\n1)Sumar\n2)Restar\n3)Multiplicar\n4)Dividir"
    val mensajeNum: String = "Ingrese el numero"
    var repetirMenu: Boolean = true
    do {
        println(mensajeOperacion)
        val opcion = readln().trim()
        val opcionFinal = opcion.toIntOrNull()
        if(opcionFinal == null || opcionFinal <1 || opcionFinal >4){
            println(opcionError)
            continue
        }

        println(mensajeNum)
        val num1 = readln().trim()
        val num1Final = num1.toIntOrNull()

        if(num1Final == null){
            println(opcionError)
            return
        }

        println(mensajeNum)
        val num2 = readln().trim()
        val num2Final = num2.toIntOrNull()

        if(num2Final == null){
            println(opcionError)
            return
        }

        val resultado = when(opcionFinal){
            1 -> sumar(num1Final, num2Final).toString()
            2 -> restar(num1Final, num2Final).toString()
            3 -> multiplicar(num1Final, num2Final).toString()
            4 -> dividir(num1Final, num2Final).toString()
            else -> opcionError
        }

        println("El resultado es: $resultado")

        while(true){
            println("¿Desea continuar con otra operacion?y/n")
            when(readln().trim().lowercase()){
                "y" -> break
                "n" -> {repetirMenu = false; break}
                else -> println("Respuesta no valida, intente de nuevo")
            }
        }
    }while (repetirMenu)
}

fun sumar(num1: Int, num2: Int): Int{
    return num1 + num2
}

fun restar(num1: Int, num2: Int): Int{
    return num1 - num2
}

fun multiplicar(num1: Int, num2: Int): Int{
    return num1 * num2
}

fun dividir(num1: Int, num2: Int): String {
    if(num2 == 0) return "Error: no se puede dividir entre cero"
    return (num1.toDouble() / num2.toDouble()).toString()
}