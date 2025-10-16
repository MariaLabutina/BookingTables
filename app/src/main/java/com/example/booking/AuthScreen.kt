package com.example.booking

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun AuthScreen(
    navController: NavController,
    viewModel: AuthViewModel// Теперь будет работать
) {
    val pref =  viewModel.prefsHelper.loadStrings("email", "pass")
    var email by remember { mutableStateOf(pref.first) }
    var password by remember { mutableStateOf(pref.second) }
    var phone by remember { mutableStateOf("") }
    var name by remember { mutableStateOf("") }
    var isRegistering by remember { mutableStateOf(false) }
    var colorFont = Color(46, 46, 46)
    var colorMain = Color(82, 30, 30)
    var colorBackLight = Color(247, 244, 242)
    var colorBack = Color(139, 109, 92)
    Column(modifier = Modifier.padding(16.dp).fillMaxSize(), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
        Image(painter = painterResource(R.drawable.logo), contentDescription = "", modifier = Modifier.clip(
            CircleShape
        ).size(200.dp))

        if (isRegistering) {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Имя") },

                colors = TextFieldDefaults.colors(
                    focusedTextColor = colorFont,
                    unfocusedTextColor = colorFont,
                    disabledTextColor = colorFont,
                    focusedContainerColor = colorBackLight,
                    unfocusedContainerColor = colorBackLight,
                    disabledContainerColor = colorBackLight
                )
            )
        }

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            colors = TextFieldDefaults.colors(
                focusedTextColor = colorFont,
                unfocusedTextColor = colorFont,
                disabledTextColor = colorFont,
                focusedContainerColor = colorBackLight,
                unfocusedContainerColor = colorBackLight,
                disabledContainerColor = colorBackLight
            )

        )

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Пароль") },
            visualTransformation = PasswordVisualTransformation(),
            colors = TextFieldDefaults.colors(
                focusedTextColor = colorFont,
                unfocusedTextColor = colorFont,
                disabledTextColor = colorFont,
                focusedContainerColor = colorBackLight,
                unfocusedContainerColor = colorBackLight,
                disabledContainerColor = colorBackLight
            )
        )

        if (isRegistering) {
            OutlinedTextField(
                value = phone,
                onValueChange = { phone = it },
                label = { Text("Телефон") },
                colors = TextFieldDefaults.colors(
                    focusedTextColor = colorFont,
                    unfocusedTextColor = colorFont,
                    disabledTextColor = colorFont,
                    focusedContainerColor = colorBackLight,
                    unfocusedContainerColor = colorBackLight,
                    disabledContainerColor = colorBackLight
                )
            )}

        Button(onClick = {
            if (isRegistering) {
                if(email!=""&&password!=""&&name!=""&&phone!="")
                    viewModel.register(email, password, name, phone)
            } else {
                viewModel.login(email, password)
            }
        },modifier = Modifier.width(280.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = colorMain,
                contentColor = Color.White
            )) {
            Text(if (isRegistering) "Зарегистрироваться" else "Войти", fontSize = 18.sp)
        }

        TextButton(onClick = { isRegistering = !isRegistering }) {
            Text(if (isRegistering) "Уже есть аккаунт? Войти" else "Создать аккаунт", color = colorFont)
        }

        if (viewModel.errorMessage.isNotEmpty()) {
            Text(viewModel.errorMessage, color = Color.Red)
        }

        if (viewModel.isLoggedIn) {
            navController.navigate("info")
            Text("Вы успешно авторизованы!", color = Color.Green)
        }
    }
}