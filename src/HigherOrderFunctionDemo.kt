// Kotlin Higher Order Functions & Function Types Demo

fun main() {

    // ===== FUNCTION TYPE =====
    println("FUNCTION TYPE")

    // Function type variable
    val add: (Int, Int) -> Int = { a, b -> a + b }

    val result = add(10, 5)
    println("Addition: $result")


    // ===== HIGHER ORDER FUNCTION =====
    println("\nHIGHER ORDER FUNCTION")

    val output = calculate(10, 5, add)
    println("Result from HOF: $output")


    // ===== LAMBDA DIRECT PASS =====
    println("\nLAMBDA DIRECT PASS")

    val multiplyResult = calculate(10, 5) { a, b -> a * b }
    println("Multiply: $multiplyResult")


    // ===== RETURNING FUNCTION =====
    println("\nFUNCTION RETURN")

    val operation = getOperation("add")
    println("Returned Function Result: ${operation(5, 3)}")
}


// 🔹 Higher Order Function (takes function as parameter)
fun calculate(a: Int, b: Int, operation: (Int, Int) -> Int): Int {
    return operation(a, b)
}


// 🔹 Function returning another function
fun getOperation(type: String): (Int, Int) -> Int {

    return when (type) {
        "add" -> { x, y -> x + y }
        "sub" -> { x, y -> x - y }
        else -> { _, _ -> 0 }
    }
}