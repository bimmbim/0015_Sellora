package com.bimabaraja.sellora.data.local

import android.content.Context
import android.os.Environment
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class RekapFile(
    val name: String,
    val lastModified: Long
)

object FileStorage {
    private fun rekapDir(context: Context): File {
        val base = context.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS) ?: context.filesDir
        val dir = File(base, "rekap")
        if (!dir.exists()) dir.mkdirs()
        return dir
    }

    fun exportRekapCsv(context: Context, fileName: String, content: String): File {
        val dir = rekapDir(context)
        val file = File(dir, fileName)
        file.writeText(content)
        return file
    }

    fun listRekapFiles(context: Context): List<RekapFile> {
        val dir = rekapDir(context)
        return dir.listFiles()?.mapNotNull { file ->
            if (file.isFile && file.name.endsWith(".csv")) {
                RekapFile(file.name, file.lastModified())
            } else null
        }?.sortedByDescending { it.lastModified } ?: emptyList()
    }

    fun readRekapFile(context: Context, fileName: String): List<List<String>> {
        val dir = rekapDir(context)
        val file = File(dir, fileName)
        if (!file.exists() || !file.isFile) return emptyList()
        return file.readLines().map { line -> line.split(",").map { it.trim() } }
    }

    fun formatLastModified(lastModified: Long): String {
        val sdf = SimpleDateFormat("dd MMM yyyy HH:mm", Locale("id", "ID"))
        return sdf.format(Date(lastModified))
    }
}
