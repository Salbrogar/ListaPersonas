package com.example.listapersonas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DiceWithButtonAndText()
        }
    }
}

@Composable
fun DiceWithButtonAndText(
    modifier: Modifier = Modifier
) {
    var result by remember { mutableStateOf(1) }
    val resultsList = remember { mutableStateListOf<Int>() }

    val textResource = when (result) {
        1 -> R.string.name_initial
        2 -> R.string.name_abzael
        3 -> R.string.name_giovanni
        4 -> R.string.name_ivan
        5 -> R.string.name_david
        6 -> R.string.name_salva
        else -> R.string.name_otro
    }
    Column(
        modifier = modifier
            .fillMaxSize()
            .wrapContentSize(Alignment.Center),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = stringResource(textResource))
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick =
            { result = (2..6).random()
            resultsList.add(result)
        }) {
            Text(stringResource(R.string.roll))
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text("Historial de nombres:")
        for (res in resultsList) {
            val nameRes = when (res) {
                1 -> R.string.name_initial
                2 -> R.string.name_abzael
                3 -> R.string.name_giovanni
                4 -> R.string.name_ivan
                5 -> R.string.name_david
                6 -> R.string.name_salva
                else -> R.string.name_otro
            }
            Text(stringResource(nameRes))

        }
    }

}

@Preview
@Composable
fun DiceWithButtonAndTextPreview() {
    DiceWithButtonAndText()
}

