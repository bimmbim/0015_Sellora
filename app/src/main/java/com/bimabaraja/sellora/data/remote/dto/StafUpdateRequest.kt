package com.bimabaraja.sellora.data.remote.dto

import com.google.gson.annotations.SerializedName

data class StafUpdateRequest(
    @SerializedName("nama") val nama: String,
    @SerializedName("email") val email: String,
    @SerializedName("password") val password: String? = null
)