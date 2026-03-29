fun main() {

    // =========================
    // 1. Simple Function Call
    // =========================
    greet()

    // =========================
    // 2. Function with Parameters & Return
    // =========================
    val sum = add1(10, 5)
    println("Sum: $sum")

    // =========================
    // 3. Single-line Function
    // =========================
    val mul = multiply(4, 3)
    println("Multiply: $mul")

    // =========================
    // 4. Default Argument
    // =========================
    greetUser("Lokesh")   // custom value
    greetUser()           // default value

    // =========================
    // 5. Multiple Default Arguments
    // =========================
    displayInfo1("Lokesh", 25)  // both values
    displayInfo1("Lokesh")      // age default
    displayInfo1()              // both default

    // =========================
    // 6. Named Arguments
    // =========================
    displayInfo1(age = 30)   // only age passed

}


// =========================
// Function Definitions
// =========================

// 1. Simple function
fun greet() {
    println("Hello, Kotlin!")
}

// 2. Function with parameters and return type
fun add1(a: Int, b: Int): Int {
    return a + b
}

// 3. Single-line function (type inferred)
fun multiply(a: Int, b: Int) = a * b

// 4. Default argument
fun greetUser(name: String = "Guest") {
    println("Hello, $name")
}

// 5 & 6. Multiple default + named arguments
fun displayInfo1(name: String = "User", age: Int = 18) {
    println("Name: $name, Age: $age")
}