package com.example.delibris.sample

import com.example.delibris.domain.model.BookEdition

object MockBookEdition {
    private data class EditionSeed(
        val bookId: Int,
        val edition: String,
        val language: String,
        val translator: String,
        val isbn: String,
        val coverUrl: String,
        val pageNumbers: Int
    )

    private val editionSeeds = listOf(
        EditionSeed(
            bookId = 1,
            edition = "Edição de colecionador",
            language = "Português",
            translator = "Jonas B. Right",
            isbn = "MOCK-ISBN-0001",
            coverUrl = "https://ia600505.us.archive.org/view_archive.php?archive=/35/items/l_covers_0014/l_covers_0014_57.zip&file=0014573710-L.jpg",
            pageNumbers = 184
        ),
        EditionSeed(
            bookId = 2,
            edition = "Edição de luxo",
            language = "Português",
            translator = "José Godofredo de Almeida",
            isbn = "MOCK-ISBN-0002",
            coverUrl = "https://ia600505.us.archive.org/view_archive.php?archive=/35/items/l_covers_0014/l_covers_0014_63.zip&file=0014630368-L.jpg",
            pageNumbers = 592
        ),
        EditionSeed(
            bookId = 3,
            edition = "Edição comentada",
            language = "Português",
            translator = "Helena Duarte",
            isbn = "MOCK-ISBN-0003",
            coverUrl = "https://covers.openlibrary.org/b/id/15167288-L.jpg",
            pageNumbers = 896
        ),
        EditionSeed(
            bookId = 4,
            edition = "Edição de bolso",
            language = "Português",
            translator = "Marcos A. Valença",
            isbn = "MOCK-ISBN-0004",
            coverUrl = "https://ia800505.us.archive.org/view_archive.php?archive=/35/items/l_covers_0014/l_covers_0014_57.zip&file=0014573728-L.jpg",
            pageNumbers = 224
        ),
        EditionSeed(
            bookId = 5,
            edition = "Edição de verão",
            language = "Português",
            translator = "Beatriz Montenegro",
            isbn = "MOCK-ISBN-0005",
            coverUrl = "https://ia800505.us.archive.org/view_archive.php?archive=/35/items/l_covers_0014/l_covers_0014_64.zip&file=0014646982-L.jpg",
            pageNumbers = 160
        ),
        EditionSeed(
            bookId = 6,
            edition = "Edição ilustrada",
            language = "Português",
            translator = "Augusto Bellini",
            isbn = "MOCK-ISBN-0006",
            coverUrl = "https://covers.openlibrary.org/b/id/15135707-L.jpg",
            pageNumbers = 720
        ),
        EditionSeed(
            bookId = 7,
            edition = "Edição clássica",
            language = "Português",
            translator = "Clara Vasconcelos",
            isbn = "MOCK-ISBN-0007",
            coverUrl = "https://ia800100.us.archive.org/view_archive.php?archive=/5/items/l_covers_0012/l_covers_0012_33.zip&file=0012339422-L.jpg",
            pageNumbers = 544
        ),
        EditionSeed(
            bookId = 8,
            edition = "Edição especial",
            language = "Português",
            translator = "Tomás de Azevedo",
            isbn = "MOCK-ISBN-0008",
            coverUrl = "https://ia800404.us.archive.org/view_archive.php?archive=/33/items/l_covers_0010/l_covers_0010_57.zip&file=0010570452-L.jpg",
            pageNumbers = 416
        ),
        EditionSeed(
            bookId = 9,
            edition = "Edição integral",
            language = "Português",
            translator = "Cecília Amaral",
            isbn = "MOCK-ISBN-0009",
            coverUrl = "https://ia800505.us.archive.org/view_archive.php?archive=/35/items/l_covers_0014/l_covers_0014_59.zip&file=0014595615-L.jpg",
            pageNumbers = 368
        ),
        EditionSeed(
            bookId = 10,
            edition = "Edição comemorativa",
            language = "Português",
            translator = "Ricardo Matsuda",
            isbn = "MOCK-ISBN-0010",
            coverUrl = "https://ia801402.us.archive.org/view_archive.php?archive=/0/items/olcovers100/olcovers100-L.zip&file=1005169-L.jpg",
            pageNumbers = 128
        ),
        EditionSeed(
            bookId = 11,
            edition = "Edição capa dura",
            language = "Português",
            translator = "Lúcia Fernandes",
            isbn = "MOCK-ISBN-0011",
            coverUrl = "https://covers.openlibrary.org/b/id/15139462-L.jpg",
            pageNumbers = 864
        ),
        EditionSeed(
            bookId = 12,
            edition = "Edição histórica",
            language = "Português",
            translator = "Antônio R. Siqueira",
            isbn = "MOCK-ISBN-0012",
            coverUrl = "https://ia601909.us.archive.org/view_archive.php?archive=/31/items/l_covers_0013/l_covers_0013_49.zip&file=0013499872-L.jpg",
            pageNumbers = 432
        ),
        EditionSeed(
            bookId = 13,
            edition = "Edição revisada",
            language = "Português",
            translator = "Marina Cavalcanti",
            isbn = "MOCK-ISBN-0013",
            coverUrl = "https://ia600507.us.archive.org/view_archive.php?archive=/8/items/l_covers_0009/l_covers_0009_22.zip&file=0009221228-L.jpg",
            pageNumbers = 104
        ),
        EditionSeed(
            bookId = 14,
            edition = "Edição de aniversário",
            language = "Português",
            translator = "Não se aplica (original em português)",
            isbn = "MOCK-ISBN-0014",
            coverUrl = "https://ia800505.us.archive.org/view_archive.php?archive=/35/items/l_covers_0014/l_covers_0014_61.zip&file=0014618961-L.jpg",
            pageNumbers = 176
        ),
        EditionSeed(
            bookId = 15,
            edition = "Edição limitada",
            language = "Português",
            translator = "Não se aplica (original em português)",
            isbn = "MOCK-ISBN-0015",
            coverUrl = "https://ia800100.us.archive.org/view_archive.php?archive=/5/items/l_covers_0012/l_covers_0012_37.zip&file=0012372777-L.jpg",
            pageNumbers = 208
        )
    )

    private val editionNames = listOf(
        "Edição de colecionador",
        "Edição de luxo",
        "Edição de bolso",
        "Edição comentada",
        "Edição ilustrada",
        "Edição especial",
        "Edição clássica",
        "Edição comemorativa",
        "Edição revisada",
        "Edição limitada"
    )

    val editions: List<BookEdition> = editionSeeds.flatMap { seed ->
        val names = (listOf(seed.edition) + editionNames.filterNot { it == seed.edition })
            .take(editionNames.size)

        names.mapIndexed { index, name ->
            BookEdition(
                id = (seed.bookId - 1) * editionNames.size + index + 1,
                bookId = seed.bookId,
                edition = name,
                language = seed.language,
                translator = seed.translator,
                isbn = if (index == 0) seed.isbn else seed.isbn + "-E" + (index + 1),
                coverUrl = seed.coverUrl,
                pageNumbers = seed.pageNumbers + index * 4
            )
        }
    }

    fun firstForBook(bookId: Int): BookEdition? =
        editions.firstOrNull { it.bookId == bookId }
}
