class MenuNote {
    fun start(archive: NoteArchive) {
        val noteMenuPrinter: MenuPrinter = MenuPrinter()
        noteMenuPrinter.start(
            title = "Список заметок:",
            createTitle = "Создать заметку",
            getContent = {
                archive.notes.map { note: Note -> note.title }
            },
            onCreate = {
                val title = readNotEmptyString(welcomeText = "Введите название заметки:")
                val text = readNotEmptyString(welcomeText = "Введите текст заметки:")
                val note: Note = Note(title, text)
                archive.notes.add(note)
            },
            onSelect = { noteIndex ->
                val noteViewer: NoteViewer = NoteViewer(archive.notes.get(index = noteIndex))
                noteViewer.start()
            }
        )
    }
}