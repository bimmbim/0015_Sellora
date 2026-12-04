package com.bimabaraja.sellora.data.repository

import com.bimabaraja.sellora.data.remote.ApiService
import com.bimabaraja.sellora.data.remote.dto.*
import com.bimabaraja.sellora.util.Resource
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import retrofit2.Response

class ProdukRepository(private val apiService: ApiService) {
    suspend fun getAll(search: String? = null, kategoriId: Int? = null, page: Int = 1, limit: Int = 20): Resource<ApiPaginatedData<ProdukDto>> =
        execute(apiService.getProduk(search, kategoriId, page, limit), "Gagal memuat produk")

    suspend fun create(nama: String, kategoriId: Int, harga: Int, stok: Int, deskripsi: String? = null, foto: String? = null): Resource<ProdukDto> =
        execute(apiService.createProduk(ProdukRequest(nama, kategoriId, harga, stok, deskripsi, foto)), "Gagal menambah produk")

    suspend fun update(id: Int, nama: String, kategoriId: Int, harga: Int, stok: Int, deskripsi: String? = null, foto: String? = null): Resource<ProdukDto> =
        execute(apiService.updateProduk(id, ProdukRequest(nama, kategoriId, harga, stok, deskripsi, foto)), "Gagal mengubah produk")

    suspend fun delete(id: Int): Resource<Unit> = try {
        val response = apiService.deleteProduk(id)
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
    } catch (_: Exception) { "Terjadi kesalahan (${response.code()})" }
}