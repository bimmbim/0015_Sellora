package com.bimabaraja.sellora.data.remote.dto

import com.google.gson.annotations.SerializedName

data class PesananUpdateRequest(
    @SerializedName("nama_pembeli") val nama_pembeli: String,
    @SerializedName("jumlah") val jumlah: Int,
    @SerializedName("catatan") val catatan: String?,
    @SerializedName("status_pembayaran") val status_pembayaran: String,
    @SerializedName("status_pesanan") val status_pesanan: String
)