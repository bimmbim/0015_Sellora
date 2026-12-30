package com.bimabaraja.sellora.data.remote.dto

import com.google.gson.annotations.SerializedName

data class ProdukTerlarisDto(
    @SerializedName("produk_id") val produkId: Int,
    @SerializedName("nama") val nama: String,
    @SerializedName("total_terjual") val totalTerjual: Int
)