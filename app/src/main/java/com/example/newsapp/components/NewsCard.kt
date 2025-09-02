package com.example.newsapp.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.newsapp.models.News

@Composable
fun NewsCard(news: News){
    Card (
        modifier = Modifier
            .padding(5.dp)
            .fillMaxWidth()
            .height(225.dp),
        shape = RoundedCornerShape(15.dp)
    ){
        Box(modifier = Modifier.fillMaxSize()){
            Image(
                painter = painterResource(news.imageRes),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.47f)
                .clip(shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp))
                .background(Color.LightGray)
                .padding(15.dp)
                .align(Alignment.BottomCenter)
        ) {
            Text(news.title)
        }
        }
    }
}