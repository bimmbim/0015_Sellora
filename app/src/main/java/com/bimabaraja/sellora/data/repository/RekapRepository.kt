package com.bimabaraja.sellora.data.repository

import com.bimabaraja.sellora.data.remote.dto.ApiResponse
import com.bimabaraja.sellora.data.remote.ApiService
import com.bimabaraja.sellora.data.remote.dto.RekapDto
import com.bimabaraja.sellora.data.remote.dto.RekapSesiDto
import com.bimabaraja.sellora.data.remote.dto.ProdukTerlarisDto
import com.bimabaraja.sellora.util.Resource
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import retrofit2.Response

class RekapRepository(private val apiService: ApiService) {
    suspend fun getRekapRingkasan(): Resource<RekapDto> =
        execute(apiService.getRekapRingkasan(), "Gagal memuat rekap ringkasan")

    suspend fun getRekapSesi(): Resource<List<RekapSesiDto>> =
        execute(apiService.getRekapSesi(), "Gagal memuat rekap sesi")

    suspend fun getRekapProdukTerlaris(): Resource<List<ProdukTerlarisDto>> =
        execute(apiService.getRekapProdukTelaris(), "Gagal memuat produk terlaris")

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