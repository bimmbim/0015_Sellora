package com.bimabaraja.sellora.ui.theme

import androidx.compose.ui.graphics.Color

// Nike Design System (DESIGN.md) - Monochrome + semantic accents
// Pure black, pure white, single soft surface gray

// Nike Core - 95% of chrome surface
val InkBlack = Color(0xFF111111)       // Nike Black - primary CTA, text, active elements
val PureWhite = Color(0xFFFFFFFF)       // Pure White - background, text on dark
val SoftCloud = Color(0xFFF5F5F5)       // Soft Cloud - product staging, secondary surfaces

// Nike Neutral Grays (text hierarchy)
val Charcoal = Color(0xFF39393B)        // Slightly softer body text
val Ash = Color(0xFF4B4B4D)             // Disabled secondary border
val Mute = Color(0xFF707072)            // Secondary metadata, category subtitles
val Stone = Color(0xFF9E9EA0)           // Inverse secondary text on dark

// Nike Hairlines
val Hairline = Color(0xFFCACACB)        // 1px dividers
val HairlineSoft = Color(0xFFE5E5E5)    // Inset shadow under sticky bars

// Nike Semantic Accents (sparse use)
val Sale = Color(0xFFD30005)            // Discounted price, "% off", LIVE indicator
val SaleDeep = Color(0xFF780700)        // Sale hover/pressed
val Success = Color(0xFF007D48)         // Confirmation, in-stock
val SuccessBright = Color(0xFF1EAA52)   // Inverse success on dark
val Info = Color(0xFF1151FF)            // Informational badge
val InfoDeep = Color(0xFF0034E3)        // Pressed info state

// Nike Editorial Accents (very sparing, chips/dots/tiles only)
val AccentPink = Color(0xFFED1AA0)
val AccentPinkSoft = Color(0xFFFFB0DD)
val AccentPurpleSoft = Color(0xFFBEAFFD)
val AccentPurplePale = Color(0xFFD6D1FF)
val AccentTeal = Color(0xFF0A7281)
val AccentPinkDeep = Color(0xFF4C012D)

// Light Mode (Nike: Soft Cloud bg, Ink Black text)
val LightBackground = SoftCloud
val LightSurface = PureWhite
val LightOnSurface = InkBlack
val LightSurfaceVariant = HairlineSoft
val LightOnSurfaceVariant = Mute

// Dark Mode (Nike: Ink Black bg, Pure White text)
val DarkBackground = InkBlack
val DarkSurface = Charcoal
val DarkOnSurface = PureWhite
val DarkSurfaceVariant = Ash
val DarkOnSurfaceVariant = Stone
