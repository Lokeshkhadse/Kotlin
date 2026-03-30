package OOP

class Car(val brand: String, val price: Int) {

    var color: String = "Unknown"
    var size: Int = 0;

    // Secondary constructor
    constructor(brand: String, price: Int, color: String,size:Int) : this(brand, price) {
        this.color = color
        this.size=size
    }

    fun display() {
        println("Brand: $brand, Price: $price, Color: $color,Size: $size")
    }
}

fun main() {
    val car1 = Car("BMW", 5000000)
    val car2 = Car("Audi", 6000000, "Black",500)

    car1.display()
    car2.display()
}