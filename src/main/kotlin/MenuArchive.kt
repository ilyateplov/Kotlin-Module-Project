class MenuArchive {
    fun start() {
        val archiveList: MutableList<NoteArchive> = mutableListOf()
        val archiveMenuPrinter: MenuPrinter = MenuPrinter()
        archiveMenuPrinter.start(
            title = "Список архивов:",
            createTitle = "Создать архив",
            getContent = {
                archiveList.map { noteArchive -> noteArchive.title }
            },
            onCreate = {
                val title = readNotEmptyString(welcomeText = "Введите название архива: ")
                val archive: NoteArchive = NoteArchive(title, mutableListOf())
                archiveList.add(archive)
            },
            onSelect = { archiveIndex ->
                val choiceArchive = archiveList.get(index = archiveIndex)
                val menuNote: MenuNote = MenuNote()
                menuNote.start(choiceArchive)
            }
        )


    }
}