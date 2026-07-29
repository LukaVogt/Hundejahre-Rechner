package com.luka.hundejahre_rechner

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.luka.hundejahre_rechner.ui.theme.Hundejahre_RechnerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Hundejahre_RechnerTheme {
                Scaffold( modifier = Modifier.fillMaxSize() ) { innerPadding ->
                    Greeting(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(modifier: Modifier = Modifier) {
    var hundeJahre by remember { mutableStateOf("") }
    var menschenJahre by remember {mutableStateOf(0)}

    fun umrechnen(){

        val jahreAlsZahl = hundeJahre.toIntOrNull() ?: 0
        menschenJahre = jahreAlsZahl * 5 + 14

    }

    Column(
        modifier = modifier.fillMaxSize() ,horizontalAlignment = Alignment.CenterHorizontally
    )

    {


        Spacer(modifier = Modifier.height(150.dp))

        Text(
            text = "Hundejahres-Rechner",
            fontSize = 25.sp,
            modifier = Modifier

        )
        Spacer(modifier = Modifier.height(50.dp))

        TextField(
            value = hundeJahre,
            onValueChange = {hundeJahre = it},
            label = { Text("Hundejahre...")},
            modifier = Modifier
                .size(width = 170.dp, height = 70.dp)


        )
        Spacer(modifier = Modifier.height(100.dp))

        Button(
            onClick = {
                umrechnen()
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color.Magenta),
            modifier = Modifier
                .width(250.dp)
                .height(100.dp)

        ) {
            Text(
                text = "Berechnen",
                fontSize = 30.sp
            )

        }
        Spacer(modifier = Modifier.height(100.dp))
        Text(
            text = "Es sind ${menschenJahre} Menschenjahre",
            fontSize = 30.sp,
            modifier = Modifier


        )

    }

}