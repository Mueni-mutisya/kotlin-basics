open class Animal(){
    fun eat(){
        println("This animal eats food")
    }
}

class Cat:Animal(){
    fun meow(){
        println("cat moew")
    }
}

fun main(args: Array<String>) {
    val cat1=Cat()
    cat1.eat()
    val cat2=Cat()
    cat2.meow()
}