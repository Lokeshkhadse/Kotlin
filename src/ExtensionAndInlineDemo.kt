// Kotlin Extension Function + Inline Function Demo

// 🔹 Extension Function
fun String.greet() {
    println("Hello $this")
}

// 🔹 Another Extension Function
fun Int.square(): Int {
    return this * this
}

// 🔹 Inline Function
inline fun executeTask(task: () -> Unit) {
    println("Task Started")
    task()
    println("Task Completed")
}

fun main() {

    println("===== EXTENSION FUNCTION =====")

    val name = "Loki"
    name.greet()   // looks like String's own function

    val num = 5
    println("Square: ${num.square()}")


    println("\n===== INLINE FUNCTION =====")

    executeTask {
        println("Doing some work...")
    }
}