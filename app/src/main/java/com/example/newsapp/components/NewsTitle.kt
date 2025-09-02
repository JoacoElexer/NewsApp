package com.example.newsapp.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.newsapp.models.News

@Composable
fun NewsTitle(news : News) {
    Card (
        modifier = Modifier
            .height(150.dp)
            .width(250.dp)
            .padding(horizontal = 5.dp)
            .padding(vertical = 10.dp),
        shape = RoundedCornerShape(15.dp)
    ){
        Box (
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Blue)
                .padding(7.dp)
        ){
            Column (
                modifier = Modifier
                    .align(Alignment.BottomStart)
            ){
                Text(news.title,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp)
                Text(news.date,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp)
            }
        }
    }
}