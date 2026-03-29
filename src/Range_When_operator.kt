fun main() {
    var num = 5

    // 'in 1..5' → includes both start and end (1 and 5)  .. -> upper bound
    val res = num in 1..5   // true (because 5 is included)

    // 'in 1 until 5' → includes start (1) but excludes end (5)
    val anotherway = num in 1 until 5   // false (because 5 is NOT included)

    println("Using .. (inclusive range): $res")
    println("Using until (exclusive range): $anotherway")


    var animal = "dog";

    when(animal){
        "horse" -> println("animal is horse");
        "cat" -> println("animal is cat");
        "dog" -> println("animal is dog");
        else -> println("not found");
    }

    var no = 13;
    var ans = when(no){
        10 -> "ele"
        11 -> "twe"
        in 12..15 -> "found"
        else-> "not found"
    }

    println(ans);
}