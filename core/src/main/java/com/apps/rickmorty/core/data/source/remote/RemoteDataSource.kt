package com.apps.rickmorty.core.data.source.remote

import android.util.Log
import com.apps.rickmorty.core.data.source.remote.network.ApiResponse
import com.apps.rickmorty.core.data.source.remote.network.ApiService
import com.apps.rickmorty.core.data.source.remote.response.CharacterResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import retrofit2.HttpException
import java.io.IOException
import java.net.SocketTimeoutException
import java.net.UnknownHostException

class RemoteDataSource(private val api: ApiService) {

    fun getCharacters(): Flow<ApiResponse<List<CharacterResponse>>> = flow {
        try {
            val list = api.getCharacters().results
            emit(if (list.isNotEmpty()) ApiResponse.Success(list) else ApiResponse.Empty)
        } catch (e: HttpException) {
            Log.e("RemoteDataSource", "HttpException: ${e.message()}", e)
            emit(if (e.code() == 404) ApiResponse.Empty else ApiResponse.Error("Server error (${e.code()})"))
        } catch (e: UnknownHostException) {
            Log.e("RemoteDataSource", "UnknownHostException: Unable to resolve host", e)
            emit(ApiResponse.Error("Gagal terhubung ke server (DNS/Host error). Cek koneksi internet emulator."))
        } catch (e: SocketTimeoutException) {
            Log.e("RemoteDataSource", "SocketTimeoutException", e)
            emit(ApiResponse.Error("Koneksi waktu habis (Timeout). Silakan coba lagi."))
        } catch (e: IOException) {
            Log.e("RemoteDataSource", "IOException: ${e.message}", e)
            emit(ApiResponse.Error("Gagal memuat data: ${e.message ?: "Koneksi terganggu"}"))
        } catch (e: Exception) {
            Log.e("RemoteDataSource", "Unexpected Exception: ${e.message}", e)
            emit(ApiResponse.Error("Terjadi kesalahan: ${e.message}"))
        }
    }.flowOn(Dispatchers.IO)

    fun getCharacterDetail(id: Int): Flow<ApiResponse<CharacterResponse>> = flow {
        try {
            emit(ApiResponse.Success(api.getCharacterDetail(id)))
        } catch (e: HttpException) {
            Log.e("RemoteDataSource", "HttpException: ${e.message()}", e)
            emit(if (e.code() == 404) ApiResponse.Empty else ApiResponse.Error("Server error (${e.code()})"))
        } catch (e: UnknownHostException) {
            Log.e("RemoteDataSource", "UnknownHostException", e)
            emit(ApiResponse.Error("Gagal terhubung ke server (DNS/Host error). Cek koneksi internet emulator."))
        } catch (e: SocketTimeoutException) {
            Log.e("RemoteDataSource", "SocketTimeoutException", e)
            emit(ApiResponse.Error("Koneksi waktu habis (Timeout). Silakan coba lagi."))
        } catch (e: IOException) {
            Log.e("RemoteDataSource", "IOException: ${e.message}", e)
            emit(ApiResponse.Error("Gagal memuat data: ${e.message ?: "Koneksi terganggu"}"))
        } catch (e: Exception) {
            Log.e("RemoteDataSource", "Unexpected Exception: ${e.message}", e)
            emit(ApiResponse.Error("Terjadi kesalahan: ${e.message}"))
        }
    }.flowOn(Dispatchers.IO)
}
