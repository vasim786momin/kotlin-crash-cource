fun main(){
   println("enter number")
   val input=readln()
   val outputAsInteger=try {
       input.toInt()
   }catch (e: NumberFormatException){

   }

   val output=when(outputAsInteger){
       null->"enter valid number"
      in 10..20->"number is too short"
       else -> "dont know what to print"

   }

    println(output)


}