import java.util.Scanner

class NoteViewer(
    private val note: Note
) {
    private val scanner: Scanner = Scanner(System.`in`)

    fun start() {
        println("Название заметки: ")
        println(note.title)
        println()
        println("Содержание заметки: ")
        println(note.text)
        while (true) {
            println()
            println("0. Выход")
            println()
            println("Введите номер выбранного пункта: ")
            val input: String = scanner.nextLine()
            val choice: Int? = input.toIntOrNull()
            if (choice != 0) {
                println("Введено некорректное значение")
            } else {
                return
            }
        }
    }
}