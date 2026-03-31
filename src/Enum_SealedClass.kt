

//(Fixed set of constants)
enum class Status(var num:Int) {
    SUCCESS(1),
    ERROR(2),
    LOADING(3);

    fun display(){
        println("$num");
    }
}


// 🔹 SEALED CLASS (Restricted class hierarchy)
sealed class Result {

    data class Success(val data: String) : Result()

    data class Error(val message: String) : Result()

    object Loading : Result()
}


fun main() {

    // ===== ENUM CLASS =====
    val status = Status.SUCCESS
    status.display()

    println("ENUM CLASS")
    when (status) {
        Status.SUCCESS -> println("Operation Successful")
        Status.ERROR -> println("Something went wrong")
        Status.LOADING -> println("Please wait...")
    }


    // ===== SEALED CLASS =====
    println("\nSEALED CLASS")

    val result: Result = Result.Success("Data loaded")

    when (result) {
        is Result.Success -> println("Success: ${result.data}")
        is Result.Error -> println("Error: ${result.message}")
        Result.Loading -> println("Loading...")
    }
}