fun main() {

    // Calling singleton object
    A.display()

    // Object Expression (Anonymous Object)
    val objClone = object : Cloneable {
        override fun clone() {
            println("This is object expression -> anonymous object created")
        }
    }

    // Calling method
    objClone.clone()

    // Printing object reference
    println(objClone)
}

// Singleton Object Declaration
object A {
    var name: String = "loki"

    fun display() {
        println("Name is -> $name")
    }
}

// Interface
interface Cloneable {
    fun clone()
}





//// 1. Object Declaration (Singleton)
//object Database {
//
//    fun connect() {
//        println("Database Connected")
//    }
//}
//
//// 2. Class with Companion Object
//class MyClass {
//
//    companion object {
//        fun show() {
//            println("Companion Object Method")
//        }
//    }
//}
//
//// 3. Interface for Object Expression
//interface Animal {
//    fun sound()
//}
//
//// 4. Class for Object Expression
//open class Person {
//    open fun display() {
//        println("Person Display")
//    }
//}
//
//fun main() {
//
//    // 🔹 1. Object Declaration (Singleton)
//    Database.connect()
//    Database.connect()   // same instance reused
//
//    println("-------------")
//
//    // 🔹 2. Companion Object
//    MyClass.show()
//
//    println("-------------")
//
//    // 🔹 3. Object Expression (Anonymous Class)
//    val obj = object : Animal {
//        override fun sound() {
//            println("Dog barks (Anonymous Object)")
//        }
//    }
//    obj.sound()
//
//    println("-------------")
//
//    // 🔹 4. Object Expression with Class
//    val personObj = object : Person() {
//        override fun display() {
//            println("Anonymous Person Display")
//        }
//    }
//    personObj.display()
//
//    println("-------------")
//
//    // 🔹 5. Singleton Proof (same instance)
//    val db1 = Database
//    val db2 = Database
//
//    if (db1 === db2) {
//        println("Same Instance (Singleton)")
//    } else {
//        println("Different Instances")
//    }
//}