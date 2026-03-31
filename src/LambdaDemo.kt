// Kotlin Lambda Expression Demo

fun main() {

    // ===== BASIC LAMBDA =====
    println("BASIC LAMBDA")

    val add = { a: Int, b: Int -> a + b }
    println("Addition: ${add(10, 5)}")


    // ===== LAMBDA WITH SINGLE PARAM =====
    println("\nSINGLE PARAM")

    val square: (Int) -> Int = { x -> x * x }
    println("Square: ${square(4)}")


    // ===== IT KEYWORD =====
    println("\nIT KEYWORD")

    val double: (Int) -> Int = { it * 2 }
    println("Double: ${double(5)}")


    // ===== PASS LAMBDA TO FUNCTION =====
    println("\nPASS LAMBDA")

    val result = operate(10, 5) { a, b -> a - b }
    println("Subtraction: $result")


    // ===== RETURN LAMBDA =====
    println("\nRETURN LAMBDA")

    val multiply = getOperation()
    println("Multiply: ${multiply(3, 4)}")


    // ===== COLLECTION USAGE =====
    println("\nCOLLECTION USAGE")

    val list = listOf(1, 2, 3, 4)

    val doubledList = list.map { it * 2 }
    println("Doubled List: $doubledList")

    val evenList = list.filter { it % 2 == 0 }
    println("Even List: $evenList")
}


// 🔹 Function taking lambda
fun operate(a: Int, b: Int, operation: (Int, Int) -> Int): Int {
    return operation(a, b)
}


// 🔹 Function returning lambda
fun getOperation(): (Int, Int) -> Int {
    return { x, y -> x * y }
}