fun main() {

    var i = 13
    var j = 2

    // =========================
    // 1. Arithmetic Operators
    // =========================
    println("Arithmetic Operators:")
    println("i + j = ${i + j}")     // Addition
    println("i - j = ${i - j}")     // Subtraction
    println("i * j = ${i * j}")     // Multiplication
    println("i / j = ${i / j}")     // Integer Division
    println("i % j = ${i % j}")     // Modulus

    // Float Division
    println("i / j (float) = ${i.toFloat() / j}")

    println("------------------------")

    // =========================
    // 2. Relational Operators
    // =========================
    println("Relational Operators:")
    println("i > j = ${i > j}")
    println("i < j = ${i < j}")
    println("i >= j = ${i >= j}")
    println("i <= j = ${i <= j}")
    println("i == j = ${i == j}")
    println("i != j = ${i != j}")

    println("------------------------")

    // =========================
    // 3. Increment / Decrement
    // =========================
    var x = 5

    println("Increment / Decrement:")

    // Post Increment
    println("x++ = ${x++}")  // prints 5, then x becomes 6
    println("After x++ = $x") // 6

    // Pre Increment
    println("++x = ${++x}")  // x becomes 7, prints 7

    // Post Decrement
    println("x-- = ${x--}")  // prints 7, then x becomes 6
    println("After x-- = $x") // 6

    // Pre Decrement
    println("--x = ${--x}")  // x becomes 5, prints 5
}