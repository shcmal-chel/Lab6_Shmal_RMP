package characters

class Enemy(
    val name: String = "",
    var hp: Int = 0,
    val element: String = ""
) {

    fun takeDamage(amount: Int) {
        println("$name получает $amount урон!")
        hp -= amount
        if (hp < 0) hp = 0
            println("Отставшееся здоровье врага: $hp")
    }

    fun isStrong(): Boolean{
        return hp > 100
    }

    fun getThreatLevel(): String{
        if (hp<0){
            return "Incorrect hp"
        }
        return when (hp){

            in 0..50 -> "Низкий"
            in 0..150 -> "Средний"
            else -> "Высокий"
        }
    }

    fun calculatePower(agressionLevel:Int = 2): Int{
        val power = hp * agressionLevel
        return power
    }
}