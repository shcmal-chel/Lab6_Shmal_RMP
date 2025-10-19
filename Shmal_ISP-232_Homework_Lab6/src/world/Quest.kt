package world

class Quest(
    val title: String,
    val duration: Int,
    val reward: Int,
    val difficulty: String
) {


    fun printInfo(){
        println("Название квеста: ${this.title}\nВремя выполнения: ${this.duration}\nНаграда: ${this.reward} золотых\nУровень сложности: ${this.difficulty}")
    }

    fun isHard(): Boolean{
        return difficulty.lowercase() == "сложный"
    }

    fun goldPerHour(): Int{
        if (duration==0) return 0
        return reward / duration
    }

}