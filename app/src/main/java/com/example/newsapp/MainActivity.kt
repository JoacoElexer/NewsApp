package com.example.newsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.newsapp.components.NewsCard
import com.example.newsapp.components.NewsTitle
import com.example.newsapp.models.News
import com.example.newsapp.ui.theme.NewsAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NewsAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainPage(
                        innerPadding
                    )
                }
            }
        }
    }
}

@Composable
fun MainPage(innerPaddingValues: PaddingValues){
    var search by remember {
        mutableStateOf("")
    }
    var isSelected by remember {
        mutableStateOf(0)
    }
    val options = listOf("Noticias", "Eventos", "Clima")
    val newsList = listOf(
        News(
            title = "El presidente de EE.UU. no muestra signos de arrepentimiento...",
            date = "febrero 08 - 2024",
            imageRes = R.drawable.trump
        ),
        News(
            title = "Bañarse en la piscina del desierto de cleopatra",
            date = "febrero 12 - 2024",
            imageRes = R.drawable.cleopatra
        ),
        News(
            title = "Gigantes tecnológicos que contribuyen al desarrollo de la IA",
            date = "Junio 17 - 2024",
            imageRes = R.drawable.ia
        ),
        News(
            title = "El rover de marte envia imágenes de vida extraterrestre",
            date = "Julio 27 - 2024",
            imageRes = R.drawable.mars
        )
    )
    Column (
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPaddingValues)
    ) {
        Row { // Search bar
            OutlinedTextField(
                value = search,
                onValueChange = { search = it },
                placeholder = { Text("Buscar...") },
                leadingIcon = { Icon(Icons.Default.Home, contentDescription = null) },
                singleLine = true,
                shape = RoundedCornerShape(25.dp),
                modifier = Modifier
                    .fillMaxWidth()
            )
        }
        Row (
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 10.dp),
            horizontalArrangement = Arrangement.SpaceAround
        ){ // Categories buttons
            options.forEachIndexed { index, text ->
                Column (
                    modifier = Modifier
                        .padding(8.dp)
                        .clickable { isSelected = index },
                    horizontalAlignment = Alignment.CenterHorizontally
                ){
                    Text(text,
                        fontWeight = FontWeight.Bold,
                        fontSize = 26.sp,
                        color = if(isSelected == index) Color.Black else Color.Gray
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Box(
                        modifier = Modifier
                            .height(4.dp)
                            .width(50.dp)
                            .background(if (isSelected == index) Color.Blue else Color.Transparent)
                    )
                }
            }
        }
        Text(
            "Ultimas noticias",
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp,
            modifier = Modifier
                .padding(vertical = 10.dp)
        )
        LazyRow {
            items(newsList) { news ->
                NewsTitle(news = news)
            }
        }
        Text(
            "Alrededor del mundo",
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp,
            modifier = Modifier
                .padding(vertical = 10.dp)
        )
        LazyVerticalGrid(
            columns = GridCells.Fixed(2)
        ) {
           items(newsList) {news ->
               NewsCard(news = news)
           }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun NewsAppPreview() {
    NewsAppTheme {
        MainPage(innerPaddingValues = PaddingValues(10.dp))
    }
}