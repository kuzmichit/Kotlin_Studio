fun main() {
    val arr: MutableList<Int> = mutableListOf()
    for (i in 1..100) arr.add(i)
    val newArray = owen(arr)
//    for (i in newArray) println(i)

    val sortedList = sortByFirstLetter(nameList)
    for (str in sortedList) println(str)
    println(sortedList.size)
}


fun owen(arr: List<Int>): List<Int> {
    return arr.filter { it % 3 == 0 }
}

fun sortByFirstLetter(lista: List<String>): List<String> {
    val sortedList = lista.filter { it.first().toString() == it.first().uppercase() }
    return sortedList
}
val nameList: List<String> = listOf(
    "Luca",
    "borys",
    "Giulia",
    "Marco",
    "Anna",
    "Francesca",
    "Alessandro",
    "Sara",
    "Davide",
    "Elena",
    "Matteo",
    "bob"
)
