package com.example.booking

import android.content.Intent
import android.net.Uri
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CurrentBooking(navController: NavController, viewModel: AuthViewModel){
    var colorFont = Color(46, 46, 46)
    var colorMain = Color(82, 30, 30)
    var colorBack = Color(139, 109, 92)
    var colorBackLight = Color(247, 244, 242)
    LaunchedEffect(Unit) {
        viewModel.loadCurrentBooking()
    }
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
                        Text("БРОНИ ПОЛЬЗОВАТЕЛЯ", fontSize = 24.sp)
                        IconButton(onClick = {navController.navigate("info")}) {
                            Icon(Icons.Default.Info, contentDescription = "")
                        }
                    }

                }
            )
        }
    ) { innerPadding ->
        var context = LocalContext.current
        var phoneNumber = "+74932931983"
        Column(modifier = Modifier.padding(innerPadding).fillMaxSize().background(colorBackLight), verticalArrangement = Arrangement.Top, horizontalAlignment = Alignment.CenterHorizontally) {
            Button({navController.navigate("booking")},modifier = Modifier.width(280.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorMain,
                    contentColor = Color.White
                )) {
                Text("Забронировать столик", fontSize = 18.sp)
            }
            Button({
               val intent= Intent(Intent.ACTION_DIAL).apply {
                    data = Uri.parse("tel:$phoneNumber")
                }
               context.startActivity(intent)
            },modifier = Modifier.width(280.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorMain,
                    contentColor = Color.White
                )) {
                Text("Позвонить в ресторан", fontSize = 18.sp)
            }
            Button({navController.navigate("plan")},modifier = Modifier.width(280.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorMain,
                    contentColor = Color.White
                )) {
                Text("План ресторана", fontSize = 18.sp)
            }
            if (viewModel.isLoggedIn) {
                CircularProgressIndicator()
            } else {
                LazyColumn(modifier = Modifier.background(colorBackLight).fillMaxSize().padding(bottom = 5.dp)) {
                    items(viewModel.bookings){
                            booking->
                            Card(booking, viewModel)
                    }
                }
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun Card(booking: BookingInfo, viewModel: AuthViewModel){
    Box(modifier = Modifier.padding(vertical = 2.dp).background(Color(185, 162, 148)).fillMaxWidth().padding(vertical = 2.dp)){
        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically){
            Column(verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.Start, modifier = Modifier.padding(start = 10.dp).weight(0.9f)){
                val formatterDT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS'Z'")
                val date = LocalDateTime.parse(booking.date, formatterDT)
                val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")
                Text("Бронь от "+date.format(formatter), color = Color(46, 46, 46), fontSize = 18.sp, fontWeight = FontWeight.W500)
                Spacer(modifier = Modifier.padding(3.dp))
                Row(modifier = Modifier.fillMaxWidth(0.7f), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically){
                    Text("Стол № "+booking.number, color = Color(46, 46, 46))
                }
            }
            IconButton(onClick = {
                viewModel.deliteBooking(booking.id)
                viewModel.bookings=viewModel.bookings-booking
            }) {
                Icon(Icons.Default.Delete, contentDescription = "", tint = Color(46, 46, 46))
            }
        }
    }
}