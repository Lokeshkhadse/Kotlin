package OOP.Polymorphism


open class Shape {
    open fun area(): Double{
        return 3.14*3.14;
    }
}
class circle(val radius:Double): Shape(){
    override fun area(): Double {
        return 3.14*radius;
    }
}

fun main(){
    val circleobj = circle(11.00);
    println(circleobj.area())

    val shapeRef :Shape = circle(1.00);
    println(shapeRef.area())

}