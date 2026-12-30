package com.bimabaraja.sellora.data.repository

import com.bimabaraja.sellora.data.remote.dto.ApiResponse
import com.bimabaraja.sellora.util.Resource
import android.util.Log
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import retrofit2.Response

/** Membungkus pemanggilan API agar semua repository punya penanganan error yang sama. */
suspend fun <T> safeApiCall(
    call: suspend () -> Response<ApiResponse<T>>,
    fallback: String
): Resource<T> = try {
    val response = call()
    if (response.isSuccessful) {
        val body = response.body()
        if (body?.success == true && body.data != null) Resource.Success(body.data)
        else Resource.Error(body?.message ?: fallback)
    } else {
        val errorBody = response.errorBody()?.string()
        Log.e("SelloraNet", "${response.raw().request.url} HTTP ${response.code()} body=$errorBody")
        Resource.Error(parseErrorBody(errorBody, response.code()), response.code())
    }
} catch (e: Exception) {
    Log.e("SelloraNet", "Request gagal (URL tidak tersedia dari Retrofit lambda): ${e::class.simpleName}: ${e.message}", e)
    Resource.Error("Tidak dapat terhubung ke server")
}

/** Varian untuk endpoint yang tidak mengembalikan data (delete/logout). */
suspend fun safeApiCallUnit(
    call: suspend () -> Response<ApiResponse<Unit>>,
    fallback: String
): Resource<Unit> = try {
    val response = call()
    val body = response.body()
    if (response.isSuccessful && body?.success == true) Resource.Success(Unit)
    else {
        val errorBody = response.errorBody()?.string()
        Log.e("SelloraNet", "${response.raw().request.url} HTTP ${response.code()} body=$errorBody")
        Resource.Error(body?.message ?: parseErrorBody(errorBody, response.code()), response.code())
    }
} catch (e: Exception) {
    Log.e("SelloraNet", "Request gagal (URL tidak tersedia dari Retrofit lambda): ${e::class.simpleName}: ${e.message}", e)
    Resource.Error("Tidak dapat terhubung ke server")
}

private fun <T> parseError(response: Response<T>): String = parseErrorBody(response.errorBody()?.string(), response.code())

private fun parseErrorBody(body: String?, code: Int): String = try {
    val type = object : TypeToken<ApiResponse<Nothing>>() {}.type
    Gson().fromJson<ApiResponse<Nothing>>(body, type)?.message ?: "Terjadi kesalahan ($code)"
} catch (_: Exception) {
    "Terjadi kesalahan ($code)"
}