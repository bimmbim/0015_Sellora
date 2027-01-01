package com.bimabaraja.sellora.data.repository

import com.bimabaraja.sellora.data.remote.ApiService
import com.bimabaraja.sellora.data.remote.dto.*
import com.bimabaraja.sellora.util.Resource
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import retrofit2.Response

class SesiLiveRepository(private val apiService: ApiService) {
    suspend fun getById(id: Int): Resource<SesiLiveDto> =
        execute(apiService.getSesiLiveById(id), "Gagal memuat sesi live")

    suspend fun getAll(search: String? = null, platform: String? = null, status: String? = null): Resource<List<SesiLiveDto>> =
        execute(apiService.getSesiLive(search, platform, status), "Gagal memuat sesi live")

    suspend fun create(judul: String, platform: String, tanggal: String, jamMulai: String, jamSelesai: String?, status: String, catatan: String? = null): Resource<SesiLiveDto> =
        execute(apiService.createSesiLive(SesiLiveRequest(judul, platform, tanggal, jamMulai, jamSelesai, status, catatan)), "Gagal menambah sesi live")

    suspend fun update(id: Int, judul: String, platform: String, tanggal: String, jamMulai: String, jamSelesai: String?, status: String, catatan: String? = null): Resource<SesiLiveDto> =
        execute(apiService.updateSesiLive(id, SesiLiveRequest(judul, platform, tanggal, jamMulai, jamSelesai, status, catatan)), "Gagal mengubah sesi live")

    suspend fun delete(id: Int): Resource<Unit> = try {
        val response = apiService.deleteSesiLive(id)
        val body = response.body()
        if (response.isSuccessful && body?.success == true) Resource.Success(Unit)
        else Resource.Error(body?.message ?: parseError(response), response.code())
    } catch (_: Exception) { Resource.Error("Tidak dapat terhubung ke server") }

    private fun <T> execute(response: Response<ApiResponse<T>>, fallback: String): Resource<T> = try {
        if (response.isSuccessful) {
            val body = response.body()
            if (body?.success == true) @Suppress("UNCHECKED_CAST") Resource.Success(body.data as T)
            else Resource.Error(body?.message ?: fallback)
        } else Resource.Error(parseError(response), response.code())
    } catch (_: Exception) { Resource.Error("Tidak dapat terhubung ke server") }

    private fun <T> parseError(response: Response<T>): String = try {
        val body = response.errorBody()?.string()
        val type = object : TypeToken<ApiResponse<Nothing>>() {}.type
        Gson().fromJson<ApiResponse<Nothing>>(body, type)?.message ?: "Terjadi kesalahan (${response.code()})"
    } catch (_: Exception) { "Terjadi kesalahan (${response.code()})" }
}