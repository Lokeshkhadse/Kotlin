fun main() {

    // =========================
    // Creating Objects
    // =========================
    val emp1 = Employee("Lokesh", 25, "IT", 50000.0)
    val emp2 = Employee("Rahul", 30, "HR", 60000.0)


    emp1.display()
    emp2.display()

    println("----------------------")

    emp1.salary = 55000.0
    emp1.display()

    println("----------------------")

    // =========================
    // Calling Function
    // =========================
    emp2.increaseSalary(5000.0)
    emp2.display()

    println("----------------------")

    // =========================
    // Using Default Values (Secondary Constructor)
    // =========================
    val emp3 = Employee("Amit", 28)
    emp3.display()
}


// =========================
// Class Definition
// =========================
class Employee {

    // Properties (variables inside class)
    var name: String
    var age: Int
    var department: String
    var salary: Double

    // Primary Constructor
    constructor(name: String, age: Int, department: String, salary: Double) {
        this.name = name
        this.age = age
        this.department = department
        this.salary = salary
    }

    // Secondary Constructor
    constructor(name: String, age: Int) {
        this.name = name
        this.age = age
        this.department = "General"
        this.salary = 30000.0
    }

    // Method (function inside class)
    fun display() {
        println("Name: $name, Age: $age, Dept: $department, Salary: $salary")
    }

    fun increaseSalary(amount: Double) {
        salary += amount
    }
}