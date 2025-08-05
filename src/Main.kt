fun main() {
    show(sum(2,3))
    myMath(5, 6, ::sum)
}

fun sum (a : Int, b : Int) = a + b
fun show(msg: Any) {
    println(msg)
}

fun myMath(a: Int, b: Int, op : (Int, Int) -> Int)  {
    val area = op(a, b)
    println(area)
}

fun fn(a: Int, b: Int): Int{
    return a * b
}