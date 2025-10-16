package com.example.booking

import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query
import java.time.LocalDateTime

interface PocketBaseAuthApi {
    // Регистрация
    @POST("api/collections/users/records")
    suspend fun register(
        @Body body: Map<String, String>
    ): Response<User>

    // Авторизация
    @POST("api/collections/users/auth-with-password")
    suspend fun login(
        @Body body: Map<String, String>
    ): Response<AuthResponse>

    @POST("api/collections/booking/records")
    suspend fun addBooking(
        @Body body: Map<String, String>
    ): Response<Booking>

    @GET("api/collections/bookingInfo/records")
    suspend fun getBooking(@Query("filter") filter: String): Response<BaseResponse<BookingInfo>>

    @GET("api/collections/tables/records")
    suspend fun getTables(): Response<BaseResponse<Table>>

    @DELETE("api/collections/booking/records/{id}")
    suspend fun deleteBooking(@Path("id") id: String)

    @GET("api/collections/booking/records")
    suspend fun getFilteredTables(@Query("filter") filter: String): Response<BaseResponse<Booking>>

}

object RetrofitClient {
    private const val BASE_URL = "http://212.67.12.202:8092/"  // Для эмулятора Android
    val authApi: PocketBaseAuthApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(PocketBaseAuthApi::class.java)
    }
}