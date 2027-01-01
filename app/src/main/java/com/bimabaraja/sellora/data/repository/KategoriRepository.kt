package com.bimabaraja.sellora.data.repository

import com.bimabaraja.sellora.data.remote.ApiService
import com.bimabaraja.sellora.data.remote.dto.*
import com.bimabaraja.sellora.util.Resource
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import retrofit2.Response

class KategoriRepository(private val apiService: ApiService) {
    suspend fun getAll(search: String? = null): Resource<List<KategoriDto>> = execute(apiService.getKategori(search), "Gagal memuat kategori")
    suspend fun create(nama: String, deskripsi: String?): Resource<KategoriDto> = execute(apiService.createKategori(KategoriRequest(nama, deskripsi)), "Gagal menambah kategori")
    suspend fun update(id: Int, nama: String, deskripsi: String?): Resource<KategoriDto> = execute(apiService.updateKategori(id, KategoriRequest(nama, deskripsi)), "Gagal mengubah kategori")
    suspend fun delete(id: Int): Resource<Unit> = try {
        val response = apiService.deleteKategori(id)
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
