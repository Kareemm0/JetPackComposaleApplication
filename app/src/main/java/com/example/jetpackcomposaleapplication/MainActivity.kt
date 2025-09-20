package com.example.jetpackcomposaleapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.FontWeight.Companion.Bold
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jetpackcomposaleapplication.ui.theme.JetPackComposaleApplicationTheme
import com.example.jetpackcomposaleapplication.ui.theme.Purple80
import com.example.jetpackcomposaleapplication.ui.theme.PurpleGrey40

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TestScreen()
        }
    }
}


@Preview
@Composable
fun TestScreen() {

    LazyColumn{
        items(10){
            Card(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp).fillMaxWidth().background(
                color = Color.White,
            ), elevation = CardDefaults.cardElevation(4.dp) ) {

                Row(verticalAlignment = Alignment.CenterVertically , modifier = Modifier.padding(8.dp)) {
                    Icon(Icons.Default.LocationOn, contentDescription = "")
                    Column(
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                        horizontalAlignment = Alignment.Start
                    ) {
                        Text(
                            "Gym Name", style = TextStyle(
                                color = Purple80, fontSize = 20.sp,
                                Bold
                            )
                        )
                        CompositionLocalProvider(

                        ) {
                            Text(
                                "Gym Location", style = TextStyle(
                                    color = PurpleGrey40, fontSize = 18.sp,
                                    fontWeight = FontWeight.W500
                                )
                            )
                        }

                    }
                }

            }
        }
    }
}

