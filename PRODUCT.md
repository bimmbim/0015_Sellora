# Product

<!-- impeccable:product-schema 1 -->

## Platform

android

## Users

Primary users are Indonesian UMKM sellers who sell through live streaming on platforms such as TikTok and Shopee. They use Sellora while conducting or reviewing a live session to record orders accurately, keep stock current, and understand sales results. The product supports two roles: Owner, with full access, and Staf, with access to operational features including Produk, Live, Pesanan, and Profil.

## Product Purpose

Sellora is an Android application for managing orders and revenue for live-selling sellers. It replaces error-prone manual notes with structured order entry linked to live sessions, automatic stock reduction, and omzet recaps. Success means sellers can capture live-selling orders reliably, maintain accurate stock, and review revenue and best-selling products per session.

## Positioning

Sellora is a focused live-selling operations tool whose distinctive mechanism is linking each manually entered order to a live session while automatically reducing stock and producing session-level omzet and best-seller recaps. It does not directly integrate with TikTok or Shopee, process payments, integrate shipping services, or broadcast/display live video.

## Operating Context

Sellers manually enter orders from live-stream comments during or after sessions on TikTok or Shopee. Orders are associated with a Sesi Live, products and categories are maintained in the app, payment and shipping statuses are managed manually, and owners review rekap omzet and products terlaris after a session. CSV exports and locally stored files support review and sharing outside the app.

## Capabilities and Constraints

- Authentication with login/register and JWT-based session handling.
- CRUD management for Kategori, Produk, Sesi Live, Pesanan, and (for Owner) Staf.
- Product search, pagination, category filtering, and product photo selection/upload.
- Order validation against available stock, stock reduction, quick status actions, pagination, filtering, and export.
- Rekap omzet with session summaries, charts, and best-selling products.
- Local file handling for photos and CSV exports.
- Backend is a separate REST API backed by MySQL; the Android client uses Retrofit, OkHttp, and Gson.
- Architecture is MVVM with StateFlow and UiState, using a single Navigation Compose NavHost.
- UI copy, menu names, statuses, and errors are Indonesian.
- Monetary values are Indonesian Rupiah represented as whole numbers without decimals.
- Direct marketplace integration, payment gateway, shipping integration, live video broadcasting/display, and multi-store separation are outside scope.

## Brand Commitments

- Product name: Sellora.
- Native Android implementation using Kotlin, Jetpack Compose, and Material 3.
- Existing brand palette: indigo-purple `#5B3DF5` and coral `#FF6B6B`, supported by high-contrast black, white, and soft-gray neutrals.
- Existing UI direction emphasizes minimal chrome and clear data presentation.

## Evidence on Hand

- `README.md`: product description, technology stack, feature status, UI commitments, and run instructions.
- `SRS_Untuk_Sellora.md`: formal scope, user classes, requirements, constraints, and terminology.
- Working Android source under `app/src/main/java/com/bimabaraja/sellora/` with authentication, repositories, feature screens, navigation, and theme files.
- Existing debug APK at `app/build/outputs/apk/debug/app-debug.apk`.
- No external marketplace, payment, shipping, or live-video integration evidence is present; these remain out of scope.

## Product Principles

1. Capture live-selling orders reliably at the moment they are received.
2. Keep stock and revenue trustworthy through automatic, linked calculations.
3. Make session performance understandable without requiring manual spreadsheets.
4. Respect the distinction between Owner oversight and Staf operations.
5. Keep the workflow practical for Indonesian UMKM sellers working during live commerce.

## Accessibility & Inclusion

The app is a native Android product and should preserve Android/Material accessibility expectations. Specific additional user needs or formal accessibility standards have not been established.
