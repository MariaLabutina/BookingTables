package com.example.booking

// Для регистрации
data class UserRegister(
    val email: String,
    val password: String,
    val passwordConfirm: String,
    val name: String,  // Дополнительные поля
    val phone: String
)

// Для авторизации
data class UserLogin(
    val email: String,
    val password: String
)

// Ответ от сервера
data class AuthResponse(
    val token: String,
    val record: User
)

data class User(
    val id: String,
    val email: String,
    val name: String,
    val phone: String
)

// Базовый ответ PocketBase
data class BaseResponse<T>(
    val items: List<T>,
    val page: Int,
    val perPage: Int,
    val totalItems: Int,
    val totalPages: Int
)

data class BookingInfo(
    val id: String,
    val user: String,
    val number: String,
    val date: String
)

data class Booking(
    val id: String,
    val user: String,
    val table_: String,
    val date: String
)

data class Table(
    val id: String,
    val number: String,
    val count: String,
    val image: String,
    val collectionId: String
)