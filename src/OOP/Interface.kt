package OOP

// 1. Interface
interface Animal {

    // abstract method (by default open + abstract)
    fun sound()

    // default method (has body)
    fun sleep() {
        println("Animal is sleeping")
    }
}

// 2. Another Interface
interface Walkable {
    fun walk() {
        println("Walking...")
    }
}

// 3. Class implementing multiple interfaces
class Dog : Animal, Walkable {

    // must override abstract method
    override fun sound() {
        println("Dog barks")
    }

    // optional override (default method)
    override fun sleep() {
        println("Dog is sleeping")
    }
}

// 4. Interface with properties
interface PersonInterface  {

    val name: String   // abstract property

    fun display() {
        println("Name: $name")
    }
}

// 5. Implementing property
class Employee1(override val name: String) : PersonInterface

// 6. Conflict resolution (multiple interface same method)
interface A {
    fun show() {
        println("A show")
    }
}

interface B {
    fun show() {
        println("B show")
    }
}

// Must resolve conflict using super
class Test : A, B {
    override fun show() {
        super<A>.show()
        super<B>.show()
    }
}

fun main() {

    // Runtime polymorphism
    val obj: Animal = Dog()
    obj.sound()
    obj.sleep()

    // Multiple inheritance
    val dog = Dog()
    dog.walk()

    // Interface property
    val emp = Employee1("Lokesh")
    emp.display()

    // Conflict resolution
    val t = Test()
    t.show()
}