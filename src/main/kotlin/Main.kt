import java.util.Scanner

fun main(args: Array<String>) {
    val menuArchive: MenuArchive = MenuArchive()
    menuArchive.start()
}

fun readNotEmptyString(welcomeText: String): String {
    val scanner: Scanner = Scanner(System.`in`)   
    while (true) {
        println(welcomeText)
        val text: String = scanner.nextLine()
        if (text.isBlank()) {
            println("Введено некорректное значение")
            println()
        } else {
            return text
        }
    }
}