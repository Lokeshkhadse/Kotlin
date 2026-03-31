//// Kotlin Null Safety Demo
//
//fun main() {
//
//    // 🔹 Nullable variable
//    var name: String? = "Loki"
//
//    // ===== SAFE CALL (?.) =====
//    println("SAFE CALL")
//    println("Length: ${name?.length}")   // Safe access  //4
//
//    name = null
//    println("Length when null: ${name?.length}") // null, no crash   //null
//
//
//    // ===== ELVIS OPERATOR (?:) =====
//    println("\nELVIS OPERATOR")
//    val length = name?.length ?: 0
//    println("Length using Elvis: $length") // default value 0
//
//
//    // ===== NOT-NULL ASSERTION (!!) =====
//    println("\nNOT-NULL ASSERTION")
//
//    var city: String? = "Hyderabad"
//    println("City length: ${city!!.length}") // works   //9
//
//    city = null
//
//    // ⚠️ This will crash (NullPointerException)
//    try {
//        println(city!!.length)
//    } catch (e: Exception) {
//        println("Exception: ${e.message}")  //null
//    }
//}