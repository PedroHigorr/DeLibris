package com.example.delibris.sample

import com.example.delibris.domain.model.BookUIModel

// Dados gerais das obras; dados de cada edição ficam em MockBookEdition.
object MockBooks{
    val book1 = BookUIModel(
        id = 1,
        tittle = "O Estrangeiro",
        author = "Albert Camus",
    )

    val book2 = BookUIModel(
        id = 2,
        tittle = "Crime e Castigo",
        author = "Fiódor Dostoiévski",
    )
    val book3 = BookUIModel(
        id = 3,
        tittle = "Os Irmão Karamazov",
        author = "Fiódor Dostoiévski",
    )
    val book4 = BookUIModel(
        id = 4,
        tittle = "O Mito de Sísifo",
        author = "Albert Camus",
    )
    val book5 = BookUIModel(
        id = 5,
        tittle = "A Queda",
        author = "Albert Camus",
    )
    val book6 = BookUIModel(
        id = 6,
        tittle = "A Divina Comédia",
        author = "Dante Alighieri",
    )
    val book7 = BookUIModel(
        id = 7,
        tittle = "Illíada",
        author = "Homero",
    )
    val book8 = BookUIModel(
        id = 8,
        tittle = "A Odisséia",
        author = "Homero",
    )
    val book9 = BookUIModel(
        id = 9,
        tittle = "Confissões",
        author = "Agostinho de Hipona",
    )
    val book10 = BookUIModel(
        id = 10,
        tittle = "O Livro dos 5 Anéis",
        author = "Miyamoto Musashi",
    )
    val book11 = BookUIModel(
        id = 11,
        tittle = "A guerra dos Tronos: As Crônicas de Gelo e Fogo, volume 1",
        author = "George R. R. Martin",
    )

    val book12 = BookUIModel(
        id = 12,
        tittle = "Eneida",
        author = "Vígilio",
    )

    val book13 = BookUIModel(
        id = 13,
        tittle = "A Metamorfose",
        author = "Fraz Kafka",
    )

    val book14 = BookUIModel(
        id = 14,
        tittle = "Vidas Secas",
        author = "Graciliano Ramos",
    )

    val book15 = BookUIModel(
        id = 15,
        tittle = "O Alquimista",
        author = "Paulo Coelho",
    )

    val books = listOf(
        book1,
        book2,
        book3,
        book4,
        book5,
        book6,
        book7,
        book8,
        book9,
        book10,
        book11,
        book12,
        book13,
        book14,
        book15
    )

}