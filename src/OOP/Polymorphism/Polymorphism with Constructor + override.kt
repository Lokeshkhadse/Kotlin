package OOP.Polymorphism


open class Person(val name: String) {

    open fun display() {
        println("Name: $name")
    }
}

class Employee(name: String, val salary: Int) : Person(name) {

    override fun display() {
        println("Name: $name, Salary: $salary")
    }
}

fun main() {

    // Correct object creation
    val parent: Person = Person("raj")
    parent.display()

    val parentObj = Person("sham")
    parentObj.display()



    // Polymorphism
    val p: Person = Employee("Lokesh", 50000)
    p.display()
}