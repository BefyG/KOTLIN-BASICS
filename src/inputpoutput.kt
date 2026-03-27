fun main(args: Array<String>) {
    print("Enter your name: ")
    val name = readlnOrNull()

    println("Hello $name")

    println("Enter first number: ")
    val num1= readln().toInt()
    println("Enter second number: ")
    val num2= readln().toInt()
    println("The sum of $num1 and $num2 is ${num1 + num2}    ")
    println("The product of $num1 and $num2 is ${num1 * num2}    ")
    println("The difference of $num1 and $num2 is ${num1 - num2}    ")
    println("The quotient of $num1 and $num2 is ${num1 / num2}    ")
    println("The modulus of $num1 and $num2 is ${num1 % num2}    ")
    
}



