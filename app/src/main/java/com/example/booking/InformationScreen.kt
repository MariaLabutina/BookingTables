package com.example.booking

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InfoScreen(navController: NavController, viewModel: AuthViewModel) {

    var colorFont = Color(46, 46, 46)
    var colorMain = Color(82, 30, 30)
    var colorBack = Color(139, 109, 92)
    var colorBackLight = Color(247, 244, 242)
    Scaffold(
        topBar = {
            TopAppBar(
                colors = topAppBarColors(
                    containerColor = colorMain,
                    titleContentColor = Color.White,
                ),
                title = {
                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Text("ВАЖНАЯ ИНФОРМАЦИЯ!", fontSize = 24.sp)
                    }

                }
            )
        }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding).background(colorBackLight).fillMaxSize().verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.Top, horizontalAlignment = Alignment.CenterHorizontally) {
            Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 2.dp)) {
                Text("Уважаемые гости, перед бронированием ознакомьтесь с правилами ресторана!", fontSize = 20.sp, color=colorFont)
                Text("С уважением, Русский Манчестер.", fontSize = 20.sp, color=colorFont)
                Spacer(modifier = Modifier.padding(6.dp))
            }

            Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 2.dp).border(2.dp, Color.Red).padding(horizontal = 5.dp, vertical = 5.dp)){
                Pop("1) Максимальные ограничения по количеству человек за одним столом - 20.")
                Pop("2) У нас нельзя проводить шумные банкеты, поскольку ресторан находится при отеле.")
                Pop("3) Невозможно приглашать ведущих, детских аниматоров, музыкантов, поскольку ресторан находится при отеле.")
                Pop("4) Невозможно полностью забронировать ресторан под личные мероприятия.")
                Pop("5) В ресторан запрещено приходить с любыми домашними питомцами.")
                Pop("6) В ресторан запрещено приходить со своей едой и напитками.")
                Pop("7) Мужчины должны приходить исключительно в закрытой обуви!\n" +
                        "Женщинам исключение, только в летний период.")
                Pop("8) Запрещено иметь при себе оружие любого вида.")
                Pop("9) Запрещено приходить в ресторан в состоянии алкогольного и наркотического опьянения.")
                Pop("10) Если вы проживаете в отеле, вам запрещено посещать ресторан в халатах или тапочках.")
            }


            Button({navController.navigate("currentBook")},modifier = Modifier.width(280.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorMain,
                    contentColor = Color.White
                )) {
                Text("Перейти к бронированию", fontSize = 18.sp)
            }
        }

    }
}

@Composable
fun Pop(text: String ){
    Text(text, fontFamily = FontFamily.Serif, fontSize = 18.sp, fontWeight = FontWeight.Medium, color = Color(46, 46, 46))
}