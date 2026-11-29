package com.example.delibris.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.delibris.core.common.ReadingStatus
import com.example.delibris.domain.model.BookEdition
import com.example.delibris.domain.model.BookUIModel
import com.example.delibris.domain.model.BookUserConnectionModel
import com.example.delibris.sample.MockBookUserConCon
import com.example.delibris.sample.MockBooks
import com.example.delibris.sample.MockBookEdition
import com.example.delibris.sample.MockComments
import com.example.delibris.sample.MockUserUiModel
import com.example.delibris.ui.components.AnnotationSectionPrev
import com.example.delibris.ui.components.BookDescription
import com.example.delibris.ui.components.BookEdition
import com.example.delibris.ui.components.CommentBox
import com.example.delibris.ui.components.CommentSectionPrev
import com.example.delibris.ui.components.FriendsBookBar
import com.example.delibris.ui.theme.Ivory

@Composable
fun Book(
    modifier: Modifier = Modifier,
    editionId: Int
    ){
    val currentUser = MockUserUiModel.user1.id

    val edition = MockBookEdition.editions.first { it.id  == editionId}

    val bookId = edition.bookId

    val bookUserCon = MockBookUserConCon.usersBookConnections.first {
        it.bookEditionId == editionId && it.userId == currentUser
    }

    val users = MockBookUserConCon.usersBookConnections.filter {
        it.bookEditionId == bookId
    }

    val book = MockBooks.books.first {
        it.id == bookId
    }



    Scaffold(
        containerColor = Ivory,
        modifier = modifier.fillMaxSize()
    ) { innerPadding ->

        Box(modifier = Modifier
            .padding(innerPadding)
        ){

            LazyColumn(
                modifier = Modifier.padding(15.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp),
                contentPadding = PaddingValues(bottom = 110.dp)
            ) {
                item {
                    BookDescription(
                        book = book,
                        edition = edition,
                        status = bookUserCon.status
                    )
                }

                item {
                    BookEdition(
                        edition = edition
                    )
                }

                item {
                    FriendsBookBar(
                        users = users
                    )
                }

                item {
                    CommentSectionPrev(book = book)
                }
                
                item {
                    AnnotationSectionPrev(edition = edition)
                }
            }
        }
    }

}


@Preview
@Composable
private fun BookPreview(){
    Scaffold(Modifier.fillMaxSize()) { innerPadding ->
        Book(modifier = Modifier.padding(innerPadding), 1)
    }
}