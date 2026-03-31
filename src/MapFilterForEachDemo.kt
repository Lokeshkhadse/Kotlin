// Kotlin map, filter, forEach Demo

fun main() {

    val numbers = listOf(1, 2, 3, 4, 5)

    // ===== WITHOUT LAMBDA (SEPARATE FUNCTIONS) =====
    println("WITHOUT LAMBDA")

    // map
    fun double(x: Int): Int {
        return x * 2
    }
    val mappedList = numbers.map(::double)
    println("Map: $mappedList")

    // filter
    fun isEven(x: Int): Boolean {
        return x % 2 == 0
    }
    val filteredList = numbers.filter(::isEven)
    println("Filter: $filteredList")

    // forEach
    fun printItem(x: Int) {
        println("Item: $x")
    }
    numbers.forEach(::printItem)


    // ===== USING LAMBDA =====
    println("\nUSING LAMBDA")

    // map
    val mapLambda = numbers.map { it * 2 }
    println("Map: $mapLambda")

    // filter
    val filterLambda = numbers.filter { it % 2 == 0 }
    println("Filter: $filterLambda")

    // forEach
    numbers.forEach { println("Item: $it") }
}