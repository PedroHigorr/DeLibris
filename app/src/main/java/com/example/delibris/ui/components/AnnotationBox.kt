package com.example.delibris.ui.components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.delibris.domain.model.BookAnnotation
import com.example.delibris.sample.MockAnnotations
import com.example.delibris.sample.MockComments
import com.example.delibris.sample.MockUserUiModel
import com.example.delibris.ui.theme.OutlineSoft
import kotlin.text.plus

@Composable
fun AnnotationBox(
    modifier: Modifier = Modifier,
    bookAnnotation: BookAnnotation,
    onAnnotationClick: () -> Unit
){

    val user = MockUserUiModel.userList.first { it.id == bookAnnotation.userId }

    Box(modifier =
        modifier
            .fillMaxWidth()
            .border(
                width = 1.dp,
                color = OutlineSoft,
                shape = RoundedCornerShape(15),
            )
            .padding(bottom = 5.dp)

    ) {
        Row (
            modifier = Modifier.padding(horizontal = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {

            Avatar(id = user.id, modifier = Modifier.padding(bottom = 10.dp))

            Column(
                modifier = Modifier
                    .weight(weight =  1f)
                    .padding(vertical = 5.dp),
                verticalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                Text(
                    text = user.name,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Text(
                    text = '"' + bookAnnotation.annotation +'"',
                    fontFamily = FontFamily.Serif,
                    fontStyle = FontStyle.Italic,
                    maxLines = 2,
                    overflow = TextOverflow.MiddleEllipsis
                )
            }

            Icon(
                modifier = Modifier.size(20.dp),
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
            )

        }
    }
}

@Composable
@Preview
private fun AnnotationBoxPreview(){
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

        AnnotationBox (
            modifier = Modifier.padding(innerPadding),
            bookAnnotation = MockAnnotations.annotations.first { it.id == 2 }
        ){}
    }
}