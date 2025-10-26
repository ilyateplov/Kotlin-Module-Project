import java.util.Scanner

class MenuPrinter {
    private val scanner: Scanner = Scanner(System.`in`)

    fun start(
        title: String,
        createTitle: String,
        getContent: () -> List<String>,
        onCreate: () -> Unit,
        onSelect: (Int) -> Unit
    ) {
        while (true) {
            println(title)
            println("0. $createTitle")
            val contentList = getContent()
            contentList.forEachIndexed { index, item ->
                println((index + 1).toString() + ". " + item)
            }
            println("${contentList.size + 1}. Выход")
            println()
            println("Введите номер выбранного пункта:")
            val input: String = scanner.nextLine()
            val choice: Int? = input.toIntOrNull()
            when {
                choice == null -> {
                    println("Введен некорректный номер")
                }

                choice == 0 -> {
                    onCreate()
                }

                choice <= contentList.size -> {
                    onSelect(choice - 1)
                }

                choice == contentList.size + 1 -> {
                    return
                }

                else -> {
                    println("Введен некорректный номер")
                }
            }
            println()
        }
    }
}