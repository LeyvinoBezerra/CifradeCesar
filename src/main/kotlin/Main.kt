package br.com.CifradeCesar

fun main() {
// Mensagem:KOTLIN
    val msg = "KOTLIN"
    val offSet = 3
     for (c in msg){
    // for (i in 0..msg.length step offSet) {


        var j = 0
       // while (j < msg.length) {
           var i = c.toChar() + offSet
          //  var i = msg[j].toInt() - offSet
            var r = i.toChar()
            println(r)
            j++

    }



}