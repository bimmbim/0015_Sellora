package com.bimabaraja.sellora.data.remote.dto

import com.google.gson.annotations.SerializedName

data class StafDto(
    @SerializedName("id") val id: Int,
    @SerializedName("nama") val nama: String,
    @SerializedName("email") val email: String,
    @SerializedName("role") val role: String
)