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
import com.example.delibris.domain.model.BookAnnotation
import com.example.delibris.domain.model.BookEdition
import com.example.delibris.sample.MockAnnotations
import com.example.delibris.sample.MockBookEdition
import com.example.delibris.ui.theme.TerracottaMedium

@Composable
fun AnnotationSectionPrev(
    modifier: Modifier = Modifier,
    edition: BookEdition
){

    val annotation = MockAnnotations.annotations.filter { it.bookEditionId == edition.id }.sortedByDescending { it.date }

    val filterAnnotation = when(annotation.size){
        0 -> null
        1,2 -> annotation.sortedByDescending { it.date }
        else -> annotation.sortedByDescending { it.date }.take(2)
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
                    text = "Anotações",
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

            if (!filterAnnotation.isNullOrEmpty()){

                AnnotationBox ( bookAnnotation = filterAnnotation.first()) { }

                when(filterAnnotation.size){
                    2 -> AnnotationBox ( bookAnnotation = filterAnnotation.last()) { }
                }
            }
            else{
                Text("Sem comentários sobre este livro.")
            }
        }
    }
}

@Composable
@Preview
private fun AnnotationSectionPreview(){

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

        AnnotationSectionPrev(
            modifier = Modifier.padding(innerPadding),
            edition = MockBookEdition.editions.first{ it.id == 1}
        )
    }

}