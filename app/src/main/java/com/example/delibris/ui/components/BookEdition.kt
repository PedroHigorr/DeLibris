package com.example.delibris.ui.components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.delibris.R
import com.example.delibris.domain.model.BookEdition as BookEditionModel
import com.example.delibris.sample.MockBookEdition
import com.example.delibris.ui.theme.OutlineSoft

@Composable
fun BookEdition(
    modifier: Modifier = Modifier,
    edition: BookEditionModel?
){
    Box(
        modifier = modifier
            .fillMaxWidth()
            .border(
                width = 1.dp,
                color = OutlineSoft,
                shape = RoundedCornerShape(15),
            )
    ){
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {

            IconText(
                icon = R.drawable.book2
            ) {
                Text(
                    text = "Edição",
                    fontWeight = FontWeight.Bold
                )
            }

            Text(
                modifier = Modifier.padding(start = 38.dp),
                text = edition?.edition ?: "Edição não informada."
            )

            IconText(
                modifier = Modifier.padding(start = 10.dp),
                icon = R.drawable.world
            ) {
                Text(
                    text = edition?.language ?: "Língua não informada."
                )
            }

            IconText(
                modifier = Modifier.padding(start = 10.dp),
                icon = R.drawable.pen
            ) {
                Text(
                    text = edition?.translator ?: "Tradutor não encontrado."
                )
            }

            IconText(
                modifier = Modifier.padding(start = 10.dp),
                icon = R.drawable.page
            ) {
                Text(
                    text = "${edition?.pageNumbers ?: "Quantidade de páginas não encontradas."}"
                )
            }
        }


    }
}


@Preview
@Composable
private fun BookEditionPreview(){

    Scaffold(Modifier.fillMaxSize()) {innerPadding ->

        BookEdition(
            modifier = Modifier.padding(innerPadding),
            edition = MockBookEdition.firstForBook(1)
            )
    }
}