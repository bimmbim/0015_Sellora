package com.bimabaraja.sellora.data.remote.dto

import com.google.gson.annotations.SerializedName

data class PesananDto(
    @SerializedName("id") val id: Int,
    @SerializedName("sesi_live_id") val sesiLiveId: Int,
    @SerializedName("sesi_judul") val sesiJudul: String? = null,
    @SerializedName("produk_id") val produkId: Int,
    @SerializedName("produk_nama") val produkNama: String,
    @SerializedName("nama_pembeli") val namaPembeli: String,
    @SerializedName("jumlah") val jumlah: Int,
    @SerializedName("harga_satuan") val hargaSatuan: Int,
    @SerializedName("total_harga") val totalHarga: Int,
    @SerializedName("status_pembayaran") val statusPembayaran: String,
    @SerializedName("status_pesanan") val statusPesanan: String,
    @SerializedName("catatan") val catatan: String?,
    @SerializedName("pencatat_nama") val pencatatNama: String?,
    @SerializedName("created_at") val createdAt: String
)