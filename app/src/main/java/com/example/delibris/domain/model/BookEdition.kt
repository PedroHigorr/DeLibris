package com.example.delibris.domain.model

data class BookEdition(

    val id: Int,
    val bookId: Int,
    val edition: String?,
    val language: String?,
    val translator: String?,
    val isbn: String?,
    val coverUrl: String?,
    val pageNumbers: Int?
    )
