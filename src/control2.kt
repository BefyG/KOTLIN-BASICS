import kotlin.io.println as println1

fun main(args: Array<String>) {
    println1("Enter marks: ")
    val marks = readln().toInt()
    if (marks in 80..100) {
        println1("You got an A")}

    else if (marks in 60..79){
        println1("You got a B")

    }
else if (marks in 50..59){
    println1("You got a C")

    }
    else {
        println1("You fail!!") 
    }
}