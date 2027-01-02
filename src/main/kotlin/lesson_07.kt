fun main(){

    println("how many numbers will you enter")

    val amountOfNumbers=readln().toIntOrNull() ?: 0

   var i=0
    var sum =0

    while(i<amountOfNumbers){
        println("enter ${i+1} number:")
        val number=readln().toIntOrNull() ?: continue
        sum+=number
        i++
    }
     println("Sum is $sum")

}