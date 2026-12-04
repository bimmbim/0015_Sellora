package com.bimabaraja.sellora.data.remote.dto

import com.google.gson.annotations.SerializedName

data class RekapDto(
    @SerializedName("total_omzet") val totalOmzet: Double,
    @SerializedName("jumlah_pesanan") val jumlahPesanan: Int,
    @SerializedName("jumlah_sesi") val jumlahSesi: Int
)