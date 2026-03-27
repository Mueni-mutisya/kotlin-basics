class Person(val jina: String, var age: Int){
    fun Introduce(){
        println("hi, my name is $jina and i am $age years old")
    }
}

fun main(args: Array<String>) {
    val myobj=Person(jina="Erick",age=30)
    myobj.Introduce()
}