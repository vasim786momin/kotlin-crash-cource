fun main(){

    val x=3
    val y=6
    println(x == 7)

    val a=10
    val b=7
    println(a>=b)

    val c=12
    var d=11

    val areBothEven = c % 2==0  || d % 2 ===0

    println(areBothEven)


    println("please enter the number")
    val e=readln().toIntOrNull()


    if(e!=null){
        val isEven= e%2 ==0
        println("number is  $isEven")
    }


}