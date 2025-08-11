fun main() {
    val x = CalcPotenza(3)
}

class Person(var name: String, var age: Int)
class Abase

class CalcPotenza(var potenza: Int, var base: Int = 2) {
    var result = 0
    var i: Int = 0

    fun pow(swap: Int = 0): Int {
        if(swap != 0) result = 0
        result = powRec(swap)

        return result
    }

    private fun powRec(exp: Int): Int {
        return if (exp == 0) 1
        else base * powRec(exp - 1)
    }

    fun cambiaBase(mBase: Int) {
        base = mBase
    }
    fun azzeraRisultato() {
        this.result = 0
    }
}