fun main(args: Array<String>) {
    val cars=arrayOf("Mazda", "Toyota", "Mercedes", "Range", "Porsche")
    cars[2]="subaru "
    println("My dream car is ${cars[2]}")

    val mynumbers=arrayOf(6,45,-5,1,16,3,12,-87,-6,0,99,7)
    println(mynumbers[3] )
    for (i in mynumbers){
        println(i)
    }
}