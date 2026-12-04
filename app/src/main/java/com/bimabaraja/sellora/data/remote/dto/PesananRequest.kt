package com.bimabaraja.sellora.data.remote.dto

import com.google.gson.annotations.SerializedName

data class PesananRequest(
    @SerializedName("sesi_live_id") val sesiLiveId: Int,
    @SerializedName("produk_id") val produkId: Int,
    @SerializedName("nama_pembeli") val namaPembeli: String,
    @SerializedName("jumlah") val jumlah: Int,
    @SerializedName("catatan") val catatan: String?
)