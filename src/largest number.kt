fun main() {
    println("Enter the first number:")
    val num1 = readln().toInt()

    println("Enter the second number:")
    val num2 = readln().toInt()

    println("Enter the third number:")
    val num3 = readln().toInt()

    if (num1 >= num2 && num1 >= num3) {
        println("$num1 is the largest number")
    } else if (num2 >= num1 && num2 >= num3) {
        println("$num2 is the largest number")
    } else {
        println("$num3 is the largest number")
    }
}  