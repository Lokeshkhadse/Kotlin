fun main() {

    // Create array
    val arr = arrayOf(10, 20, 30, 40, 50)
    var stringarr: Array<String> = arrayOf("hii","hello");  // implicit declaration
    var stringarr1  = arrayOf<String>("hii","hello");  // Explicit declaration

    // Access
    println("First element: ${arr[0]}")

    // Update
    arr[2] = 99
    println("Updated element: ${arr[2]}")

    println("------------------")

    // Loop using for
    println("Using for loop:")
    for (i in arr) {
        println(i)
    }

    println("------------------")

    // Loop using index
    println("Using indices:")
    for (i in arr.indices) {
        println("Index $i = ${arr[i]}")
    }

    println("------------------")

    //using with index
    println("Using with index:")
    for((i,e) in arr.withIndex()){
        println("$i -> $e");
    }
    println("------------------")

    // forEach
    println("Using forEach:")
    arr.forEach {
        println(it)
    }

    println("------------------")

    // Size
    println("Array size: ${arr.size}")


}