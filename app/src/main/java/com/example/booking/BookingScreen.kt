package com.example.booking

import android.media.Image
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimeInput
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import java.time.Instant
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Calendar

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookingScreen(navController: NavController, viewModel: AuthViewModel){
    var colorFont = Color(46, 46, 46)
    var colorMain = Color(82, 30, 30)
    var colorBack = Color(139, 109, 92)
    var colorBackLight = Color(247, 244, 242)
    var selectedDate: LocalDate by remember { mutableStateOf<LocalDate>(LocalDate.now()) }
    val currentTime = Calendar.getInstance()

    val timePickerState = rememberTimePickerState(
        initialHour = currentTime.get(Calendar.HOUR_OF_DAY),
        initialMinute = currentTime.get(Calendar.MINUTE),
        is24Hour = true,
    )
    var showModal by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        viewModel.loadTable()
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

                        Row(verticalAlignment = Alignment.CenterVertically){
                            IconButton({
                                navController.popBackStack()
                            }) {
                                Icon(Icons.Default.ArrowBack, contentDescription = "")

                            }
                            Text("$selectedDate", fontSize = 24.sp)
                        }

                        IconButton({
                            showModal=!showModal
                        }) {
                            Icon(Icons.Default.DateRange, contentDescription = "")
                        }
                    }

                }
            )
        }
    ) { innerPadding ->

        if(showModal){
            DatePickerModal(
                onDateSelected = { selectedDate = it },
                onDismiss = { showModal = false }
            )
        }

        LaunchedEffect(timePickerState.hour, timePickerState.minute, selectedDate) {
            viewModel.getFilterTables(combineDateAndTime(selectedDate, LocalTime.of(timePickerState.hour, timePickerState.minute)))
        }

        Column(modifier= Modifier.padding(innerPadding).fillMaxSize().background(colorBackLight), horizontalAlignment = Alignment.CenterHorizontally){
            TimeInput(
                state = timePickerState
            )
            if (viewModel.isLoggedIn) {
                CircularProgressIndicator()
            } else {

               // LazyColumn(modifier = Modifier.background(colorBackLight).fillMaxSize().padding(bottom = 5.dp), verticalArrangement = Arrangement.Top, horizontalAlignment = Alignment.CenterHorizontally) {
                LazyVerticalGrid(columns = GridCells.Fixed(2)) {
                    items(viewModel.filterTables) {
                            table->
                        Table(table, combineDateAndTime(selectedDate, LocalTime.of(timePickerState.hour, timePickerState.minute)), viewModel)
                    }
                }
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun Table(table: Table, date: LocalDateTime, viewModel: AuthViewModel){
    val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS'Z'")
    val imageUrl = "http://212.67.12.202:8092/api/files/${table.collectionId}/${table.id}/${table.image}?token="
    Image(painter= rememberAsyncImagePainter(imageUrl),contentDescription = "", modifier = Modifier.size(200.dp).clickable(
        onClick = {
            viewModel.addBooking(viewModel.user!!.id, table.id, date.format(formatter))
            viewModel.filterTables = viewModel.filterTables - table
        }
    ))
}

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DatePickerModal(
    onDateSelected: (LocalDate) -> Unit,
    onDismiss: () -> Unit
) {
    val datePickerState = rememberDatePickerState()

    DatePickerDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            TextButton(onClick = {
                onDateSelected(datePickerState.selectedDateMillis.let{
                    Instant.ofEpochMilli(it!!).atZone(ZoneId.systemDefault()).toLocalDate()
                })
                onDismiss()
            }) {
                Text("OK")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    ) {
        DatePicker(state = datePickerState)
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InputExample(
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
) {
    val currentTime = Calendar.getInstance()

    val timePickerState = rememberTimePickerState(
        initialHour = currentTime.get(Calendar.HOUR_OF_DAY),
        initialMinute = currentTime.get(Calendar.MINUTE),
        is24Hour = true,
    )

    Column {
        TimeInput(
            state = timePickerState,
        )
        Button(onClick = onDismiss) {
            Text("Ok")
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
fun combineDateAndTime(localDate: LocalDate, localTime: LocalTime): LocalDateTime {
    return LocalDateTime.of(localDate, localTime)
}