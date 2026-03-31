// Kotlin Scope Functions: apply, let, with, run

data class User(var name: String, var age: Int)

fun main() {

    val user = User("Loki", 25)

    // ===== APPLY =====
    println("===== APPLY =====")
    val userApply = user.apply {
        name = "Thor"
        age = 30
        println("Inside apply -> name: $name, age: $age")
    }
    println("After apply: $userApply") // returns object


    // ===== LET =====
    println("\n===== LET =====")
    user.let {
        println("Inside let -> name: ${it.name}, age: ${it.age}")
    }


    // ===== WITH =====
    println("\n===== WITH =====")
    with(user) {
        println("Inside with -> name: $name, age: $age")
    }


    // ===== RUN =====
    println("\n===== RUN =====")
    val result = user.run {
        println("Inside run -> name: $name, age: $age")
        age + 5   // return value
    }
    println("Run result: $result")


    // ===== BONUS: LET FOR NULL SAFETY =====
    println("\n===== LET (NULL SAFETY) =====")
    val nullableName: String? = "Loki"

    nullableName?.let {
        println("Length of name: ${it.length}")
    }
}