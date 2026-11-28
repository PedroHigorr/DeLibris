package com.example.delibris.domain.model

import kotlin.time.Clock
import kotlin.time.Instant

data class BookAnnotation(

    val id: Int,
    val userId: Int,
    val bookEditionId: Int,
    val page: Int,
    val quote: String,
    val annotation: String,
    val date:  Instant = Clock.System.now()
)
