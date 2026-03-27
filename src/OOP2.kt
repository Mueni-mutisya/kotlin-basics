open class Mzazi{
    val dad="like watching football"
    val mum="like going shopping"
}
class Boy:Mzazi(){
    fun boys(){
        println("They boy :$dad")
    }

}
class Girl:Mzazi(){
    fun girls(){
        println("the girl:$mum")
    }

}

fun main(args: Array<String>) {
    val mvulana=Boy()
    mvulana.boys()
    val msichana=Girl()
    msichana.girls()
}