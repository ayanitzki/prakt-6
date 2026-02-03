fun main(){
    try {


        var num:Int
        println("Введите трехзначное число")
        num = readln()!!.toInt()
        var ones:Int
        ones = num % 10
        var tens:Int
        tens = num / 10 % 10
        var hunds:Int
        hunds = num / 100
        var sum:Int
        sum = ones + tens + hunds
        if (sum % 5 == 0){
            println("Сумма цифр числа $num кратна 5")
        }
        else{
            println("Сумма цифр числа $num не кратна 5")
        }
    }catch (e:NumberFormatException){
        println("Вводите только числа")
    }
}