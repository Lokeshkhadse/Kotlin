fun main() {

    val obj: Any = "Lokesh"

    if (obj is String) {
        // No need to cast manually
        println(obj.length)   // Smart cast
    }
}