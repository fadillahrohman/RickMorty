package com.apps.rickmorty.core.di

import androidx.room.Room
import com.apps.rickmorty.core.BuildConfig
import com.apps.rickmorty.core.data.CharacterRepository
import com.apps.rickmorty.core.data.source.local.LocalDataSource
import com.apps.rickmorty.core.data.source.local.room.CharacterDatabase
import com.apps.rickmorty.core.data.source.remote.RemoteDataSource
import com.apps.rickmorty.core.data.source.remote.network.ApiService
import com.apps.rickmorty.core.domain.repository.ICharacterRepository
import com.apps.rickmorty.core.domain.usecase.CharacterInteractor
import com.apps.rickmorty.core.domain.usecase.CharacterUseCase
import net.zetetic.database.sqlcipher.SupportOpenHelperFactory
import okhttp3.CertificatePinner
import okhttp3.Dns
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.net.InetAddress
import java.net.UnknownHostException
import java.util.concurrent.TimeUnit

val coreModule = module {
    single {
        val logging = HttpLoggingInterceptor().apply {
            level = if (BuildConfig.DEBUG) {
                HttpLoggingInterceptor.Level.BASIC
            } else {
                HttpLoggingInterceptor.Level.NONE
            }
        }

        val hostname = "rickandmortyapi.com"
        val certificatePinner = CertificatePinner.Builder()
            .add(hostname, "sha256/4HQtdsbE14lqcEw5YHG4JVx5rHWfpCmS09cZ0yfVd4U=")
            .add(hostname, "sha256/kIdp6NNEd8wsugYyyIYFsi1ylMCED3hZbSR8ZFsa/A4=")
            .build()

        val customDns = object : Dns {
            override fun lookup(hostname: String): List<InetAddress> {
                return try {
                    Dns.SYSTEM.lookup(hostname)
                } catch (e: UnknownHostException) {
                    try {
                        InetAddress.getAllByName(hostname).toList()
                    } catch (_: Exception) {
                        if (hostname == "rickandmortyapi.com") {
                            listOf(
                                InetAddress.getByAddress(hostname, byteArrayOf(104.toByte(), 21.toByte(), 32.toByte(), 188.toByte())),
                                InetAddress.getByAddress(hostname, byteArrayOf(172.toByte(), 67.toByte(), 182.toByte(), 20.toByte()))
                            )
                        } else {
                            throw e
                        }
                    }
                }
            }
        }

        OkHttpClient.Builder()
            .dns(customDns)
            .addInterceptor(logging)
            .certificatePinner(certificatePinner)
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .retryOnConnectionFailure(true)
            .build()
    }

    single {
        Retrofit.Builder()
            .baseUrl(BuildConfig.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .client(get())
            .build()
    }
    single { get<Retrofit>().create(ApiService::class.java) }

    single {
        System.loadLibrary("sqlcipher")
        val passphrase = "rickmorty_secret_key".toByteArray(Charsets.UTF_8)
        val factory = SupportOpenHelperFactory(passphrase)

        Room.databaseBuilder(androidContext(), CharacterDatabase::class.java, "character.db")
            .fallbackToDestructiveMigration()
            .openHelperFactory(factory)
            .build()
    }
    single { get<CharacterDatabase>().characterDao() }

    single { RemoteDataSource(get()) }
    single { LocalDataSource(get()) }
    single<ICharacterRepository> { CharacterRepository(get(), get()) }
    factory<CharacterUseCase> { CharacterInteractor(get()) }
}