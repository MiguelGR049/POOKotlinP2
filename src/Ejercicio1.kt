
class Descuento {

    var monto: Double = 0.0

    fun calcularDescuento(): Double {
        return when {
            monto > 3000.0 -> monto * 0.2
            monto in 1000.0..2999.0 -> monto * 0.1
            else -> 0.0
        }
    }

    fun totalAPagar(): Double {
        return monto - calcularDescuento()
    }
}

fun main() {
    val compra = Descuento()
    compra.monto = 3200.0
    println(compra.calcularDescuento())
    println(compra.totalAPagar())       
}