package com.example.booking

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import kotlin.collections.component1
import kotlin.collections.component2

class AuthViewModel(val prefsHelper: PrefsHelper) : ViewModel() {
    // Состояния авторизации

    private var _isLoggedIn by mutableStateOf(false)
    val isLoggedIn: Boolean get() = _isLoggedIn

    private var _errorMessage by mutableStateOf("")
    val errorMessage: String get() = _errorMessage

    var user by mutableStateOf<User?>(null)

    var bookings by mutableStateOf<List<BookingInfo>>(emptyList())
    var tables by mutableStateOf<List<Table>>(emptyList())
    var filterTables by mutableStateOf<List<Table>>(emptyList())


    // Регистрация
    fun register(email: String, password: String, name: String, phone: String) {
        viewModelScope.launch {
            try {
                val body = mapOf(
                    "email" to email,
                    "password" to password,
                    "passwordConfirm" to password,
                    "name" to name,
                    "phone" to phone
                )
                val response = RetrofitClient.authApi.register(body)
                prefsHelper.saveStrings("email", email, "pass", password)
                user = response.body()
                if (response.isSuccessful) {
                    _isLoggedIn = true
                } else {
                    _errorMessage = "Ошибка: ${response.errorBody()?.string()}"
                }
            } catch (e: Exception) {
                _errorMessage = "Ошибка сети: ${e.message}"
            }
        }
    }

    fun addBooking(user: String, table: String, date: String) {
        viewModelScope.launch {
            try {
                val body = mapOf(
                    "user" to user,
                    "table_" to table,
                    "date" to date
                )
                val response = RetrofitClient.authApi.addBooking(body)
                if (response.isSuccessful) {
                    _isLoggedIn = true
                } else {
                    _errorMessage = "Ошибка: ${response.errorBody()?.string()}"
                }
            } catch (e: Exception) {
                _errorMessage = "Ошибка сети: ${e.message}"
            } finally {
                _isLoggedIn = false
            }
        }
    }


    // Авторизация
    fun login(email: String, password: String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.authApi.login(
                    mapOf(
                        "identity" to email,
                        "password" to password
                    )
                )
                if (response.isSuccessful) {
                    _isLoggedIn = true
                    prefsHelper.saveStrings("email", email, "pass", password)
                    user = response.body()?.record
                } else {
                    _errorMessage = "Неверный email или пароль"
                }
            } catch (e: Exception) {
                _errorMessage = "Ошибка сети: ${e.message}"
            }
        }
    }

    fun loadTable() {
        viewModelScope.launch {
            _isLoggedIn = true
            try {
                tables = RetrofitClient.authApi.getTables().body()?.items ?: emptyList()
            } finally {
                _isLoggedIn = false
            }
        }
    }


    fun loadCurrentBooking() {
        viewModelScope.launch {
            _isLoggedIn = true
            try {
                bookings = RetrofitClient.authApi.getBooking("user='${user!!.id}'").body()?.items
                    ?: emptyList()
            } finally {
                _isLoggedIn = false
            }
        }
    }

    fun deliteBooking(idBooking: String) {
        viewModelScope.launch {
            try {
                RetrofitClient.authApi.deleteBooking(idBooking)
            } catch (e: Exception) {
                _errorMessage = "Ошибка сети: ${e.message}"
            }
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun getFilterTables(targetDate: LocalDateTime) {
        val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS'Z'")
        viewModelScope.launch {
            try {

                val start = targetDate.minusHours(2).format(formatter)
                val end = targetDate.plusHours(2).format(formatter)

                val filter = "(date>='$start' && date<='$end')"
                var bookingBusy = RetrofitClient.authApi.getFilteredTables(filter).body()!!.items.map{
                    it.table_
                }
                filterTables=tables.filter { it.id !in bookingBusy }
            } catch (e: Exception) {
                _errorMessage = "Ошибка сети: ${e.message}"
            } finally {
                _isLoggedIn = false
            }
        }
    }
}

