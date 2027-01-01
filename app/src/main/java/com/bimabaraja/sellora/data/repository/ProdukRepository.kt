package com.bimabaraja.sellora.data.repository

import com.bimabaraja.sellora.data.remote.ApiService
import com.bimabaraja.sellora.data.remote.dto.*
import com.bimabaraja.sellora.util.Resource
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import retrofit2.Response
import android.content.Context
import android.net.Uri
import android.util.Log
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.toRequestBody

class ProdukRepository(private val apiService: ApiService) {
    suspend fun getAll(search: String? = null, kategoriId: Int? = null, page: Int = 1, limit: Int = 20): Resource<ApiPaginatedData<ProdukDto>> =
        execute(apiService.getProduk(search, kategoriId, page, limit), "Gagal memuat produk")

    suspend fun create(nama: String, kategoriId: Int, harga: Int, stok: Int, deskripsi: String? = null, foto: String? = null): Resource<Int> = try {
        val response = apiService.createProduk(ProdukRequest(nama, kategoriId, harga, stok, deskripsi, foto))
        val body = response.body()
        Log.d("SELLORA_UPLOAD", "create response code=${response.code()} body=$body dataType=${body?.data?.javaClass?.name}")
        if (response.isSuccessful && body?.success == true) {
            val rawId = (body.data as? Map<*, *>)?.get("id")
            val id = when (rawId) {
                is Number -> rawId.toInt()
                is String -> rawId.toIntOrNull()
                else -> null
            }
            Log.d("SELLORA_UPLOAD", "parsed product id=$id rawId=$rawId rawType=${rawId?.javaClass?.name}")
            if (id != null) Resource.Success(id) else Resource.Error("ID produk tidak ditemukan")
        } else Resource.Error(body?.message ?: parseError(response), response.code())
    } catch (_: Exception) { Resource.Error("Tidak dapat terhubung ke server") }

    suspend fun update(id: Int, nama: String, kategoriId: Int, harga: Int, stok: Int, deskripsi: String? = null, foto: String? = null): Resource<ProdukDto> =
        execute(apiService.updateProduk(id, ProdukRequest(nama, kategoriId, harga, stok, deskripsi, foto)), "Gagal mengubah produk")

    suspend fun uploadPhoto(id: Int, context: Context, uri: Uri): Resource<Map<String, String>> {
        return try {
            val resolver = context.contentResolver
            Log.d("SELLORA_UPLOAD", "upload preparing id=$id uri=$uri")
            val bytes = resolver.openInputStream(uri)?.use { it.readBytes() } ?: return Resource.Error("Foto tidak dapat dibaca")
            if (bytes.size > 2 * 1024 * 1024) return Resource.Error("Foto harus JPG atau PNG dan maksimal 2 MB")
            val mime = resolver.getType(uri) ?: return Resource.Error("Foto harus JPG atau PNG dan maksimal 2 MB")
            if (mime != "image/jpeg" && mime != "image/png") return Resource.Error("Foto harus JPG atau PNG dan maksimal 2 MB")
            val filename = "produk.${if (mime == "image/png") "png" else "jpg"}"
            Log.d("SELLORA_UPLOAD", "upload request POST produk/$id/foto filename=$filename bytes=${bytes.size} mime=$mime")
            val part = MultipartBody.Part.createFormData("foto", filename, bytes.toRequestBody(mime.toMediaType()))
            val response = apiService.uploadProdukFoto(id, part)
            val body = response.body()
            Log.d("SELLORA_UPLOAD", "upload response code=${response.code()} body=$body")
            if (response.isSuccessful && body?.success == true && body.data != null) Resource.Success(body.data) else Resource.Error(body?.message ?: parseError(response), response.code())
        } catch (_: Exception) { Resource.Error("Foto gagal diunggah") }
    }

    suspend fun delete(id: Int): Resource<Unit> = try {
        val response = apiService.deleteProduk(id)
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