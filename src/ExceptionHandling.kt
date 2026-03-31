// Kotlin Try-Catch-Finally and Throw Demo

fun main() {

    println("===== TRY-CATCH =====")
    try {
        val a = 10
        val b = 0
        val result = a / b   // ❌ Exception (divide by zero)
        println("Result: $result")
    } catch (e: ArithmeticException) {
        println("Caught Exception: ${e.message}")
    }


    println("\n===== TRY-CATCH-FINALLY =====")
    try {
        val arr = arrayOf(1, 2, 3)
        println(arr[5])   // ❌ Exception (index out of bounds)
    } catch (e: Exception) {
        println("Caught Exception: ${e.message}")
    } finally {
        println("Finally block always executes ✅")
    }


    println("\n===== THROW KEYWORD =====")
    try {
        checkAge(15)   // ❌ Will throw custom exception
    } catch (e: Exception) {
        println("Custom Exception: ${e.message}")
    }
}


// 🔹 Function using throw
fun checkAge(age: Int) {
    if (age < 18) {
        throw IllegalArgumentException("Age must be 18 or above")
    } else {
        println("Eligible to vote ✅")
    }
}