
class ValidadorEdad{

    var edad: Int = 0

    fun categoria(): String{
        return when{
            edad > 65 -> "Adulto mayor"
            edad in 18 .. 64 -> "Adulto"
            edad < 18 -> "Menor de edad"
            else -> "error"
        }
    }
}

fun main() {
    val persona = ValidadorEdad()
    persona.edad = 70
    println(persona.categoria())
}

