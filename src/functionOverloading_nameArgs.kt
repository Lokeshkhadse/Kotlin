fun main() {

    // =========================
    // Function Overloading Calls
    // =========================
    println("Overloading:")

    println(add(2, 3))          // calls 2-parameter function
    println(add(2, 3, 4))       // calls 3-parameter function
    println(add(2.5, 3.5))      // calls double version

    println("----------------------")

    // =========================
    // Named Arguments
    // =========================
    println("Named Arguments:")

    display(name = "Lokesh", age = 25)
    display(age = 30, name = "Rahul")  // order changed

    println("----------------------")

    // =========================
    // Default + Named (Best Practice)
    // =========================
    displayInfo(name = "Amit")
    displayInfo(age = 40)
    displayInfo()
}


// =========================
// Function Overloading
// =========================
fun add(a: Int, b: Int): Int {
    return a + b
}

fun add(a: Int, b: Int, c: Int): Int {
    return a + b + c
}

fun add(a: Double, b: Double): Double {
    return a + b
}


// =========================
// Named Arguments Function
// =========================
fun display(name: String, age: Int) {
    println("Name: $name, Age: $age")
}


// =========================
// Default + Named Arguments
// =========================
fun displayInfo(name: String = "User", age: Int = 18) {
    println("Name: $name, Age: $age")
}