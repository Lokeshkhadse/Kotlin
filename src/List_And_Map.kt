// Kotlin List & Map Demo (Mutable & Immutable)

fun main() {

    // ===== LIST =====

    // 🔹 Immutable List (cannot modify)
    val list = listOf("A", "B", "C")
    println("Immutable List: $list")
    println("First: ${list.first()}")
    println("Contains B: ${list.contains("B")}")

    // 🔹 Mutable List (can modify)
    val mutableList = mutableListOf("X", "Y")
    mutableList.add("Z")
    mutableList.remove("X")
    mutableList[0] = "Changed"

    println("\nMutable List: $mutableList")


    // ===== MAP =====

    // 🔹 Immutable Map
    val map = mapOf(1 to "One", 2 to "Two")
    println("\nImmutable Map: $map")
    println("Value for key 1: ${map[1]}")
    println("Keys: ${map.keys}")
    println("Values: ${map.values}")

    // 🔹 Mutable Map
    val mutableMap = mutableMapOf<Int, String>()
    mutableMap[1] = "One"
    mutableMap[2] = "Two"

    mutableMap.put(3, "Three")
    mutableMap.remove(2)

    println("\nMutable Map: $mutableMap")


    // ===== LOOPING =====

    println("\nLoop List:")
    for (item in list) {
        print("$item ")
    }

    println("\n\nLoop Map:")
    for ((key, value) in mutableMap) {
        println("$key -> $value")
    }
}