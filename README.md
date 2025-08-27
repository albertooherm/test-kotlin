# Prueba Tecnica Kotlin

Proyecto de conceptos basicos del lenguaje Kotlin.

### 1. Null-Safety
Uso de los tres operadores principales:
- `?.` (Safe Call): Solo ejecuta si no es null
- `?:` (Elvis): Valor por defecto si es null  
- `!!` (Non-null Assertion): Confirma que no es null

### 2. Clase Usuario
Cree una clase con las propiedades requeridas:
- `nombre`: String (no nullable)
- `edad`: Int (no nullable)
- `telefono`: String? (nullable)

### 3. Funcion de Extension
Agregue funciones a tipos existentes:
- `String.formatearTitulo()`: Convierte texto a titulo
- `Int.esPar()`: Verifica si es par

### 4. Manejo de Listas
Desarrolle funciones para:
- Detectar numeros repetidos
- Eliminar duplicados

## Como ejecutar

### Prerrequisitos
- Java 11 o superior o LTS version.

### Pasos
1. Clonar el proyecto
2. Abrir terminal
3. Ejecutar:

```bash
./gradlew run
```

## Conceptos principales

### Null-Safety
Kotlin distingue entre valores que pueden ser null y los que no:

```kotlin
val nombre: String = "Roberto"        // No puede ser null
val telefono: String? = null       // Puede ser null
```

### Data Class
Genera automaticamente equals, toString, copy, etc:

```kotlin
data class Usuario(
    val nombre: String,
    val edad: Int,
    val telefono: String?
)
```

### Funciones de Extension
Agregan funcionalidad a tipos existentes:

```kotlin
fun String.formatearTitulo(): String =
    lowercase().replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() }

// Ejemplo:
"texto de ejemplo".formatearTitulo() // Retorna "Texto de ejemplo"
```

## Resultado

Al ejecutar se lograra ver:
- Creacion de usuarios con y sin telefono
- Funciones de extension
- Manejo de listas con duplicados
- Uso completo de null-safety

## Ejemplo de codigo Main.kt
https://pl.kotl.in/VCMqrQFCP?readOnly=true&theme=darcula