package OOP

fun main(){
   val obj = Child();
    println(obj.parentname)
    obj.childMethod()
    obj.parentMethod()
}
open class Parent {
    var parentname:String = "ram";

    init{
        println("parent constructor called")
    }
    fun parentMethod(){
        println("i am from parent")
    }
}

class Child:Parent() {
    var childname:String = "";

    init{
        println("child constructor called")
    }
    fun childMethod(){
        println("i am from child")
    }
}
