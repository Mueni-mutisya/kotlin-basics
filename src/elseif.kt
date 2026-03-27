fun main(args: Array<String>) {
    println("Enter your marks: ")
    val marks= readln().toInt()

    if(marks >=80 && marks <100){
        println("You have a A")
    }
    else if(marks>=60 && marks<80){
            println("You have a B")
        }
    else if(marks in 40..<60){
        println("You have a C")
    }
    else if(marks>=20 && marks<40){
        println("You have a D")
    }

    println("enter the first number: ")
    val num1 = readln().toInt()

    println("Enter the second num")
    val num2 = readln().toInt()

    println("Enter the third number")
    val num3 = readln().toInt()

    if (num1>num2 && num1>num3){
        println("$num1 is the largest number")
    }
    else if (num2>num3 && num2>num1){
        println("$num2 is the largest number")
    }
    else if (num3>num1 && num3>num2){
        println("$num3 is the largest number")
    }
}