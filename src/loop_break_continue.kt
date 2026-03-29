fun main() {

    // =========================
    // 1. FOR LOOP
    // =========================
    println("FOR LOOP:")
    for (i in 1..5) {
        println("i = $i")
    }

    println("----------------------")

    for(i in 1..6 step 2){
        println("i = $i")
    }

    // =========================
    // 2. WHILE LOOP
    // =========================
    println("WHILE LOOP:")
    var j = 1
    while (j <= 5) {
        println("j = $j")
        j++
    }

    println("----------------------")

    // =========================
    // 3. DO-WHILE LOOP
    // =========================
    println("DO-WHILE LOOP:")
    var k = 1
    do {
        println("k = $k")
        k++
    } while (k <= 5)

    println("----------------------")

    // =========================
    // 4. BREAK Example
    // =========================
    println("BREAK Example:")
    for (x in 1..10) {
        if (x == 5) {
            println("Break at $x")
            break   // stops loop completely
        }
        println("x = $x")
    }

    println("----------------------")

    // =========================
    // 5. CONTINUE Example
    // =========================
    println("CONTINUE Example:")
    for (y in 1..5) {
        if (y == 3) {
            continue   // skip this iteration
        }
        println("y = $y")
    }

    println("----------------------")

    // =========================
    // 6. BREAK + CONTINUE in WHILE
    // =========================
    println("WHILE with BREAK & CONTINUE:")
    var z = 0
    while (z < 6) {
        z++

        if (z == 2) {
            continue  // skip 2
        }

        if (z == 5) {
            println("Stopping at $z")
            break
        }

        println("z = $z")
    }
}