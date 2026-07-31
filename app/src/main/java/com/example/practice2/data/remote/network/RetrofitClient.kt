package com.example.practice2.data.remote.network

import com.example.practice2.data.remote.api.PostApi
import com.example.practice2.data.remote.api.UserApi
//import com.example.practice2.data.remote.api.PostApi
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

    private const val BASE_URL = "https://jsonplaceholder.typicode.com/"

    //Due to this data which is fetched is showed in logcat due to this
    private val loggingInterceptor = HttpLoggingInterceptor().apply{
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor (loggingInterceptor)
        .build()

    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val postApi : PostApi = retrofit.create(PostApi::class.java)
    val userApi : UserApi = retrofit.create(UserApi::class.java)
}