import java.util.Scanner

class ArchiveManager {
    val archiveList: MutableList<NoteArchive> = mutableListOf()
    val scanner: Scanner = Scanner(System.`in`)

    fun start() {
        while (true) {
            println("Список архивов:")
            println("0. Создать архив")
            archiveList.forEachIndexed { index, noteArchive ->
                println((index + 1).toString() + ". " + noteArchive.title)
            }
            println("${archiveList.size + 1}. Выход")
            println()
            println("Введите номер выбранного пункта:")
            val input: String = scanner.nextLine()
            val choice: Int? = input.toIntOrNull()
            when {
                choice == null -> {
                    println("Введен некорректный номер")
                }

                choice == 0 -> {
                    createArchive()
                }

                choice <= archiveList.size -> {
                    val choiceArchive = archiveList.get(index = choice - 1)
                    val notesManager: NotesManager = NotesManager(choiceArchive.notes)
                    notesManager.start()
                }

                choice == archiveList.size + 1 -> {
                    return
                }

                else -> {
                    println("Введен некорректный номер")
                }
            }
            println()
        }
    }

    fun createArchive() {
        while (true) {
            println("Введите название архива:")
            val title: String = scanner.nextLine()
            if (title.isEmpty()) {
                println("Введено некорректное название")
                println()
            } else {
                val archive: NoteArchive = NoteArchive(title, mutableListOf())
                archiveList.add(archive)
                return
            }

        }
    }
}