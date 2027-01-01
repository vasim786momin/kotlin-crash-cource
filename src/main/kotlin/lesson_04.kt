fun main(){

    println("enter number")
    val input =readln()

    val inputAsInteger=input.toIntOrNull()

    val output= when(inputAsInteger){
        null->"dude enter valid number"
        21->"number is 21"
        50->"number is 50"
        in 10 .. 20 ->"number is between 10 and 20"
        else -> "dont know waht to print"

    }

    println(output)

}