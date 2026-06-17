package com.example.p1_counter

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.p1_counter.ui.theme.P1_CounterTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            P1_CounterTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Counter(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Counter(modifier: Modifier = Modifier) {

    val MIN_VALUE = 0
    val MAX_VALUE = 9
    val fontSize = 30.sp
    val paddingSize = 8.dp
    var counter by remember{ mutableIntStateOf(0) }

    Row(
        modifier = modifier.fillMaxSize().padding(paddingSize),
        horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.CenterVertically
    ){

        Button(
            onClick = {
                counter--
                if(counter < MIN_VALUE) counter = MAX_VALUE
            }
        ) {
            Text(
                text = "-",
                fontSize = fontSize
            )
        }

        Text(
            text = counter.toString(),
            fontSize = fontSize,
            fontWeight = FontWeight.Bold
        )

        Button(onClick = {
            counter++
            if(counter > MAX_VALUE) counter = MIN_VALUE

        }
        ) {
            Text(
                text = "+",
                fontSize = fontSize
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun CounterPreview() {
    P1_CounterTheme {
        Counter()
    }
}