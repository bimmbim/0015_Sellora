package com.bimabaraja.sellora.data.remote.dto

import com.google.gson.annotations.SerializedName

data class SesiLiveRequest(
    @SerializedName("judul") val judul: String,
    @SerializedName("platform") val platform: String,
    @SerializedName("tanggal") val tanggal: String,
    @SerializedName("jam_mulai") val jamMulai: String,
    @SerializedName("jam_selesai") val jamSelesai: String?,
    @SerializedName("status") val status: String,
    @SerializedName("catatan") val catatan: String?
)