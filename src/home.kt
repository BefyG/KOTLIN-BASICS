class person(val names:String, var age:Int){
    fun introduce(){
        print("Hi my name is $names and age is $age")
    }
}

fun main(args: Array<String>) {
    val myobj=person("Befon Mulinge",18 )
    myobj.introduce()
    val anotherobj=person("briza mura",22)
    anotherobj.introduce()
}