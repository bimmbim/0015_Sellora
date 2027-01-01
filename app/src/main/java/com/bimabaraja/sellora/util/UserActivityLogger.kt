package com.bimabaraja.sellora.util

import com.bimabaraja.sellora.data.remote.dto.StafDto
import com.bimabaraja.sellora.data.remote.dto.PesananDto
import com.bimabaraja.sellora.data.remote.dto.ProdukDto
import com.bimabaraja.sellora.data.remote.dto.SesiLiveDto

object UserActivityLogger {
    private var logEnabled: Boolean = true

    fun setEnabled(enabled: Boolean) {
        logEnabled = enabled
    }

    fun logCreate(entity: String, id: Int, details: String? = null) {
        if (!logEnabled) return
        val timestamp = java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))
        val detail = details ?: ""
        println("[UserActivity] CREATE $entity ID=$id at $timestamp - $detail")
    }

    fun logUpdate(entity: String, id: Int, details: String? = null) {
        if (!logEnabled) return
        val timestamp = java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))
        val detail = details ?: ""
        println("[UserActivity] UPDATE $entity ID=$id at $timestamp - $detail")
    }

    fun logDelete(entity: String, id: Int, details: String? = null) {
        if (!logEnabled) return
        val timestamp = java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))
        val detail = details ?: ""
        println("[UserActivity] DELETE $entity ID=$id at $timestamp - $detail")
    }

    fun logLogin(userRole: String, userId: Int) {
        if (!logEnabled) return
        val timestamp = java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))
        println("[UserActivity] LOGIN userRole=$userRole userId=$userId at $timestamp")
    }

    fun logLogout(userId: Int) {
        if (!logEnabled) return
        val timestamp = java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))
        println("[UserActivity] LOGOUT userId=$userId at $timestamp")
    }

    fun logSesiLiveAction(action: String, sesiLiveId: Int, details: String? = null) {
        if (!logEnabled) return
        val timestamp = java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))
        println("[UserActivity] SESSION_LIVE $action ID=$sesiLiveId at $timestamp - $details")
    }

    fun logProdukAction(action: String, produkId: Int, details: String? = null) {
        if (!logEnabled) return
        val timestamp = java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))
        println("[UserActivity] PRODUK $action ID=$produkId at $timestamp - $details")
    }

    fun logPesananAction(action: String, pesananId: Int, details: String? = null) {
        if (!logEnabled) return
        val timestamp = java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))
        println("[UserActivity] PESANAN $action ID=$pesananId at $timestamp - $details")
    }
}