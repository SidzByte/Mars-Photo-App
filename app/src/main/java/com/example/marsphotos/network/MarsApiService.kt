package com.example.marsphotos.network

import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import retrofit2.Retrofit

import retrofit2.http.GET
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaType

private const val BASE_URL = "https://android-kotlin-fun-mars-server.appspot.com"

private val retrofit = Retrofit.Builder()
    .addConverterFactory(Json.asConverterFactory("application/json".toMediaType()))//converter factory to build a web services API
    //Retrofit has a ScalarsConverter that supports strings and other primitive types.
    .baseUrl(BASE_URL)
    .build()

interface MarsApiService {
    //When the getPhotos() method is invoked, Retrofit appends the endpoint photos to the base URL—which you defined in the Retrofit builder—used to start the request.
    @GET("photos")
    //suspend fun getPhotos(): String
    suspend fun getPhotos(): List<MarsPhoto>
}

//MarsApi to initialize the Retrofit service. This object is the public singleton object that the rest of the app can access.
object MarsApi {
    val retrofitService : MarsApiService by lazy {
        retrofit.create(MarsApiService::class.java)
    }

}