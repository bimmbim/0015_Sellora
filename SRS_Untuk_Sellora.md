# Software Requirement Specification (SRS)
# Sellora

**Application for Order Management and Revenue Recap for Live-Selling Sellers**

**Author:** Bima Baraja  
**Student ID:** 20240140015  
**Program:** Information Technology  
**University:** Universitas Muhammadiyah Yogyakarta

| Document Information | Details |
|---|---|
| Document ID | SOFTWARE REQUIREMENT SPECIFICATION-v1.0 |
| Version Number | 1.0 |
| Issue Date | 5 December 2026 |
| Classification | Public |

---

## Copyright Notice

© Bima Baraja, 2026

**All Rights Reserved**

The information in this document is the property of Bima Baraja. No part of this document may be copied, stored in a retrieval system, or transmitted in any form, whether mechanically, by photocopying, recording, or by any other means, without prior written permission from the author. Under the law, copying also includes translation into another language or format.

The information in this document may change at any time without notice and does not create any contractual obligation. The author reserves the right to modify the products or services described in this document at any time without notice. This document was created as part of the final project assignment for the Mobile Application Development course.

## Revision History

| Date | Version | Description | Author(s) |
|---|---:|---|---|
| 25/11/2026 | 0.1 | Draft Version | Bima Baraja |
| 03/12/2026 | 0.2 | Adjustments to the requirement for two repositories (mobile and API) and README progress from meetings 9 through 16 | Bima Baraja |
| 04/12/2026 | 0.3 | Creation of the use case diagram and ERD in Visual Paradigm | Bima Baraja |
| 05/12/2026 | 1.0 | Final version: backend framework established (PHP and MySQL), performance targets relaxed, and Appendix C updated | Bima Baraja |

## Review

| Reviewed By (Customer) | Signature | Date |
|---|---|---|
|  |  |  |

A reviewer's signature indicates a recommendation to accept this document.

## Sign-Off

| Prepared By | Acknowledged By |
|---|---|
| **Bima Baraja** | (............................................) |
| Title: Student | Title: Course Lecturer |
| Universitas Muhammadiyah Yogyakarta | Universitas Muhammadiyah Yogyakarta |
| Date: | Date: |

| Accepted By | Accepted By |
|---|---|
| (............................................) | (............................................) |
| Title: Lecturer | Title: Lecturer |
| Universitas Muhammadiyah Yogyakarta | Universitas Muhammadiyah Yogyakarta |
| Date: | Date: |

---

## Table of Contents

1. [Introduction](#1-introduction)
    - 1.1 Purpose
    - 1.2 Document Conventions
    - 1.3 Intended Audience and Reading Suggestions
    - 1.4 Project Scope
    - 1.5 References
    - 1.6 Acronyms and Abbreviations
2. [Overall Description](#2-overall-description)
    - 2.1 Product Perspective
    - 2.2 Product Features
    - 2.3 User Classes and Characteristics
    - 2.4 Operating Environment
    - 2.5 Design and Implementation Constraints
    - 2.6 User Documentation
    - 2.7 Assumptions and Dependencies
3. [System Features](#3-system-features)
    - 3.1 Authentication and Authorization
    - 3.2 Category Management
    - 3.3 Product Management
    - 3.4 Live Session Management
    - 3.5 Order Management
    - 3.6 Staff Management
    - 3.7 Revenue Recap and Best-Selling Products
    - 3.8 Local File Storage
4. [External Interface Requirements](#4-external-interface-requirements)
    - 4.1 User Interfaces
    - 4.2 Hardware Interfaces
    - 4.3 Software Interfaces
    - 4.4 Communications Interfaces
5. [Other Nonfunctional Requirements](#5-other-nonfunctional-requirements)
    - 5.1 Performance Requirements
    - 5.2 Safety Requirements
    - 5.3 Security Requirements
    - 5.4 Software Quality Attributes
6. [Other Requirements](#6-other-requirements)
7. [Appendix A: Glossary](#appendix-a-glossary)
8. [Appendix B: Analysis Models](#appendix-b-analysis-models)
9. [Appendix C: Issues List](#appendix-c-issues-list)

---

# 1. Introduction

## 1.1 Purpose

This document is the Software Requirement Specification (SRS) for Sellora application version 1.0. Sellora is an Android application designed to help MSMEs (Micro, Small, and Medium Enterprises) that sell through live streaming (TikTok or Shopee) record orders from the comment section and recap revenue for each live session.

This SRS describes the entire application, consisting of the Android application (Jetpack Compose), a self-developed REST API, and a MySQL database. This document is used as a project development reference, and the final project must be aligned with its contents.

## 1.2 Document Conventions

- This document follows the SRS template provided by the course lecturer, using Calibri font, size 11 pt, for the document body, with black text.
- Each feature in Chapter 3 has a priority of High, Medium, or Low. The feature priority also applies to all requirements within that feature.
- Each requirement is assigned a unique code in the format `REQ-XXX-NN`, where `XXX` is the feature abbreviation (for example, AUT for authentication) and `NN` is the sequence number.
- The word **“must”** means the requirement is mandatory. The word **“may”** means it is permitted but not mandatory.
- UI text, menu names, status values, and error messages are written exactly as shown in the application (Indonesian). English meanings in parentheses are explanations only.
- "Staff" in this document refers to the `staf` role.
- Monetary values use Indonesian Rupiah and are written as whole numbers without decimals.

## 1.3 Intended Audience and Reading Suggestions

The intended readers of this document are:

- **Course lecturer and examiners:** to assess the project's compliance with the design.
- **Developer (the author):** as a reference when developing the application, backend, and database.
- **Testers or test users:** to understand the features that must be available during the demo.

Chapter 1 contains the introduction. Chapter 2 contains the general product description. Chapter 3 contains the system features and their detailed requirements. Chapter 4 contains interface requirements. Chapter 5 contains nonfunctional requirements. Chapter 6 contains other requirements, while the appendices contain the glossary, analysis models, and issue list.

Suggested reading order: lecturers only need to read Chapters 1, 2, and 3. The developer should read all chapters, and Appendix B is used when creating the database.

## 1.4 Project Scope

Sellora helps live-selling sellers who currently record orders manually, which can cause orders to be missed, stock records to become inaccurate, and revenue for each live session to remain unknown. With Sellora, every order is recorded and linked to one live session, stock is automatically reduced, and the store owner can view revenue per session and the best-selling products.

Project objectives:

- Provide organized live-selling order recording linked to live sessions.
- Calculate stock and revenue automatically from order data.
- Meet the requirements of the 2026 Mobile Application Development Final Project Guidelines.

The following are outside the scope of Sellora:

- Direct integration with TikTok or Shopee. Orders are entered manually.
- Payment gateway. Payment status is changed manually by the user.
- Shipping service integration. Shipping status is managed manually.
- Broadcasting or displaying live-streaming video.
- Separation of data between stores (multi-store).

## 1.5 References

- 2026 Mobile Application Development Final Project Guidelines (document from the course lecturer).
- Software Requirement Specification Document template (document from the course lecturer).
- Additional information from the course lecturer: submission of GitHub links, naming of the mobile and API repositories, and README progress updates from Meeting 9 through Meeting 16.
- Android Developers, Jetpack Compose, <https://developer.android.com/compose>
- Square, Retrofit, <https://square.github.io/retrofit/>
- IETF, RFC 7519: JSON Web Token (JWT), <https://datatracker.ietf.org/doc/html/rfc7519>

## 1.6 Acronyms and Abbreviations

| Abbreviation | Full Form |
|---|---|
| SRS | Software Requirement Specification |
| MSME | Micro, Small, and Medium Enterprise |
| API | Application Programming Interface |
| REST | Representational State Transfer |
| JSON | JavaScript Object Notation |
| JWT | JSON Web Token |
| MVVM | Model-View-ViewModel |
| CRUDS | Create, Read, Update, Delete, Search |
| UI | User Interface |
| CSV | Comma-Separated Values |
| REQ | Requirement |

# 2. Overall Description

## 2.1 Product Perspective

Sellora is a new, standalone product, not a replacement for or continuation of another product. Its system uses a client-server architecture with three main components:

```text
Android Application                  Self-developed REST API             MySQL Database
(Jetpack Compose, MVVM)       →      (JSON, JWT)                  →      Stores all data
Displays screens and                  Processes business rules
receives user input                   and access rights
                              ←                                  ←
```

The Android application does not connect directly to the database. All data is sent through the REST API. The application does not use Room. The Android application and REST API are stored in two separate GitHub repositories (see Section 2.5).

## 2.2 Product Features

Summary of the main features (details are provided in Chapter 3):

- Authentication and authorization: registration, login, token refresh, logout, and role-based access restrictions.
- Category Management (CRUDS).
- Product Management (CRUDS), including stock and product photos.
- Live Session Management (CRUDS).
- Order Management (CRUDS) with automatic stock reduction.
- Staff Management (CRUDS).
- Revenue recap per live session and best-selling products.
- Local file storage: product photos and exported live-session recaps.

## 2.3 User Classes and Characteristics

| User Class | Description | Access Rights | Priority |
|---|---|---|---|
| Owner | Store owner or live-selling seller. Uses the application daily, is reasonably familiar with Android phones, and does not need technical expertise. | All features: categories, products, live sessions, orders, staff, recaps, and recap files. | Main user (prioritized) |
| Staff | Sales assistant who records orders during live sessions. Needs a fast and simple screen. | View and search products and live sessions, and create, view, and update orders. | Supporting user |

## 2.4 Operating Environment

- **Application:** Android 8.0 (API 26) or later, developed using Android Studio, Kotlin, and Jetpack Compose.
- **Backend:** Self-developed PHP-based REST API running on a laptop or server.
- **Database:** MySQL 8.x.
- **Network:** The device and server must be connected (Wi-Fi or mobile data).

## 2.5 Design and Implementation Constraints

- The UI must use Jetpack Compose only, without XML layouts. Screen navigation must use Navigation Compose only.
- The architecture must use MVVM, with state management separated from the UI.
- The database must be at least MySQL. Room Database is prohibited.
- The application must make requests to and parse JSON from the self-developed REST API.
- Authentication uses JWT (access token) and refresh token.
- Two separate GitHub repositories are required: the mobile repository named `0015_Sellora` (Android application) and the API repository named `0015_API_Sellora` (REST API and MySQL database), following the formats `4NIMBelakang_NamaProject` and `4NIMBelakang_API_NamaProject`.
- Development must be recorded through gradual commits (at least 30 commits according to the guidelines). Weekly progress must be written in the README from Meeting 9 through Meeting 16, and feature status must be updated throughout development.
- The project must be completed individually and must align with this SRS.
- All displayed data must come from the REST API and database, not be hardcoded directly in the application code.

## 2.6 User Documentation

- `README.md` in the mobile repository contains the application description, instructions for running the application, weekly progress (Meetings 9 through 16), and feature status.
- `README.md` in the API repository contains instructions for running the backend, database configuration, the list of endpoints, weekly progress, and endpoint status.
- A brief application user guide (one PDF file) for the Owner and Staff.

## 2.7 Assumptions and Dependencies

- Users manually record orders based on comments on TikTok or Shopee live streams. Sellora does not read data from those platforms.
- Payments are made outside the application, and users change the payment status themselves.
- One order contains one product with a specified quantity.
- Sellora is used by one store. All Owner and Staff accounts share the same data.
- The backend server and database must be running while the application is in use, including during the demo.
- Stock accuracy depends on the accuracy of user input.
- The application depends on the Retrofit, OkHttp, DataStore, and Coil libraries, as well as MySQL.

# 3. System Features

System features are organized by main service. Features 3.2 through 3.6 are the five features with full CRUDS operations (Create, Read, Update, Delete, Search).

## 3.1 Authentication and Authorization

### 3.1.1 Description and Priority

**Priority: High.** This feature allows users to register as an Owner, log in, extend their session using a refresh token, log out, and have their access restricted according to their role (Owner or Staff).

### 3.1.2 Stimulus/Response Sequences

- The user fills in the Register form (name, email, password, password confirmation) and presses **Daftar** (Register). The system validates the data, creates an account with the Owner role, displays a success message, and opens the Login screen.
- The user enters an email and password and presses **Masuk** (Log In). The system checks the credentials, returns an access token and refresh token, and opens the main screen according to the user's role.
- The access token expires while the application is sending a request. The application automatically requests a new token using the refresh token and retries the request without requiring any action from the user.
- The user presses **Keluar** (Log Out). The system deletes the refresh token on the server and the tokens on the device, then opens the Login screen.

### 3.1.3 Functional Requirements

- **REQ-AUT-01:** The application must provide a Register form to create an account with the Owner role. The required input data are name, email, password, and password confirmation.
- **REQ-AUT-02:** The system must validate that the email has a valid format and is not already registered, the password is at least 8 characters long, and the password confirmation matches the password. If the email is already registered, display the message **“Email sudah terdaftar”** (Email already registered).
- **REQ-AUT-03:** Passwords must be stored in the database as a hash (bcrypt), not as plain text.
- **REQ-AUT-04:** If the email and password are correct, the system must return an access token (valid for 15 minutes) and a refresh token (valid for 7 days).
- **REQ-AUT-05:** If the email or password is incorrect, the system must display the message **“Email atau password salah”** (Incorrect email or password) without specifying which part is incorrect.
- **REQ-AUT-06:** The application must store the access token, refresh token, and user role in the device's local storage (DataStore).
- **REQ-AUT-07:** Every request to a protected endpoint must include the access token in the Authorization header using the Bearer format.
- **REQ-AUT-08:** If the server rejects the access token because it has expired, the application must automatically request a new token from the refresh endpoint. If the refresh token is also invalid or expired, the user must be redirected to the Login screen.
- **REQ-AUT-09:** When logging out, the system must delete the refresh token on the server and the token data on the device.
- **REQ-AUT-10:** The application must display menus according to the user's role. The Owner sees all menus. Staff can only see the **Pesanan** (Orders) menu, Product list, Live Session list, and **Profil** (Profile).
- **REQ-AUT-11:** The backend must check the user's role at every endpoint and must not rely only on the UI. If access is not permitted, the server returns status 403 and the application displays **“Anda tidak memiliki akses”** (You do not have access).
- **REQ-AUT-12:** Staff accounts must not be created through Register. Staff accounts can only be created by the Owner through the Staff Management feature (3.6).

## 3.2 Category Management

### 3.2.1 Description and Priority

**Priority: Medium.** The Owner groups products into categories (for example, Clothing, Accessories, and Food). This feature has full CRUDS operations.

### 3.2.2 Stimulus/Response Sequences

- The Owner opens the **Kategori** (Categories) menu. The system displays the category list.
- The Owner types in the search field. The system displays categories whose names match.
- The Owner presses **Tambah** (Add), fills in the form, and presses **Simpan** (Save). The system saves the data and updates the list.
- The Owner selects a category and presses **Ubah** (Edit) or **Hapus** (Delete). For deletion, the system requests confirmation first.

### 3.2.3 Functional Requirements

- **REQ-KAT-01:** Create: The Owner must be able to add a category with a name (required, maximum 50 characters, and must not be the same as another category) and a description (optional).
- **REQ-KAT-02:** Read: The system must display a category list sorted by name, as well as the details of one category.
- **REQ-KAT-03:** Search: The system must be able to search for categories by name, without distinguishing between uppercase and lowercase letters.
- **REQ-KAT-04:** Update: The Owner must be able to change a category's name and description using the same validation rules as when adding a category.
- **REQ-KAT-05:** Delete: The Owner must be able to delete a category after confirmation. If the category is still used by a product, deletion is rejected with the message **“Kategori masih dipakai oleh produk”** (Category is still being used by a product).
- **REQ-KAT-06:** Only the Owner may add, update, and delete categories.

## 3.3 Product Management

### 3.3.1 Description and Priority

**Priority: High.** The Owner manages products sold during live sessions, including price, stock, category, and photo. This feature has full CRUDS operations. Staff can only view and search for products.

### 3.3.2 Stimulus/Response Sequences

- The user opens the **Produk** (Products) menu. The system displays a product list containing a thumbnail, name, category, price, and stock.
- The user types a product name or selects a category filter. The system filters the list.
- The Owner presses **Tambah** (Add), fills in the form, selects a photo from the gallery, and presses **Simpan** (Save). The system saves the product and displays it in the list.
- The Owner changes product data (for example, adds stock) and presses **Simpan** (Save), or presses **Hapus** (Delete) and confirms.

### 3.3.3 Functional Requirements

- **REQ-PRD-01:** Create: The Owner must be able to add a product with a name, category, price, stock, description (optional), and photo (optional).
- **REQ-PRD-02:** Validation: The name is required and has a maximum length of 100 characters, a category must be selected, the price must be an integer greater than 0, and stock must be an integer greater than or equal to 0.
- **REQ-PRD-03:** Read: The system must display a product list with photo, name, category, price, and stock. The list displays 20 records per page.
- **REQ-PRD-04:** Read: The system must display the details of one product.
- **REQ-PRD-05:** Search: The system must be able to search for products by name and filter them by category.
- **REQ-PRD-06:** Update: The Owner must be able to change all product data, including stock and photo.
- **REQ-PRD-07:** Delete: The Owner must be able to delete a product after confirmation. If the product has already been used in an order, deletion is rejected with the message **“Produk sudah dipakai pada pesanan”** (Product has already been used in an order).
- **REQ-PRD-08:** Only the Owner may add, update, and delete products. Staff may only view and search for products.

## 3.4 Live Session Management

### 3.4.1 Description and Priority

**Priority: High.** A live session is the central point for recording orders in Sellora. Every order is linked to one live session. This feature has full CRUDS operations. Staff can only view and search for live sessions.

### 3.4.2 Stimulus/Response Sequences

- The user opens the **Live** menu. The system displays the list of live sessions, starting with the newest.
- The user types a title or selects platform and status filters. The system filters the list.
- The Owner presses **Tambah** (Add), fills in the session form, and presses **Simpan** (Save).
- The user opens a session. The system displays the session details, order summary, and list of orders in that session.

### 3.4.3 Functional Requirements

- **REQ-SLV-01:** Create: The Owner must be able to add a live session with a title, platform (TikTok or Shopee), date, start time, end time (optional), status, and notes (optional).
- **REQ-SLV-02:** Validation: The title, platform, date, and start time are required. The title has a maximum length of 100 characters. If an end time is provided, it must not be earlier than the start time.
- **REQ-SLV-03:** Live session status values are `Direncanakan` (Planned), `Berlangsung` (Ongoing), or `Selesai` (Completed).
- **REQ-SLV-04:** Read: The system must display a list of live sessions sorted from the newest date and the details of one session.
- **REQ-SLV-05:** Session details must display the number of orders, the total revenue of that session, and the list of orders within it.
- **REQ-SLV-06:** Search: The system must be able to search for live sessions by title and filter them by platform and status.
- **REQ-SLV-07:** Update: The Owner must be able to change all live session data, including status.
- **REQ-SLV-08:** Delete: The Owner must be able to delete a live session after confirmation. If the session already has orders, deletion is rejected with the message **“Sesi live sudah memiliki pesanan”** (Live session already has orders).
- **REQ-SLV-09:** Only the Owner may add, update, and delete live sessions. Staff may only view and search for live sessions.

## 3.5 Order Management

### 3.5.1 Description and Priority

**Priority: High.** Users (Owner or Staff) record orders from buyers during a live session. Product stock is automatically reduced when an order is created. This feature has full CRUDS operations.

### 3.5.2 Stimulus/Response Sequences

- The user opens the **Pesanan** (Orders) menu or a live session's details, then presses **Tambah Pesanan** (Add Order).
- The user selects a live session and product, enters the buyer's name and quantity, then presses **Simpan** (Save). The system checks stock, calculates the total price, reduces stock, and saves the order.
- If the quantity exceeds the available stock, the system rejects the order and displays the remaining stock.
- The user changes the payment status or order status. The system saves the changes.
- The user cancels an order. The system restores the product stock.
- The user types a buyer's name in the search field or uses a filter. The system filters the order list.

### 3.5.3 Functional Requirements

- **REQ-PSN-01:** Create: The user must be able to add an order with a live session (required), product (required), buyer name (required, maximum 100 characters), quantity (integer with a minimum value of 1), and notes (optional).
- **REQ-PSN-02:** If the order quantity is greater than the product stock, the system must reject the order with the message **“Stok tidak cukup (tersisa X)”** (Insufficient stock (X remaining)).
- **REQ-PSN-03:** The system must store the product's unit price when the order is created and calculate the total price as unit price multiplied by quantity. Future changes to the product price must not change existing orders.
- **REQ-PSN-04:** Stock reduction and order storage must occur within one database transaction, so both succeed together or fail together.
- **REQ-PSN-05:** The initial payment status is `Belum Dibayar` (Unpaid), and the initial order status is `Baru` (New).
- **REQ-PSN-06:** Payment status values are `Belum Dibayar` (Unpaid) or `Dibayar` (Paid). Order status values are `Baru` (New), `Dikemas` (Packed), `Dikirim` (Shipped), `Selesai` (Completed), or `Batal` (Cancelled).
- **REQ-PSN-07:** Read: The system must display an order list (newest first, 20 records per page) and the details of one order.
- **REQ-PSN-08:** Search: The system must be able to search for orders by buyer name and filter them by live session, payment status, and order status.
- **REQ-PSN-09:** Update: The user must be able to change the buyer name, quantity, notes, payment status, and order status. The product and live session linked to an order cannot be changed. To replace either one, the order must be cancelled and a new order must be created.
- **REQ-PSN-10:** If the quantity is changed, the system must adjust stock by the difference and still reject the change if stock is insufficient.
- **REQ-PSN-11:** If the order status is changed to `Batal` (Cancelled), the system must restore the product stock by the order quantity. An order that has already been set to `Batal` cannot be changed again.
- **REQ-PSN-12:** Delete: Only the Owner may delete an order after confirmation. If the order is not yet `Batal`, the stock must be restored first.
- **REQ-PSN-13:** The Owner and Staff may create, view, search, and update orders. Staff may not delete orders.

## 3.6 Staff Management

### 3.6.1 Description and Priority

**Priority: Medium.** The Owner creates and manages Staff accounts that help record orders. This feature has full CRUDS operations and can only be accessed by the Owner.

### 3.6.2 Stimulus/Response Sequences

- The Owner opens the **Staf** (Staff) menu. The system displays the list of Staff accounts.
- The Owner types a name or email in the search field. The system filters the list.
- The Owner presses **Tambah** (Add), enters a name, email, and initial password, then presses **Simpan** (Save). The Staff account can be used to log in.
- The Owner changes the data or deletes a Staff account after confirmation.

### 3.6.3 Functional Requirements

- **REQ-STF-01:** Create: The Owner must be able to create a Staff account with a name, email (unique), and initial password of at least 8 characters. The account role is automatically set to Staff.
- **REQ-STF-02:** Read: The system must display the list and details of Staff accounts.
- **REQ-STF-03:** Search: The system must be able to search for Staff by name or email.
- **REQ-STF-04:** Update: The Owner must be able to change a Staff member's name and email, and reset the Staff member's password.
- **REQ-STF-05:** Delete: The Owner must be able to delete a Staff account after confirmation. Orders previously recorded by that Staff member remain stored.
- **REQ-STF-06:** The Owner may not delete their own account through this menu. Staff may not open the **Staf** (Staff) menu.

## 3.7 Revenue Recap and Best-Selling Products

### 3.7.1 Description and Priority

**Priority: High.** This feature displays revenue and sales summaries calculated automatically from order data. This feature can only be accessed by the Owner.

### 3.7.2 Stimulus/Response Sequences

- The Owner opens the **Rekap** (Recap) menu. The system displays total revenue, number of orders, and number of live sessions.
- The system displays a bar chart of revenue per live session and a list of best-selling products.
- If there is no data, the system displays the message **“Belum ada data”** (No data available).

### 3.7.3 Functional Requirements

- **REQ-REK-01:** Revenue is calculated from the total prices of orders whose payment status is `Dibayar` (Paid) and whose order status is not `Batal` (Cancelled).
- **REQ-REK-02:** The recap must display total revenue, number of orders (excluding `Batal` orders), and number of live sessions.
- **REQ-REK-03:** The recap must display revenue per live session in a bar chart for a maximum of the 10 most recent live sessions, drawn using Jetpack Compose.
- **REQ-REK-04:** The recap must display the 5 best-selling products based on the quantity sold from orders that are not `Batal`.
- **REQ-REK-05:** Recap calculations must be performed in the backend using aggregation queries (`SUM`, `COUNT`, `GROUP BY`), not in the application.
- **REQ-REK-06:** Only the Owner may open the **Rekap** (Recap) menu.

## 3.8 Local File Storage

### 3.8.1 Description and Priority

**Priority: High.** The application stores and reads files on the device, namely product photos from the gallery and exported live-session recap files.

### 3.8.2 Stimulus/Response Sequences

- The Owner presses **Pilih Foto** (Select Photo) in the product form. The system opens the photo picker, then the selected photo appears as a preview and is sent to the server when the product is saved.
- The Owner opens a live session's details and presses **Ekspor Rekap** (Export Recap). The system creates a CSV file, saves it on the device, and displays a success message along with the file name.
- The Owner opens the **File Rekap** (Recap Files) menu. The system displays a list of exported files, and selecting a file displays its contents.

### 3.8.3 Functional Requirements

- **REQ-FIL-01:** The application must be able to select product photos from the device gallery.
- **REQ-FIL-02:** Photos must be in JPG or PNG format with a maximum size of 2 MB. If the requirements are not met, an error message is displayed and the photo is not uploaded.
- **REQ-FIL-03:** Stored product photos must appear in the product list and product details.
- **REQ-FIL-04:** The Owner must be able to export the recap of one live session to a CSV file named `rekap_sesi_[id]_[tanggal].csv`. Its contents are the list of orders (buyer name, product, quantity, total price, status) and the session's total revenue.
- **REQ-FIL-05:** The exported file must be stored in the device's local storage, and the application must display a success message along with the file name. If the export fails, an error message is displayed.
- **REQ-FIL-06:** The **File Rekap** (Recap Files) menu must display a list of exported files (name and date) read from local storage, and display the contents of the selected file.

# 4. External Interface Requirements

## 4.1 User Interfaces

The interface is built entirely with Jetpack Compose using Material 3. The main navigation uses bottom navigation with the **Produk** (Products), **Live**, **Pesanan** (Orders), **Rekap** (Recap), and **Profil** (Profile) menus. The screen list is as follows:

| No. | Screen | User |
|---:|---|---|
| 1 | Login and Register | All |
| 2 | Product list and form | Owner (manage), Staff (view) |
| 3 | Category list and form | Owner |
| 4 | Live Session list and form, Live Session details | Owner (manage), Staff (view) |
| 5 | Order list, form, and details | Owner and Staff |
| 6 | Staff list and form | Owner |
| 7 | Recap (summary, chart, best-selling products) | Owner |
| 8 | Recap Files (list and preview) | Owner |
| 9 | Profile and Logout | All |

Standards followed on all screens:

- Each form displays a validation message near the incorrect field.
- Every delete action requests confirmation through a dialog.
- A loading indicator is displayed while the application waits for a server response.
- Success or failure messages are displayed through snackbars in Indonesian.
- Empty lists display a message instead of a blank screen.

## 4.2 Hardware Interfaces

- The application runs on an Android smartphone (Android 8.0 or later).
- The application uses the device gallery and storage to select photos and save recap files. No other special hardware is required.

## 4.3 Software Interfaces

- Android SDK (minimum API 26), Kotlin, Jetpack Compose, and Navigation Compose.
- Retrofit and OkHttp for requests and JSON parsing, including an interceptor for tokens.
- DataStore for storing tokens, and Coil for displaying images.
- MySQL 8.x as the database, accessed only by the REST API.

REST API endpoint list (prefix: `/api`):

| Method | Endpoint | Function | Access |
|---|---|---|---|
| POST | `/auth/register` | Register Owner | Public |
| POST | `/auth/login` | Login | Public |
| POST | `/auth/refresh` | Request a new access token | Public |
| POST | `/auth/logout` | Delete refresh token | Logged in |
| GET | `/kategori?search=` | List and search categories | Owner, Staff |
| GET | `/kategori/:id` | Category details | Owner, Staff |
| POST, PUT, DELETE | `/kategori`, `/kategori/:id` | Add, update, and delete categories | Owner |
| GET | `/produk?search=&kategori_id=&page=` | List and search products | Owner, Staff |
| GET | `/produk/:id` | Product details | Owner, Staff |
| POST, PUT, DELETE | `/produk`, `/produk/:id` | Add, update, and delete products | Owner |
| POST | `/produk/:id/foto` | Upload product photo | Owner |
| GET | `/sesi-live?search=&platform=&status=` | List and search live sessions | Owner, Staff |
| GET | `/sesi-live/:id` | Live session details | Owner, Staff |
| POST, PUT, DELETE | `/sesi-live`, `/sesi-live/:id` | Add, update, and delete live sessions | Owner |
| GET | `/pesanan?search=&sesi_id=&status=&page=` | List and search orders | Owner, Staff |
| GET | `/pesanan/:id` | Order details | Owner, Staff |
| POST, PUT | `/pesanan`, `/pesanan/:id` | Add and update orders | Owner, Staff |
| DELETE | `/pesanan/:id` | Delete an order | Owner |
| GET | `/staf?search=` | List and search Staff | Owner |
| GET | `/staf/:id` | Staff details | Owner |
| POST, PUT, DELETE | `/staf`, `/staf/:id` | Add, update, and delete Staff | Owner |
| GET | `/rekap/ringkasan` | Total revenue, orders, and sessions | Owner |
| GET | `/rekap/sesi` | Revenue per live session | Owner |
| GET | `/rekap/produk-terlaris` | 5 best-selling products | Owner |

## 4.4 Communications Interfaces

- The application and server communicate using the HTTP protocol (HTTPS if the server is hosted), with JSON as the data format.
- Photo uploads use the `multipart/form-data` format.
- The Authorization header uses the format `Bearer [access token]` for all protected endpoints.
- The server uses standard HTTP status codes: 200 and 201 for success, 400 for invalid input, 401 for not logged in or an invalid token, 403 for access denied, 404 for data not found, and 500 for a server error.
- If the device is not connected to the server, the application displays the message **“Tidak dapat terhubung ke server”** (Unable to connect to the server) and provides a **Coba Lagi** (Try Again) button.

# 5. Other Nonfunctional Requirements

## 5.1 Performance Requirements

- List screens (products, live sessions, orders) are targeted to appear in approximately 3 seconds on a Wi-Fi network for up to 100 records.
- Login is targeted to complete in approximately 3 seconds on a Wi-Fi network.
- The Recap screen is targeted to appear in approximately 5 seconds on a Wi-Fi network.
- Long lists are displayed with pagination (20 records) so that the application does not become heavy.
- The time values above are targets and have not yet been measured in the completed application.

## 5.2 Safety Requirements

- Actions that delete data must request confirmation.
- Product stock must not have a negative value.
- Cancelling or deleting an order must restore stock to keep the data correct.
- Data that is referenced by other data (for example, a product that already has orders) must not be deleted.

## 5.3 Security Requirements

- Passwords are stored as bcrypt hashes.
- Refresh tokens are stored in the database as hashes and deleted during logout.
- Access rights are checked in the backend at every endpoint.
- All input is validated in the application and in the backend. Database queries use prepared statements to prevent SQL injection.
- Database credentials and JWT secret keys are stored in a configuration file (environment) and are not committed to GitHub.
- Uploaded files must be JPG or PNG and have a maximum size of 2 MB.

## 5.4 Software Quality Attributes

- **Usability:** Screens are simple, forms are easy to fill in, and recording one order can be completed in a few steps. Ease of use is prioritized over visual completeness.
- **Reliability:** The application must not crash during the demo of the main flow, and network errors must be handled with clear messages.
- **Maintainability:** The code uses MVVM, a neat folder structure, and consistent naming.
- **Testability:** Each requirement has a unique code so that it can be tested individually.
- **Portability:** The application runs on Android 8.0 and later.

# 6. Other Requirements

- **Database:** The database schema is provided in Appendix B. Relationships between tables use foreign keys.
- **Language:** All text in the application uses Indonesian.
- **Number format:** Rupiah values are displayed with a thousands separator, for example, `Rp125.000`.
- **Version control:** Development is recorded in two GitHub repositories (mobile and API) through gradual commits, and the README in both repositories is updated every week from Meeting 9 through Meeting 16.
- **Legal:** This project is created for educational purposes and does not process payment transactions.

# Appendix A: Glossary

| Term | Meaning |
|---|---|
| Live Session | One selling activity through live streaming on TikTok or Shopee that is recorded in Sellora. |
| Owner | The store owner who has full access to the application. |
| Staff | An account created by the Owner to help record orders. |
| Order | A purchase record for one product by one buyer in one live session. |
| Revenue | The total price of orders that have been paid and have not been cancelled. |
| Best-Selling Product | The product with the highest quantity sold from orders that have not been cancelled. |
| Access Token | A short-lived JWT token (15 minutes) sent with every request to prove that the user is logged in. |
| Refresh Token | A longer-lived token (7 days) used to request a new access token. |
| Role | The user's role (Owner or Staff), which determines access rights. |
| CRUDS | Create, Read, Update, Delete, and Search operations on data. |
| MVVM | An architectural pattern that separates the display (View), logic and state (ViewModel), and data (Model). |
| Hash | The result of one-way scrambling of a password or token so that its original content cannot be read. |

# Appendix B: Analysis Models

This appendix contains Sellora's analysis models: the use case diagram, entity relationship diagram (ERD), table definitions, and access-rights matrix.

## B.1 Use Case Diagram

**Figure B.1 – Sellora Use Case Diagram** (text version)

System boundary: **Sistem Sellora**. Actors: **Owner** and **Staf** (Staff).

| Use case (label in diagram) | Meaning | Owner | Staf |
|---|---|:---:|:---:|
| Ekspor dan Lihat File Rekap | Export and view recap files | Yes | No |
| Lihat Rekap Omzet dan Produk Terlaris | View revenue recap and best-selling products | Yes | No |
| Kelola Staf (CRUDS) | Manage staff | Yes | No |
| Hapus Pesanan | Delete orders | Yes | No |
| Catat, Lihat, Cari, dan Ubah Pesanan | Record, view, search, and update orders | Yes | Yes |
| Lihat dan Cari Sesi Live | View and search live sessions | No | Yes |
| Kelola Sesi Live (CRUDS) | Manage live sessions | Yes | No |
| Lihat dan Cari Produk | View and search products | No | Yes |
| Kelola Produk (CRUDS) | Manage products | Yes | No |
| Kelola Kategori (CRUDS) | Manage categories | Yes | No |
| Login dan Logout | Log in and log out | Yes | Yes |
| Register | Register | Yes | No |

The table shows the lines drawn in the diagram. Owner has no direct line to "Lihat dan Cari Sesi Live" or "Lihat dan Cari Produk"; Owner's access to these is part of the CRUDS use cases (see the access rights matrix).

## B.2 Entity Relationship Diagram

**Figure B.2 – Sistem Sellora ERD** (text version). Column details for each table are in B.3.

| Parent (one) | Child (many) | Foreign key | Label in diagram | On delete | Parent is |
|---|---|---|---|---|---|
| `users` | `sesi_live` | `sesi_live.user_id` | membuat (creates) | not stated | required |
| `users` | `pesanan` | `pesanan.user_id` (NULL) | mencatat (records) | SET NULL | optional |
| `users` | `refresh_tokens` | `refresh_tokens.user_id` | memiliki (has) | CASCADE | required |
| `kategori` | `produk` | `produk.kategori_id` | mengelompokkan (groups) | RESTRICT | required |
| `produk` | `pesanan` | `pesanan.produk_id` | dipesan (is ordered) | RESTRICT | required |
| `sesi_live` | `pesanan` | `pesanan.sesi_live_id` | memiliki pesanan (has orders) | RESTRICT | required |

Each parent row can have zero or many child rows.

## B.3 Table Definitions

### `users` Table

| Attribute | Type | Description |
|---|---|---|
| `id` | INT | Primary key, auto increment |
| `nama` | VARCHAR(100) | Required |
| `email` | VARCHAR(100) | Required, unique |
| `password` | VARCHAR(255) | Bcrypt hash |
| `role` | ENUM('owner','staf') | User role |
| `created_at` | DATETIME | Creation time |

### `kategori` Table

| Attribute | Type | Description |
|---|---|---|
| `id` | INT | Primary key, auto increment |
| `nama_kategori` | VARCHAR(50) | Required, unique |
| `deskripsi` | VARCHAR(255) | Optional |

### `produk` Table

| Attribute | Type | Description |
|---|---|---|
| `id` | INT | Primary key, auto increment |
| `kategori_id` | INT | Foreign key to `kategori` (RESTRICT) |
| `nama` | VARCHAR(100) | Required |
| `harga` | INT | Greater than 0 |
| `stok` | INT | 0 or greater |
| `deskripsi` | TEXT | Optional |
| `foto` | VARCHAR(255) | Photo location, optional |
| `created_at` | DATETIME | Creation time |

### `sesi_live` Table

| Attribute | Type | Description |
|---|---|---|
| `id` | INT | Primary key, auto increment |
| `user_id` | INT | Foreign key to `users` (session creator) |
| `judul` | VARCHAR(100) | Required |
| `platform` | ENUM('TikTok','Shopee') | Required |
| `tanggal` | DATE | Required |
| `jam_mulai` | TIME | Required |
| `jam_selesai` | TIME | Optional |
| `status` | ENUM('Direncanakan','Berlangsung','Selesai') | Session status |
| `catatan` | TEXT | Optional |

### `pesanan` Table

| Attribute | Type | Description |
|---|---|---|
| `id` | INT | Primary key, auto increment |
| `sesi_live_id` | INT | Foreign key to `sesi_live` (RESTRICT) |
| `produk_id` | INT | Foreign key to `produk` (RESTRICT) |
| `user_id` | INT | Foreign key to `users`, order recorder (SET NULL) |
| `nama_pembeli` | VARCHAR(100) | Required |
| `jumlah` | INT | Minimum 1 |
| `harga_satuan` | INT | Product price when the order was created |
| `total_harga` | INT | `harga_satuan` multiplied by `jumlah` |
| `status_pembayaran` | ENUM('Belum Dibayar','Dibayar') | Initial value: Belum Dibayar |
| `status_pesanan` | ENUM('Baru','Dikemas','Dikirim','Selesai','Batal') | Initial value: Baru |
| `catatan` | TEXT | Optional |
| `created_at` | DATETIME | Creation time |

### `refresh_tokens` Table

| Attribute | Type | Description |
|---|---|---|
| `id` | INT | Primary key, auto increment |
| `user_id` | INT | Foreign key to `users` (CASCADE) |
| `token_hash` | VARCHAR(255) | Refresh token hash |
| `expires_at` | DATETIME | Expiration time |

**Access rights matrix**

| Function | Owner | Staff |
|---|---:|---:|
| Register | Yes | No |
| Login, refresh token, and logout | Yes | Yes |
| Manage categories (CRUDS) | Yes | No |
| View and search products | Yes | Yes |
| Add, update, and delete products | Yes | No |
| View and search live sessions | Yes | Yes |
| Add, update, and delete live sessions | Yes | No |
| Add, view, search, and update orders | Yes | Yes |
| Delete orders | Yes | No |
| Manage Staff (CRUDS) | Yes | No |
| Revenue recap and best-selling products | Yes | No |
| Export and view recap files | Yes | No |

# Appendix C: Issues List

| No. | Issue | Status |
|---:|---|---|
| 1 | REST API backend framework | Decided: PHP + MySQL / REST API (as implemented in repository `0015_API_Sellora`) |
| 2 | Where to run the backend during the demo (laptop or hosting) | Own laptop |
| 3 | Separation of data between stores (multi-store) | Outside the scope of version 1.0 |
| 4 | Export format other than CSV (for example, PDF) | CSV for the time being |
| 5 | Minimum number of commits for the API repository (per repository or total) | Clarified: Minimum 30 commits for the Mobile repository (`0015_Sellora`). The API repository (`0015_API_Sellora`) has no minimum commit limit. |
| 6 | Repository visibility (public or private) when submitting links | Clarified: The Mobile and API repositories must be Public (open to the public) when the lecturer collects the submission links. |
| 7 | Matching numbers and error messages in the SRS with the application code (tokens, pagination, best-selling products, chart, photos, CSV file name, error messages) | To be done after implementation is complete |

---

**End of Document**