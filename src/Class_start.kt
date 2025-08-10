class Person(var name: String, var age: Int)
class Abase

class CalcPotenza(var potenza: Int, var base: Int = 2) {
    var result = 0

    fun pow() {
//        println(base * potenza)
        result = base * potenza
    }
    fun cambiaBase(mBase: Int) {
        base = mBase
    }
}