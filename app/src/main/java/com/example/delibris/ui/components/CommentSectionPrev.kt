package com.example.delibris.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.delibris.domain.model.BookComment
import com.example.delibris.domain.model.BookEdition
import com.example.delibris.domain.model.BookUIModel
import com.example.delibris.sample.MockBookEdition
import com.example.delibris.sample.MockBooks
import com.example.delibris.sample.MockComments
import com.example.delibris.ui.theme.TerracottaMedium

@Composable
fun CommentSectionPrev(
    modifier: Modifier = Modifier,
    book: BookUIModel
){

    val comments = MockComments.comments.filter { it.bookId == book.id }

    val filterComments = when(comments.size){
        0 -> null
        1, 2-> comments.sortedByDescending { it.dateOfComment }
        else -> comments.sortedByDescending { it.dateOfComment }.take(2)
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(vertical = 5.dp),
            verticalArrangement = Arrangement.spacedBy(15.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth(1f),
                horizontalArrangement = Arrangement.SpaceBetween
                ) {
                Text(
                    text = "O que pensamos",
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 20.sp,
                    fontFamily = FontFamily.Default
                )
                Text(
                    text = "Ver Mais",
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    textDecoration = TextDecoration.Underline,
                    color = TerracottaMedium
                )
            }

            if (!filterComments.isNullOrEmpty()){

                CommentBox(bookComment = filterComments.first()) { }

                when(filterComments.size){
                    2 -> CommentBox(bookComment = filterComments.last()) { }
                }
            }
            else{
                Text("Sem comentários sobre este livro.")
            }
        }
    }
}

@Preview
@Composable
private fun CommentSectionPreview(){

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        CommentSectionPrev(
            book = MockBooks.books.first { it.id == 2 },
            modifier = Modifier.padding(innerPadding)
        )
    }
}