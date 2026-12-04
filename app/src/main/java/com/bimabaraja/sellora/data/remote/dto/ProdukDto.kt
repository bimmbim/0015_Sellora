package com.bimabaraja.sellora.data.remote.dto

import com.google.gson.annotations.SerializedName

data class ProdukDto(
    @SerializedName("id") val id: Int,
    @SerializedName("kategori_id") val kategoriId: Int,
    @SerializedName("nama_kategori") val namaKategori: String,
    @SerializedName("nama") val nama: String,
    @SerializedName("harga") val harga: Int,
    @SerializedName("stok") val stok: Int,
    @SerializedName("deskripsi") val deskripsi: String?,
    @SerializedName("foto") val foto: String?
)