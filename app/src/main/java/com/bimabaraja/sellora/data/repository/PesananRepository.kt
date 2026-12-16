package com.bimabaraja.sellora.data.repository

import com.bimabaraja.sellora.data.remote.ApiService
import com.bimabaraja.sellora.data.remote.dto.*
import com.bimabaraja.sellora.util.Resource
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import retrofit2.Response

class PesananRepository(private val apiService: ApiService) {
    suspend fun getAll(search: String? = null, sesiId: Int? = null, statusPembayaran: String? = null, statusPesanan: String? = null, page: Int = 1, limit: Int = 20): Resource<ApiPaginatedData<PesananDto>> =
        execute(apiService.getPesanan(search, sesiId, statusPembayaran, statusPesanan, page, limit), "Gagal memuat pesanan")

    suspend fun create(sesiLiveId: Int, produkId: Int, namaPembeli: String, jumlah: Int, catatan: String? = null): Resource<PesananDto> =
        execute(apiService.createPesanan(PesananRequest(sesiLiveId, produkId, namaPembeli, jumlah, catatan)), "Gagal membuat pesanan")

    suspend fun update(id: Int, namaPembeli: String, jumlah: Int, catatan: String?, statusPembayaran: String, statusPesanan: String): Resource<PesananDto> =
        execute(apiService.updatePesanan(id, PesananUpdateRequest(namaPembeli, jumlah, catatan, statusPembayaran, statusPesanan)), "Gagal mengubah pesanan")

    suspend fun delete(id: Int): Resource<Unit> = try {
        val response = apiService.deletePesanan(id)
        val body = response.body()
        if (response.isSuccessful && body?.success == true) Resource.Success(Unit)
        else Resource.Error(body?.message ?: parseError(response), response.code())
    } catch (_: Exception) { Resource.Error("Tidak dapat terhubung ke server") }

    suspend fun getProdukById(id: Int): Resource<ProdukDto> =
        execute(apiService.getProdukById(id), "Gagal memuat produk")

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