package com.bimabaraja.sellora.data.remote.dto

import com.google.gson.annotations.SerializedName

data class KategoriDto(
    @SerializedName("id") val id: Int,
    @SerializedName("nama_kategori") val namaKategori: String,
    @SerializedName("deskripsi") val deskripsi: String?
)

data class KategoriRequest(
    @SerializedName("nama_kategori") val namaKategori: String,
    @SerializedName("deskripsi") val deskripsi: String?
)
