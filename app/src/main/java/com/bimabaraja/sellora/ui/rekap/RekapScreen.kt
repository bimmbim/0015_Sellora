package com.bimabaraja.sellora.ui.rekap

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.LiveTv
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.bimabaraja.sellora.data.remote.dto.ProdukTerlarisDto
import com.bimabaraja.sellora.data.remote.dto.RekapSesiDto
import com.bimabaraja.sellora.ui.components.*
import com.bimabaraja.sellora.util.Formatters

@Composable
fun RekapScreen(
    viewModel: RekapViewModel = viewModel(factory = RekapViewModel.Factory)
) {
    val state by viewModel.uiState.collectAsState()
    RefreshOnResume { viewModel.fetchRekap() }
    val progress by animateFloatAsState(targetValue = 1f, animationSpec = tween(500))

    Scaffold(
        topBar = { SellTopBar(title = "Rekap Omzet") }
    ) { padding ->
        when {
            state.isLoading && state.ringkasan == null -> LoadingState(Modifier.padding(padding))
            state.errorMessage != null && state.ringkasan == null -> ErrorState(
                message = state.errorMessage ?: "Tidak dapat memuat rekap",
                onRetry = { viewModel.fetchRekap() },
                modifier = Modifier.padding(padding)
            )
            else -> LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                state.ringkasan?.let { ringkasan ->
                    item {
                        SummaryCard(
                            title = "Total Omzet",
                            value = Formatters.formatRupiah(ringkasan.totalOmzet),
                            icon = Icons.Default.Analytics
                        )
                    }
                    item {
                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            SummaryCard(
                                title = "Pesanan",
                                value = "${ringkasan.jumlahPesanan}",
                                icon = Icons.Default.ReceiptLong,
                                containerColor = MaterialTheme.colorScheme.surface,
                                contentColor = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.weight(1f)
                            )
                            SummaryCard(
                                title = "Sesi Live",
                                value = "${ringkasan.jumlahSesi}",
                                icon = Icons.Default.LiveTv,
                                containerColor = MaterialTheme.colorScheme.surface,
                                contentColor = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }

                if (state.sesiList.isEmpty()) {
                    item {
                        Text(
                            text = "Belum ada data sesi",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                } else {
                    item {
                        Card(shape = RoundedCornerShape(16.dp), border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)) {
                            Column(Modifier.padding(16.dp)) {
                                Text("Omzet per Sesi Live", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                Spacer(Modifier.height(8.dp))
                                RekapGraph(sesiList = state.sesiList.take(10), progress = progress)
                            }
                        }
                    }
                }

                item {
                    Text(
                        text = "Produk Terlaris",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        modifier = Modifier.padding(top = 16.dp)
                    )
                }
                if (state.produkTerlaris.isEmpty()) {
                    item {
                        Text(
                            text = "Belum ada data",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                } else {
                    val maxTerjual = state.produkTerlaris.maxOfOrNull { it.totalTerjual } ?: 1
                    items(state.produkTerlaris.take(5), key = { it.produkId }) { produk ->
                        ProdukTerlarisBar(produk = produk, maxTerjual = maxTerjual)
                    }
                }

                item { Spacer(Modifier.height(16.dp)) }
            }
        }
    }
}

@Composable
private fun RekapGraph(sesiList: List<RekapSesiDto>, progress: Float) {
    val primary = MaterialTheme.colorScheme.primary
    val outline = MaterialTheme.colorScheme.outlineVariant
    val onSurfaceVariant = MaterialTheme.colorScheme.onSurfaceVariant
    val textMeasurer = rememberTextMeasurer()

    val maxOmzet = sesiList.maxOfOrNull { it.omzet } ?: 0.0
    Canvas(modifier = Modifier.fillMaxWidth().height(200.dp)) {
        val baseY = size.height - 32.dp.toPx()
        drawLine(
            color = outline,
            start = Offset(16.dp.toPx(), baseY),
            end = Offset(size.width - 16.dp.toPx(), baseY),
            strokeWidth = 1.dp.toPx()
        )

        val count = sesiList.size.coerceAtLeast(1)
        val slot = (size.width - 32.dp.toPx()) / count
        val barWidth = (slot * 0.55f).coerceAtLeast(6.dp.toPx())

        sesiList.forEachIndexed { index, sesi ->
            val ratio = if (maxOmzet > 0.0) (sesi.omzet / maxOmzet).toFloat() else 0f
            val barHeight = (baseY - 24.dp.toPx()) * ratio * progress.coerceIn(0f, 1f)
            val x = 16.dp.toPx() + slot * index + (slot - barWidth) / 2f
            val top = baseY - barHeight

            if (barHeight > 0f) {
                drawRoundRect(
                    color = if (index == sesiList.lastIndex) primary else primary.copy(alpha = 0.55f),
                    topLeft = Offset(x, top),
                    size = Size(barWidth, barHeight),
                    cornerRadius = CornerRadius(6.dp.toPx())
                )
            }

            val valueText = textMeasurer.measure(
                text = Formatters.formatRupiah(sesi.omzet),
                style = TextStyle(fontSize = 9.sp, color = primary, fontWeight = FontWeight.SemiBold)
            )
            drawText(
                textLayoutResult = valueText,
                topLeft = Offset(
                    x + (barWidth - valueText.size.width) / 2f,
                    (top - valueText.size.height - 4.dp.toPx()).coerceAtLeast(0f)
                )
            )

            val dateText = textMeasurer.measure(
                text = Formatters.formatDateIndonesia(sesi.tanggal),
                style = TextStyle(fontSize = 8.sp, color = onSurfaceVariant)
            )
            drawText(
                textLayoutResult = dateText,
                topLeft = Offset(
                    x + (barWidth - dateText.size.width) / 2f,
                    baseY + 6.dp.toPx()
                )
            )
        }
    }
}

@Composable
private fun ProdukTerlarisBar(produk: ProdukTerlarisDto, maxTerjual: Int) {
    val ratio = if (maxTerjual > 0) produk.totalTerjual.toFloat() / maxTerjual else 0f
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(36.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(MaterialTheme.colorScheme.primaryContainer)
        ) {
            Icon(
                imageVector = Icons.Default.Inventory2,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onPrimaryContainer,
                modifier = Modifier.size(20.dp)
            )
        }
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(produk.nama, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
            Spacer(Modifier.height(4.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(ratio.coerceIn(0f, 1f))
                        .height(8.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .background(MaterialTheme.colorScheme.primary)
                )
            }
        }
        Spacer(Modifier.width(12.dp))
        Text(
            text = "${produk.totalTerjual}",
            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.primary
        )
    }
}


