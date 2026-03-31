package OOP.comapnion_object_and_JvmStatic

fun main(){
    Myclass.myobject()  //calling companion object

    Myclass.Anotherobject.anotherobj() // calling object
}
class Myclass {
    companion object Myobject{  //companion is like static , only one per class
        @JvmStatic   // it tell to jvm it will work as a static method in java
        fun myobject(){
            println("i am from myobject")
        }
    }

    object Anotherobject{
        fun anotherobj(){
            println("i am from anotherobj")

        }
    }
}