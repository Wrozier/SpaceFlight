package com.example.spaceflight.di

import com.example.spaceflight.api.SpaceApi
import com.example.spaceflight.repository.SpaceFlightRepository
import com.example.spaceflight.viewmodel.SpaceFlightViewModel
import okhttp3.OkHttpClient
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

val appModule = module {

    single {
        OkHttpClient.Builder()
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .build()
    }

    single<Retrofit> {
        Retrofit.Builder()
            .baseUrl("https://api.spaceflightnewsapi.net/v4/")
            .client(get())
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    single<SpaceApi> { get<Retrofit>().create(SpaceApi::class.java) }

    single { SpaceFlightRepository(get()) }

    viewModelOf(::SpaceFlightViewModel)
}