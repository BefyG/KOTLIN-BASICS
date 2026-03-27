 open class Mzazi{
    val dad ="Like watching football"
    val mum ="Like going shopping"

}
class boy:Mzazi(){
    fun boys(){
        println("boy $dad")
    }
}
class girl:Mzazi(){
    fun girl(){
        println("girl $mum")
    }

}

 fun main(args: Array<String>) {
     val boy1=boy()
     boy1.boys()
     val girl1=girl()
     girl1.girl()
 }