// Kotlin Data Classes | Equals & HashCode Method Demo

// 🔹 Normal Class (Without data keyword)
class PersonNormal(val name: String, val age: Int)

// 🔹 Data Class (Auto generates equals, hashCode, toString, copy)
data class Person(val name: String, val age: Int)

fun main() {

    println("===== NORMAL CLASS =====")
    val p1 = PersonNormal("Loki", 25)
    val p2 = PersonNormal("Loki", 25)

    println("p1 == p2 : ${p1 == p2}") // false (compares reference)
    println("p1 hashCode: ${p1.hashCode()}")
    println("p2 hashCode: ${p2.hashCode()}")
    println("p1 toString: $p1") // default (className@hash)


    println("\n===== DATA CLASS =====")
    val d1 = Person("Loki", 25)
    val d2 = Person("Loki", 25)

    // ✅ equals() method
    println("d1 == d2 : ${d1 == d2}") // true (compares values)

    // ✅ hashCode() method
    println("d1 hashCode: ${d1.hashCode()}")
    println("d2 hashCode: ${d2.hashCode()}")

    // ✅ toString() method
    println("d1 toString: $d1")

    // ✅ copy() method
    val d3 = d1.copy(age = 30)
    println("Copied Object d3: $d3")

    // ✅ Destructuring
    val (name, age) = d1
    println("Destructured -> name: $name, age: $age")
} 