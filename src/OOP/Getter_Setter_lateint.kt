package OOP

class Getter_Setter_Lateinit(nameParam: String, ageParam: Int) {

    var name: String = nameParam
        get() {
            return field   // correct keyword
        }
        set(value) {
            field = value
        }

    var age: Int = ageParam

    lateinit  var sex: String
}

fun main() {
    val obj = Getter_Setter_Lateinit("Lokesh", 25)

    println(obj.name)   // getter called

    obj.name = "Raj"    // setter called

    println(obj.name)
}