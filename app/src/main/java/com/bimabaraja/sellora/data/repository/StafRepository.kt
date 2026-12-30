package com.bimabaraja.sellora.data.repository

import com.bimabaraja.sellora.data.remote.dto.ApiResponse
import com.bimabaraja.sellora.data.remote.ApiService
import com.bimabaraja.sellora.data.remote.dto.StafDto
import com.bimabaraja.sellora.data.remote.dto.StafRequest
import com.bimabaraja.sellora.data.remote.dto.StafUpdateRequest
import com.bimabaraja.sellora.util.Resource
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import retrofit2.Response

class StafRepository(private val apiService: ApiService) {
    suspend fun getAll(search: String? = null): Resource<List<StafDto>> =
        execute(apiService.getStaf(search), "Gagal memuat staf")

    suspend fun create(nama: String, email: String, password: String): Resource<StafDto> =
        execute(apiService.createStaf(StafRequest(nama, email, password)), "Gagal membuat staf")

    suspend fun update(id: Int, nama: String, email: String, password: String? = null): Resource<StafDto> =
        execute(apiService.updateStaf(id, StafUpdateRequest(nama, email, password)), "Gagal mengubah staf")

    suspend fun delete(id: Int): Resource<Unit> = try {
        val response = apiService.deleteStaf(id)
        val body = response.body()
        if (response.isSuccessful && body?.success == true) Resource.Success(Unit)
        else Resource.Error(body?.message ?: parseError(response), response.code())
    } catch (_: Exception) { Resource.Error("Tidak dapat terhubung ke server") }

    private fun <T> execute(response: Response<ApiResponse<T>>, fallback: String): Resource<T> = try {
        if (response.isSuccessful) {
            val body = response.body()
            if (body?.success == true && body.data != null) Resource.Success(body.data)
            else Resource.Error(body?.message ?: fallback)
        } else Resource.Error(parseError(response), response.code())
    } catch (_: Exception) { Resource.Error("Tidak dapat terhubung ke server") }

    private fun <T> parseError(response: Response<T>): String = try {
        val body = response.errorBody()?.string()
        val type = object : TypeToken<ApiResponse<Nothing>>() {}.type
        Gson().fromJson<ApiResponse<Nothing>>(body, type)?.message ?: "Terjadi kesalahan (${response.code()})"
    } catch (_: Exception) { "Terjadi kesalahan (${response.code()})"
    }
}