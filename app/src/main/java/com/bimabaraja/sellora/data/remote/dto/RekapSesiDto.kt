package com.bimabaraja.sellora.data.remote.dto

import com.google.gson.annotations.SerializedName

data class RekapSesiDto(
    @SerializedName("sesi_live_id") val sesiLiveId: Int,
    @SerializedName("judul") val judul: String,
    @SerializedName("tanggal") val tanggal: String,
    @SerializedName("omzet") val omzet: Double
)