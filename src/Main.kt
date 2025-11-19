fun main() {

    // 1 - Камень
    // 2 - Ножницы
    // 3 - Бумага

    var computerChoice = (1..3).random()
    println("Компьютер выбрал: $computerChoice")

    print("Ваш выбор (1 - камень, 2 - ножницы, 3 - бумага): ")
    var playerChoice = readln().toInt()

    var result = ""

    result = when {
        computerChoice == playerChoice -> "Ничья! Играем снова!"
        computerChoice == 1 && playerChoice == 2 -> "Камень ломает ножницы — компьютер выиграл!"
        computerChoice == 2 && playerChoice == 3 -> "Ножницы режут бумагу — компьютер выиграл!"
        computerChoice == 3 && playerChoice == 1 -> "Бумага оборачивает камень — компьютер выиграл!"
        playerChoice == 1 && computerChoice == 2 -> "Камень ломает ножницы — вы выиграли!"
        playerChoice == 2 && computerChoice == 3 -> "Ножницы режут бумагу — вы выиграли!"
        playerChoice == 3 && computerChoice == 1 -> "Бумага оборачивает камень — вы выиграли!"
        else -> "Неверный выбор!"
    }

    println(result)
}