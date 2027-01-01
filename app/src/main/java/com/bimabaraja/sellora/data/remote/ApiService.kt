package com.bimabaraja.sellora.data.remote

import com.bimabaraja.sellora.data.remote.dto.*
import retrofit2.Response
import okhttp3.MultipartBody
import retrofit2.http.*

interface ApiService {
    // Auth
    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequest): Response<ApiResponse<UserDto>>

    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): Response<ApiResponse<AuthDataDto>>

    @POST("auth/refresh")
    suspend fun refreshToken(@Body request: RefreshTokenRequest): Response<ApiResponse<AuthDataDto>>

    @POST("auth/logout")
    suspend fun logout(@Body request: LogoutRequest): Response<ApiResponse<Unit>>

    // Kategori
    @GET("kategori")
    suspend fun getKategori(@Query("search") search: String? = null): Response<ApiResponse<List<KategoriDto>>>

    @POST("kategori")
    suspend fun createKategori(@Body request: KategoriRequest): Response<ApiResponse<KategoriDto>>

    @PUT("kategori/{id}")
    suspend fun updateKategori(
        @Path("id") id: Int,
        @Body request: KategoriRequest
    ): Response<ApiResponse<KategoriDto>>

    @DELETE("kategori/{id}")
    suspend fun deleteKategori(@Path("id") id: Int): Response<ApiResponse<Unit>>

    // Produk
    @GET("produk")
    suspend fun getProduk(
        @Query("search") search: String? = null,
        @Query("kategori_id") kategoriId: Int? = null,
        @Query("page") page: Int = 1,
        @Query("limit") limit: Int = 20
    ): Response<ApiResponse<ApiPaginatedData<ProdukDto>>>

    @POST("produk")
    suspend fun createProduk(@Body request: ProdukRequest): Response<ApiResponse<Map<String, String>>>

    @PUT("produk/{id}")
    suspend fun updateProduk(
        @Path("id") id: Int,
        @Body request: ProdukRequest
    ): Response<ApiResponse<ProdukDto>>

    @DELETE("produk/{id}")
    suspend fun deleteProduk(@Path("id") id: Int): Response<ApiResponse<Unit>>

    @Multipart
    @POST("produk/{id}/foto")
    suspend fun uploadProdukFoto(@Path("id") id: Int, @Part foto: MultipartBody.Part): Response<ApiResponse<Map<String, String>>>

    @GET("produk/{id}")
    suspend fun getProdukById(@Path("id") id: Int): Response<ApiResponse<ProdukDto>>

    // Sesi Live
    @GET("sesi-live")
    suspend fun getSesiLive(
        @Query("search") search: String? = null,
        @Query("platform") platform: String? = null,
        @Query("status") status: String? = null
    ): Response<ApiResponse<List<SesiLiveDto>>>

    @POST("sesi-live")
    suspend fun createSesiLive(@Body request: SesiLiveRequest): Response<ApiResponse<SesiLiveDto>>

    @PUT("sesi-live/{id}")
    suspend fun updateSesiLive(
        @Path("id") id: Int,
        @Body request: SesiLiveRequest
    ): Response<ApiResponse<SesiLiveDto>>

    @DELETE("sesi-live/{id}")
    suspend fun deleteSesiLive(@Path("id") id: Int): Response<ApiResponse<Unit>>

    @GET("sesi-live/{id}")
    suspend fun getSesiLiveById(@Path("id") id: Int): Response<ApiResponse<SesiLiveDto>>

    // Pesanan
    @GET("pesanan")
    suspend fun getPesanan(
        @Query("search") search: String? = null,
        @Query("sesi_id") sesiId: Int? = null,
        @Query("status_pembayaran") statusPembayaran: String? = null,
        @Query("status_pesanan") statusPesanan: String? = null,
        @Query("page") page: Int = 1,
        @Query("limit") limit: Int = 20
    ): Response<ApiResponse<ApiPaginatedData<PesananDto>>>

    @POST("pesanan")
    suspend fun createPesanan(@Body request: PesananRequest): Response<ApiResponse<PesananDto>>

    @PUT("pesanan/{id}")
    suspend fun updatePesanan(
        @Path("id") id: Int,
        @Body request: PesananUpdateRequest
    ): Response<ApiResponse<PesananDto>>

    @DELETE("pesanan/{id}")
    suspend fun deletePesanan(@Path("id") id: Int): Response<ApiResponse<Unit>>

    // Staf
    @GET("staf")
    suspend fun getStaf(@Query("search") search: String? = null): Response<ApiResponse<List<StafDto>>>

    @POST("staf")
    suspend fun createStaf(@Body request: StafRequest): Response<ApiResponse<StafDto>>

    @PUT("staf/{id}")
    suspend fun updateStaf(@Path("id") id: Int, @Body request: StafUpdateRequest): Response<ApiResponse<StafDto>>

    @DELETE("staf/{id}")
    suspend fun deleteStaf(@Path("id") id: Int): Response<ApiResponse<Unit>>

    // Rekap
    @GET("rekap/ringkasan")
    suspend fun getRekapRingkasan(): Response<ApiResponse<RekapDto>>

    @GET("rekap/sesi")
    suspend fun getRekapSesi(): Response<ApiResponse<List<RekapSesiDto>>>

    @GET("rekap/produk-terlaris")
    suspend fun getRekapProdukTelaris(): Response<ApiResponse<List<ProdukTerlarisDto>>>

    // File
    @POST("file/rekap")
    suspend fun eksporRekap(@Body body: String): Response<ApiResponse<String>>
}