
class Comparador{
    var numero1: Int = 0
    var numero2: Int = 0

    fun comparar(): String{
        return when{
            numero1 > numero2 -> "${numero1} es mayor"
            numero1 < numero2 -> "${numero1} es mayor"
            numero1 == numero2 -> "Son iguales"
            else -> "Error"
        }
    }
}

fun main() {
    val comp = Comparador()
    comp.numero1 = 10
    comp.numero2 = 10
    println(comp.comparar())
}
