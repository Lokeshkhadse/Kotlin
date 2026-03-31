fun main() {

    val obj: Any = "Hello Kotlin"

    if (obj is String) {
        println("It is a String")
    } else {
        println("Not a String")
    }
}