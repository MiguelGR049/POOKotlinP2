
class Evaluador{
    var calificacion: Int = 0

    fun resultado(): String{
        return when(calificacion){
            10 -> "Excelente"
            9,8 -> "Bueno"
            7,6 -> "Suficiente"
            5,4,3,2,1,0 -> "Reprobado"
            else -> "Erro"
        }
    }
}

fun main() {
    val eval = Evaluador()
    eval.calificacion = 8
    println(eval.resultado()) // Bueno
}
