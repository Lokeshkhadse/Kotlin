package OOP

open class Person(val name: String, val age: Int) {

    open fun display() {     //open is keyword it allow to extend + override
        println("Name: $name, Age: $age")
    }
}

// Child class
class Employee(name: String, age: Int, val salary: Double)
    : Person(name, age) {   // calling parent constructor using super

    //through override you can change logic as per your requirement in child class
    override fun display() {
        super.display()   // calling parent method
        println("Salary: $salary")
    }
}

fun main() {
    val emp = Employee("Lokesh", 25, 50000.0)
    emp.display()
}