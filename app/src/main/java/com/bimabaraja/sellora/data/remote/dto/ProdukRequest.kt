package com.bimabaraja.sellora.data.remote.dto

import com.google.gson.annotations.SerializedName

data class ProdukRequest(
    @SerializedName("nama") val nama: String,
    @SerializedName("kategori_id") val kategoriId: Int,
    @SerializedName("harga") val harga: Int,
    @SerializedName("stok") val stok: Int,
    @SerializedName("deskripsi") val deskripsi: String?,
    @SerializedName("foto") val foto: String?
)