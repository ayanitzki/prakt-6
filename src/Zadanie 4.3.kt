fun main(){
    try {
        var nif:Int
        var naf:Int
        var nuf:Int
        println("Сколько желудей собрал ниф-ниф")
        nif = readln()!!.toInt()
        println("Сколько желудей собрал наф-наф")
        naf = readln()!!.toInt()
        println("Сколько желудей собрал нуф-нуф")
        nuf = readln()!!.toInt()
        if((nif < naf) and (nif < nuf)){
            println("ниф-ниф самый ленивый")
        }
        else if ((naf < nif) and (naf < nuf)){
            println("наф-наф самый ленивый")
        }
        else if ((nuf < nif) and (nuf < naf)){
            println("нуф-нуф самый ленивый")
        }
    }catch (e:NumberFormatException){
        println("Вводите только числа")
    }
}