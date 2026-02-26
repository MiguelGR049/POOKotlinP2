
class Propina{

    var consumo: Double = 0.0

    fun calcularPropina(): Double {
        return when {
            consumo > 1000.0 -> consumo * 0.15
            consumo in 500.0..999.0 -> consumo * 0.1
            consumo < 500.0 -> consumo * 0.05
            else -> 0.0
        }
    }

    fun totalConPropina(): Double {
        return consumo + calcularPropina()
    }
}


fun main() {
    val cuenta = Propina()
    cuenta.consumo = 800.0
    println(cuenta.calcularPropina())   // 80.0
    println(cuenta.totalConPropina())   // 880.0
}
