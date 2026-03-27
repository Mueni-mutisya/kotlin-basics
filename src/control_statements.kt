fun main(args: Array<String>) {
    println("enter number: ")
    val num= readln().toInt()
    if (num%2==0){
        println("even number")
    }
    else{
        println("odd number")
    }

    println("enter age: ")
    val age = readln().toInt()
    if (age>=18){
        println("eligible to vote")
    }
    else{
        println(" not eligible to vote")
    }
}