package OOP.Polymorphism

open class Animal {
    open fun sound(){
        println("animal")
    }
}
class Dog : Animal(){
    override fun sound() {

        println("dog sound")
    }
}
class Cat: Animal(){
    override fun sound() {
        println("cat sound")
    }
}

fun main(){
    var parentref : Animal;  // parent reference

    var animalObj = Animal()
    animalObj.sound()   //parent method



    parentref = Dog()  //dog object
    parentref.sound()

    parentref = Cat()   //cat object
    parentref.sound()
}