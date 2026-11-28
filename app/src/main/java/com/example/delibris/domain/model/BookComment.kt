package com.example.delibris.domain.model


import kotlin.time.Clock
import kotlin.time.Instant

data class BookComment(

    val id: Int,
    val bookId: Int,
    val userId: Int,
    val comment: String,
    val dateOfComment: Instant = Clock.System.now()

)
