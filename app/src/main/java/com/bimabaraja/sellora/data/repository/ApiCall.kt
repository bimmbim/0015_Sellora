package com.bimabaraja.sellora.data.repository

import com.bimabaraja.sellora.data.remote.dto.ApiResponse
import com.bimabaraja.sellora.util.Resource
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
    } else Resource.Error(parseError(response), response.code())
} catch (_: Exception) {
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
    else Resource.Error(body?.message ?: parseError(response), response.code())
} catch (_: Exception) {
    Resource.Error("Tidak dapat terhubung ke server")
}

private fun <T> parseError(response: Response<T>): String = try {
    val body = response.errorBody()?.string()
    val type = object : TypeToken<ApiResponse<Nothing>>() {}.type
    Gson().fromJson<ApiResponse<Nothing>>(body, type)?.message ?: "Terjadi kesalahan (${response.code()})"
} catch (_: Exception) {
    "Terjadi kesalahan (${response.code()})"
}