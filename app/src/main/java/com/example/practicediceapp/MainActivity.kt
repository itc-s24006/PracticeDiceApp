package com.example.practicediceapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.practicediceapp.ui.theme.PracticeDiceAppTheme

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.mutableStateOf
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.LaunchedEffect
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PracticeDiceAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Main(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun Main(modifier: Modifier = Modifier) {
    // サイコロの目を保持する状態変数
    var dice1 by remember { mutableIntStateOf(0) }
    var dice2 by remember { mutableIntStateOf(1) }
    var dice3 by remember { mutableIntStateOf(2) }

    // メッセージを保持する状態変数
    var message by remember { mutableStateOf("") }
    // サイコロを振るきっかけとなる状態変数
    var isRolling by remember { mutableStateOf(false) }

    // Dice image resource list
    val diceImages = remember {
        listOf(
            R.drawable.dice1,
            R.drawable.dice2,
            R.drawable.dice3,
            R.drawable.dice4,
            R.drawable.dice5,
            R.drawable.dice6
        )
    }

    // LaunchedEffectはComposable内でコルーチンを起動する関数
    LaunchedEffect(isRolling) {
        if (isRolling) {
            // 10回繰り返し。素早く切り替えて「降っている感じ」を出す
            repeat(10) {
                dice1 = (0..5).random()
                dice2 = (0..5).random()
                dice3 = (0..5).random()
                delay(50)  // 短い待ち時間を入れて連続的に変化させる
            }

            // 表示メッセージの組み立て
            val sum = dice1+ dice2 + dice3 + 3
            val zoro = dice1 == dice2 && dice2 == dice3
            val zoroMessage = if (zoro) "ゾロ目！" else ""
            message = "合計： $sum $zoroMessage"

            // 処理が終わったらfalseに戻す。これでボタンが押せるようになる
            isRolling = false
        }
    }   // LaunchedEffect finish


    // 縦に並べるレイアウト
    Column(modifier = modifier.fillMaxSize()) {
        Spacer(modifier = Modifier.height(16.dp))
        // Output the dice image
        Row {
            Image(
                // painterResource  画像やアイコンなどのリソースを読み込むためのAPI
                painter = painterResource(id = diceImages[dice1]),
                contentDescription = "サイコロ2",
                modifier = Modifier.weight(1f)
            )
            Image(
                // painterResource  画像やアイコンなどのリソースを読み込むためのAPI
                painter = painterResource(id = diceImages[dice2]),
                contentDescription = "サイコロ2",
                modifier = Modifier.weight(1f)

            )
            Image(
                // painterResource  画像やアイコンなどのリソースを読み込むためのAPI
                painter = painterResource(id = diceImages[dice3]),
                contentDescription = "サイコロ3",
                modifier = Modifier.weight(1f)

            )
        }   // Row finish
        Spacer(modifier = Modifier.height(16.dp))

        // Output the message
        Text(
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth(),
//            text = (dice1 + 1).toString(),   // Output the current dice
//            text = message,
            text = if (isRolling) "Rolling..." else message,
            fontSize = 24.sp
        )
        Spacer(modifier = Modifier.height(16.dp))

        // Output the button
        Button(
            enabled = !isRolling,
            modifier = Modifier.align(Alignment.CenterHorizontally),
            onClick = {
//                dice1 = (0..5).random() // Update the dice value
//                dice2 = (0..5).random()
//                dice3 = (0..5).random()
//                val sum = dice1 + dice2 + dice3 + 3
//                val zoro = dice1 == dice2 && dice2 == dice3
//                val zoroMessage = if (zoro) "ゾロ目！" else ""
//                message = "合計： $sum $zoroMessage"
                // サイコロを転がす
                isRolling = true
            },
        ) {
            Text(
                text = "サイコロを振る",
                fontSize = 24.sp
            )
        }
    }   // Column finish
}   // Main finish

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    PracticeDiceAppTheme {
        Main()
    }
}