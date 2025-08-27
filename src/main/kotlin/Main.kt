// Clase de Usuario con las propiedades requeridas
data class Usuario(
    val nombre: String,
    val edad: Int,
    val telefono: String?
) {
    // Funcion para mostrar informacion del usuario
    fun mostrarInfo(): String {
        return "Usuario: $nombre, Edad: $edad, telefono: ${telefono ?: "No disponible"}"
    }
}

// Convierte texto a formato titulo
fun String.formatearTitulo(): String =
    lowercase().replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() }

// Verifica si un numero es par
fun Int.esPar(): Boolean {
    return this % 2 == 0
}

// Funcion que detecta numeros repetidos en una lista
// Retorna lista con numeros que aparecen mas de una vez
fun detectarNumerosRepetidos(numeros: List<Int>): List<Int> {
    val contador = mutableMapOf<Int, Int>()
    
    // Contar cuantas veces aparece cada numero
    for (numero in numeros) {
        contador[numero] = contador.getOrDefault(numero, 0) + 1
    }
    
    // Filtrar solo los que aparecen mas de una vez
    return contador.filter { it.value > 1 }.keys.toList()
}

// Funcion que devuelve lista sin elementos duplicados
// Mantiene el orden original
fun eliminarDuplicados(numeros: List<Int>): List<Int> {
    return numeros.distinct()
}

// Funcion que demuestra null-safety
// Muestra los tres operadores principales
fun demostrarNullSafety() {
    println("Uso de null-safety:")
    
    // Variable nullable
    var telefono1: String? = "8110037584"
    
    // Operador de llamada segura (?.)
    val longitud1: Int? = telefono1?.length
    println("?. = telefono1?.length = $longitud1")

    // Operador Elvis (?:)
    val telefonoSeguro = telefono1 ?: "No disponible"
    println("?: = telefono1 ?: 'No disponible' = $telefonoSeguro")
    
    // Operador de aserción no nula (!!)
    try {
        val telefonoConfirmado = telefono1!!
        println("!! = telefono1!! = $telefonoConfirmado")
    } catch (e: NullPointerException) {
        println("Error: El telefono es null")
    }
    
    // Hacer el telefono en null para ver diferencias
    var telefono2: String? = null

    // Llamada segura con null, devuelve null en vez de romperse
    val longitud2: Int? = telefono2?.length
    println("?. = telefono2?.length = $longitud2")   // imprime null

    // Elvis con null, cae al valor por defecto
    println("?: = telefono2 ?: 'No disponible' = ${telefono2 ?: "No disponible"}")

    // !! con null, excepcion se captura y se muestra
    try {
        val telefonoConfirmado2 = telefono2!!
        println("!! = telefono2!! = $telefonoConfirmado2")
    } catch (e: NullPointerException) {
        println("Error: El telefono es null")
    }
}

// Funcion principal
fun main() {
    // Crear usuarios y demostrar la clase
    println("Creando usuarios:")
    val usuario1 = Usuario("alberto", 25, "8110036582")
    val usuario2 = Usuario("sofia", 30, null) // telefono null
    
    println(usuario1.mostrarInfo())
    println(usuario2.mostrarInfo())
    
    // Demostracion de funciones de extension
    println("Funciones de extension:")
    val texto = "texto de ejemplo"
    println("Texto original: '$texto'")
    println("Texto formateado: '${texto.formatearTitulo()}'")
    
    val numero = 10
    println("¿El numero $numero es par?: ${numero.esPar()}")
    
    // Demostracion de manejo de listas numericas
    println("Manejo de listas numericas:")
    val listaNumeros = listOf(1, 2, 3, 2, 4, 5, 3, 6, 7, 1)
    println("Lista original: $listaNumeros")
    
    val repetidos = detectarNumerosRepetidos(listaNumeros)
    println("Numeros repetidos: $repetidos")
    
    val sinDuplicados = eliminarDuplicados(listaNumeros)
    println("Lista sin duplicados: $sinDuplicados")
    
    // Demostracion de null-safety
    demostrarNullSafety()
}
