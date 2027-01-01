package com.bimabaraja.sellora.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.LiveTv
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import androidx.compose.material3.CardDefaults
import com.bimabaraja.sellora.ui.theme.Sale
import com.bimabaraja.sellora.ui.theme.SoftCloud
import com.bimabaraja.sellora.ui.theme.Hairline
import com.bimabaraja.sellora.util.Formatters

@Composable
fun ProductCard(
    name: String,
    categoryName: String,
    price: Double,
    stock: Int,
    imageUrl: String? = null,
    onClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    // Nike design system: cards have NO radius (rounded.none = 0px), NO elevation (flat),
    // NO internal padding - image is full-bleed. Metadata rows stacked with spacing.sm (8px).
    // DESIGN.md: product cards use rounded.none, 0 internal padding, image on soft-cloud backdrop.
    // Nike philosophy: "photography speaks, the chrome doesn't."
    Card(
        shape = RoundedCornerShape(0.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        modifier = modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        // Nike: image area full-bleed on soft-cloud backdrop, zero radius clip
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(0.dp))     // no radius for image clip per DESIGN.md
                .background(SoftCloud)                // Nike: soft-cloud background like product staging
        ) {
            if (!imageUrl.isNullOrEmpty()) {
                AsyncImage(
                    model = imageUrl,
                    contentDescription = name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            } else {
                Icon(
                    imageVector = Icons.Default.Inventory2,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.size(28.dp)
                )
            }
        }

        // Nike: metadata rows directly below image, separated by spacing.sm (8px).
        // Order: category -> product name -> price -> stock
        // Zero padding inside card - metadata touches the image edge
        Column(modifier = Modifier.fillMaxWidth()) {
            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = categoryName,
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 11.sp
                )
            )

            Text(
                text = name,
                style = MaterialTheme.typography.titleMedium.copy( // Nike body-strong: 16px, weight Medium
                    fontWeight = FontWeight.Medium
                ),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(4.dp))

            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = Formatters.formatRupiah(price),
                    style = MaterialTheme.typography.titleMedium.copy(
                        color = MaterialTheme.colorScheme.onSurface,    // Nike: primary CTA color = ink black #111111
                        fontWeight = FontWeight.Bold
                    )
                )
                Text(
                    text = "Stok: $stock",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = if (stock > 0) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.error,
                        fontSize = 11.sp
                    )
                )
            }

            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
fun SessionCard(
    title: String,
    platform: String,
    date: String,
    startTime: String,
    endTime: String? = null,
    status: String,
    orderCount: Int = 0,
    totalRevenue: Double = 0.0,
    onClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    // Nike: cards flat, rounded.none, elevation 0 per DESIGN.md. SessionCard reads like Nike editorial layout.
    Card(
        shape = RoundedCornerShape(0.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        modifier = modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        // Nike: no padding around content - elements touch edges
        Column(modifier = Modifier.fillMaxWidth()) {
            // Nike row: platform + status chip, same line
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.LiveTv,
                        contentDescription = null,
                        tint = if (status.equals("Berlangsung", ignoreCase = true)) Sale else MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = platform,
                        style = MaterialTheme.typography.titleMedium.copy( // heading-md equivalent
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    )
                }
                StatusChip(status = status)
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium.copy( // Nike heading-md = 16px
                    fontWeight = FontWeight.Bold
                ),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "${Formatters.formatDateIndonesia(date)} | $startTime WIB",
                style = MaterialTheme.typography.bodyMedium.copy( // body-medium
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 12.sp
                )
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Nike: HorizontalDivider hanya 1px hairline, sebagai pemisah saja
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            Spacer(modifier = Modifier.height(8.dp))

            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column {
                    Text(
                        text = "Total Omzet",
                        style = MaterialTheme.typography.labelMedium.copy( // Nike caption-md
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontSize = 10.sp
                        )
                    )
                    Text(
                        text = Formatters.formatRupiah(totalRevenue),
                        style = MaterialTheme.typography.titleMedium.copy( // Nike title-medium
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    )
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = "$orderCount pesanan",
                        style = MaterialTheme.typography.labelMedium.copy( // Nike caption-md
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontSize = 10.sp
                        )
                    )
                    Text(
                        text = "$orderCount item",
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontSize = 11.sp
                        )
                    )
                }
            }
        }
    }
}

@Composable
fun OrderCard(
    buyerName: String,
    productName: String,
    quantity: Int,
    totalPrice: Double,
    paymentStatus: String,
    orderStatus: String,
    sessionTitle: String? = null,
    onClick: () -> Unit = {},
    onQuickPaymentToggle: (() -> Unit)? = null,
    onPaymentStatusClick: (() -> Unit)? = null,
    onQuickStatusChange: (() -> Unit)? = null,
    onEdit: (() -> Unit)? = null,
    onDelete: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        modifier = modifier
            .fillMaxWidth()
            .border(1.dp, Hairline, RoundedCornerShape(16.dp))
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
            // Nike: buyer name + payment status row
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = buyerName,
                        style = MaterialTheme.typography.titleMedium.copy( // heading-md = 16px
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        ),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    StatusChip(status = paymentStatus)
                    onEdit?.let { IconButton(onClick = it) { Icon(Icons.Default.Edit, "Ubah pesanan") } }
                    onDelete?.let { IconButton(onClick = it) { Icon(Icons.Default.Delete, "Hapus pesanan", tint = MaterialTheme.colorScheme.error) } }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Nike: session title only if present, small label
            if (!sessionTitle.isNullOrEmpty()) {
                Text(
                    text = "Sesi: $sessionTitle",
                    style = MaterialTheme.typography.labelMedium.copy( // Nike caption-md
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 10.sp
                    )
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Nike: product name + price row (quantity @ harga)
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = productName,
                        style = MaterialTheme.typography.titleMedium.copy( // Nike title-medium
                            fontWeight = FontWeight.Medium
                        ),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = "${quantity}x @ ${Formatters.formatRupiah(if (quantity > 0) totalPrice / quantity else 0.0)}",
                        style = MaterialTheme.typography.bodyMedium.copy( // body-medium
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontSize = 11.sp
                        )
                    )
                }

                Text(
                    text = Formatters.formatRupiah(totalPrice),
                    style = MaterialTheme.typography.titleMedium.copy( // Nike title-medium
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Nike: status row with OrderChip
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "Status: ",
                        style = MaterialTheme.typography.labelMedium.copy( // Nike caption-md
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontSize = 10.sp
                        )
                    )
                    StatusChip(status = orderStatus)
                }

                if (onQuickPaymentToggle != null || onQuickStatusChange != null) {
                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        onQuickPaymentToggle?.let { action ->
                            OutlinedButton(onClick = action, modifier = Modifier.weight(1f)) { Text("Ubah Bayar") }
                        }
                        onQuickStatusChange?.let { action ->
                            OutlinedButton(onClick = action, modifier = Modifier.weight(1f)) { Text("Ubah Status") }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SummaryCard(
    title: String,
    value: String,
    icon: ImageVector,
    containerColor: Color = MaterialTheme.colorScheme.primaryContainer,
    contentColor: Color = MaterialTheme.colorScheme.onPrimaryContainer,
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(0.dp),          // DESIGN.md rounded.none = 0px
        colors = CardDefaults.cardColors(containerColor = containerColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),  // flat, no shadow
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(16.dp)
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(18.dp))   // rounded.sm = 18px for icon container
                    .background(contentColor.copy(alpha = 0.15f))
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = contentColor,
                    modifier = Modifier.size(24.dp)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = contentColor.copy(alpha = 0.8f),
                        fontSize = 13.sp
                    )
                )
                Text(
                    text = value,
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = contentColor
                    )
                )
            }
        }
    }
}
