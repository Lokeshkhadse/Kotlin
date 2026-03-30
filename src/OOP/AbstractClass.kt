package OOP

abstract class Animal1 {

    abstract fun sound()   // abstract method

    fun sleep() {          // normal method public fun sleep()
        println("Animal is sleeping")
    }
}

class sheep : Animal1() {

    override fun sound() {
        println("sheep sound")
    }
}

fun main() {
    val d = sheep()
    d.sound()
    d.sleep()
}
