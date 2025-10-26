import java.util.Scanner

class NotesManager(
    val notesList: MutableList<Note>
) {
    val scanner: Scanner = Scanner(System.`in`)
    fun start() {
        while (true) {
            println("Список заметок:")
            println("0. Создать заметку")
            notesList.forEachIndexed { index, note ->
                println((index + 1).toString() + ". " + note.title)
            }
            println("${notesList.size + 1}. Выход")
            println()
            println("Введите номер выбранного пункта:")
            val input: String = scanner.nextLine()
            val choice: Int? = input.toIntOrNull()
            when {
                choice == null -> {
                    println("Введен некорректный номер")
                }

                choice == 0 -> {
                    createNote()
                }

                choice <= notesList.size -> {
                    val noteViewer: NoteViewer = NoteViewer(notesList.get(index = choice - 1))
                    noteViewer.start()
                }

                choice == notesList.size + 1 -> {
                    return
                }

                else -> {
                    println("Введен некорректный номер")
                }
            }
            println()
        }
    }

    fun createNote() {
        val title = readNotEmptyString(inputText = "Введите название заметки:")
        val text = readNotEmptyString(inputText = "Введите текст заметки:")
        val note: Note = Note(title, text)
        notesList.add(note)
    }

    fun readNotEmptyString(inputText: String): String {
        while (true) {
            println(inputText)
            val text: String = scanner.nextLine()
            if (text.isBlank()) {
                println("Введено некорректное значение")
                println()
            } else {
                return text
            }

        }
    }
}