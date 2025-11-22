package com.fedotova.quotegenerator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fedotova.quotegenerator.ui.theme.QuoteGeneratorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            QuoteGeneratorTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                ) {
                    QuoteGenerator()
                }
            }
        }
    }
}

@Preview
@Composable
fun QuotesPreview() {
    QuoteGeneratorTheme {
        QuoteGenerator()
    }
}

@Composable
fun QuoteGenerator(modifier: Modifier = Modifier) {
    val quotes = listOf(
        "Каждый думает, что знает меня, но не каждый знает, что не знает, кто думает",
        "Безумно можно быть первым",
        "Кровь у тебя в крови",
        "Говорят, когда перестаёшь ждать автобус, он приезжает",
        "Только вместе мы - вместе",
        "Запомните. Запомнили? Забудте.",
        "Ты живёшь как карта ляжет, я живу как мама скажет. Ауф."
    )

    var currentQuote by remember { mutableStateOf("") }
    Image(
        painter = painterResource(R.drawable.stars),
        contentDescription = null,
        contentScale = ContentScale.Crop,
        modifier = Modifier.fillMaxSize()
    )
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Генератор цитат",
                fontSize = 24.sp,
                color = Color.White,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp)
            )
            Text(
                text = "Нажмите на кнопку чтобы сгенерировать цитату!",
                fontSize = 16.sp,
                color = Color.White,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 24.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))
            if (currentQuote.isNotEmpty()) {
                Text(
                    text = "„$currentQuote\"",
                    fontSize = 18.sp,
                    color = Color.White,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 24.dp)
                )
                Spacer(modifier = Modifier.height(24.dp))
            }
            Button(
                onClick = {
                    currentQuote = quotes.random() },
                modifier = Modifier.padding(top = 16.dp)
            ) {
                Text(
                    text = "Сгенерировать цитату",
                    fontSize = 16.sp
                )
            }
        }
    }
}