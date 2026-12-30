
# AGENTS.md - Sellora API (repo 0015_API_Sellora)

Read this whole file before doing anything. The SRS is FINAL and cannot change, so the API must match it exactly. The project loses 50% of its grade if the implementation differs from the SRS.

## 1. Context
- Plain PHP REST API (no framework, do not introduce Laravel or any framework). PDO + MySQL 8, database name `sellora` (utf8mb4). Apache on Laragon (Windows), served from C:\laragon\www\0015_API_Sellora.
- The Android app (Kotlin, Jetpack Compose, Retrofit) calls it from the emulator at http://10.0.2.2/0015_API_Sellora/api/... All routes live under /api.
- Existing structure (keep it): index.php (router), config/database.php, helpers/response.php, helpers/jwt.php, middleware/auth.php, controllers/{auth,kategori,produk,sesi_live,pesanan,rekap,staf}.php.
- The app is Sellora: a tool for small sellers who sell through live streaming (TikTok or Shopee). Every order belongs to exactly one live session; stock is reduced automatically; revenue is summarized per live session.
- Owner: Bima Baraja (university student, final project). Mobile repo: 0015_Sellora. This repo: 0015_API_Sellora.

## 2. Rules for the agent
- Do only what the current message asks, then stop and report. Do not jump to other tasks.
- Never touch anything outside this API folder (not the Android app).
- Do not guess. Read the files, quote the relevant lines, and report real command output. Never say something works unless you ran a check that proves it. Never use the word "usually" about files you did not read.
- Keep changes minimal. Do not rewrite files wholesale. Show before/after lines for every change.
- Do not add endpoints or features outside this document. Remove endpoints that are not in the contract.
- Git: read-only commands are allowed (status, log, diff, show). Mutating git commands only when I explicitly say "execute the commit plan", and then: explicit paths in git add (never git add . or -A), one-line message exactly as planned, no trailers, no --author, no --date, never push/pull/fetch/reset/rebase/amend/checkout/merge/stash/tag, never change git config. Commit messages look like "Week N: ..." (Indonesian, short, varied).
- Security: PDO prepared statements only; passwords with password_hash (bcrypt); secrets (JWT secret, DB credentials) live in config/local.php which is gitignored, with config/local.example.php committed.
- Every response is JSON with header Content-Type: application/json, shaped {"success": true|false, "message": "...", "data": ...}. PHP notices, warnings, and stack traces must never appear in a response (display_errors off, log_errors on, E_ALL reported to the log).
- Code comments: short, Indonesian. User-facing messages: Indonesian, exactly as listed in section 7. No emojis anywhere.
- Windows environment. For shell checks use curl.exe or PowerShell; use "php -l <file>" for syntax checks.

## 3. Database (must equal SRS Appendix B)
- users: id INT AI PK; nama VARCHAR(100) NOT NULL; email VARCHAR(100) NOT NULL UNIQUE; password VARCHAR(255) NOT NULL (bcrypt hash); role ENUM('owner','staf') NOT NULL; created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP.
- kategori: id INT AI PK; nama_kategori VARCHAR(50) NOT NULL UNIQUE; deskripsi VARCHAR(255) NULL.
- produk: id INT AI PK; kategori_id INT NOT NULL FK -> kategori(id) ON DELETE RESTRICT; nama VARCHAR(100) NOT NULL; harga INT NOT NULL; stok INT NOT NULL; deskripsi TEXT NULL; foto VARCHAR(255) NULL; created_at DATETIME DEFAULT CURRENT_TIMESTAMP.
- sesi_live: id INT AI PK; user_id INT NOT NULL FK -> users(id) (RESTRICT); judul VARCHAR(100) NOT NULL; platform ENUM('TikTok','Shopee') NOT NULL; tanggal DATE NOT NULL; jam_mulai TIME NOT NULL; jam_selesai TIME NULL; status ENUM('Direncanakan','Berlangsung','Selesai') NOT NULL; catatan TEXT NULL.
- pesanan: id INT AI PK; sesi_live_id INT NOT NULL FK -> sesi_live(id) ON DELETE RESTRICT; produk_id INT NOT NULL FK -> produk(id) ON DELETE RESTRICT; user_id INT NULL FK -> users(id) ON DELETE SET NULL (the recorder); nama_pembeli VARCHAR(100) NOT NULL; jumlah INT NOT NULL; harga_satuan INT NOT NULL; total_harga INT NOT NULL; status_pembayaran ENUM('Belum Dibayar','Dibayar') NOT NULL DEFAULT 'Belum Dibayar'; status_pesanan ENUM('Baru','Dikemas','Dikirim','Selesai','Batal') NOT NULL DEFAULT 'Baru'; catatan TEXT NULL; created_at DATETIME DEFAULT CURRENT_TIMESTAMP.
- refresh_tokens: id INT AI PK; user_id INT NOT NULL FK -> users(id) ON DELETE CASCADE; token_hash VARCHAR(255) NOT NULL; expires_at DATETIME NOT NULL.
- There is NO "staf" table. Staff members are rows in users with role = 'staf'.
- The existing views view_omzet_per_sesi and view_produk_terlaris may stay only if they follow the revenue rules in section 6. Otherwise fix them or compute in queries.
- The schema (no data) is kept in database/sellora.sql.

## 4. Authentication and roles
- Roles: owner and staf. Public register creates role 'owner' only. Staff accounts are created only by an owner through /staf.
- Access token: JWT HS256, valid 15 minutes, payload includes user_id and role. Refresh token: random string, valid 7 days, stored only as a hash in refresh_tokens, rotated on every refresh (old row deleted, new row created).
- Every endpoint except auth/register, auth/login, auth/refresh, and auth/logout requires header "Authorization: Bearer <access token>". Missing token: 401. Invalid or expired token: 401. Role not allowed: 403 with message "Anda tidak memiliki akses". Role checks happen in the backend on every endpoint.
- auth/logout deletes the given refresh token and must work even if the access token has expired.
- Access: owner = everything. staf = GET kategori, GET produk, GET sesi-live, and GET/POST/PUT pesanan only. staf cannot DELETE pesanan, cannot manage kategori/produk/sesi-live/staf, and cannot read rekap.

## 5. Endpoint contract (all under /api; the router must also work when the app sits in a subfolder)
Success body: {"success":true,"message":"...","data":...}. Error body: {"success":false,"message":"..."} with HTTP 400, 401, 403, 404, or 500. Paginated lists (produk and pesanan, default limit 20, max 100, page from 1) return data = {"items":[...],"page":1,"total_pages":3}. All other lists return data = [...]. JSON keys are snake_case.

### Auth (public):
- POST auth/register {nama, email, password} -> data: user. Validation: nama required, email valid and unique, password min 8.
- POST auth/login {email, password} -> data: {access_token, refresh_token, user}
- POST auth/refresh {refresh_token} -> data: {access_token, refresh_token}
- POST auth/logout {refresh_token}
- user = {id, nama, email, role}

### Protected:
- kategori: GET kategori?search= | POST | PUT kategori/{id} | DELETE kategori/{id}. Object: {id, nama_kategori, deskripsi}. nama_kategori required, max 50, unique.
- produk: GET produk?search=&kategori_id=&page=&limit= | GET produk/{id} | POST | PUT produk/{id} | DELETE produk/{id}. Object: {id, kategori_id, nama_kategori, nama, harga, stok, deskripsi, foto}. nama required max 100, kategori required, harga integer > 0, stok integer >= 0.
- POST produk/{id}/foto (multipart, part name "foto") -> data: {foto}. Owner only. JPG or PNG only (check real MIME with finfo, not the extension), max 2 MB, saved in uploads/produk/<random>.<ext>, delete the old file when replaced. "foto" must be a root-relative path that already includes the subfolder (for example /0015_API_Sellora/uploads/produk/abc.jpg), so the app can build host + path. The uploads folder is gitignored except a .gitkeep.
- sesi-live: GET sesi-live?search=&platform=&status= | GET sesi-live/{id} | POST | PUT sesi-live/{id} | DELETE sesi-live/{id}. Object: {id, judul, platform, tanggal "yyyy-MM-dd", jam_mulai "HH:mm", jam_selesai, status, catatan, jumlah_pesanan, total_omzet}. judul required max 100, platform TikTok or Shopee, jam_selesai (if given) not earlier than jam_mulai. Newest date first. search = judul.
- pesanan: GET pesanan?search=&sesi_id=&status_pembayaran=&status_pesanan=&page=&limit= | GET pesanan/{id} | POST | PUT pesanan/{id} | DELETE pesanan/{id}. Object: {id, sesi_live_id, sesi_judul, produk_id, produk_nama, nama_pembeli, jumlah, harga_satuan, total_harga, status_pembayaran, status_pesanan, catatan, pencatat_nama, created_at}. Newest first. search = nama_pembeli. POST body: {sesi_live_id, produk_id, nama_pembeli, jumlah, catatan}. PUT body: {nama_pembeli, jumlah, catatan, status_pembayaran, status_pesanan}.
- staf (owner only): GET staf?search= | POST staf | PUT staf/{id} | DELETE staf/{id}. Object: {id, nama, email, role}. POST body {nama, email, password}. PUT body {nama, email, password optional}. Operates on users where role = 'staf'. Search matches nama or email.
- rekap (owner only): GET rekap/ringkasan -> {total_omzet, jumlah_pesanan, jumlah_sesi} | GET rekap/sesi -> [{sesi_live_id, judul, tanggal, omzet}] for the 10 most recent live sessions, ordered by tanggal ascending | GET rekap/produk-terlaris -> [{produk_id, nama, total_terjual}] top 5.
- There is no "file/rekap" endpoint. Remove it if present.

## 6. Business rules
- Revenue (omzet) = SUM(total_harga) of pesanan where status_pembayaran = 'Dibayar' AND status_pesanan <> 'Batal'. jumlah_pesanan in rekap excludes 'Batal'. Top products = SUM(jumlah) of pesanan that are not 'Batal'. Aggregates are computed in SQL (SUM, COUNT, GROUP BY).
- Create pesanan inside ONE database transaction: lock the product row (SELECT ... FOR UPDATE); if jumlah is greater than stok, fail with HTTP 400 and the stock message; store harga_satuan = current produk.harga and total_harga = harga_satuan * jumlah; subtract jumlah from produk.stok; set user_id from the token; initial status is 'Belum Dibayar' and 'Baru'. All or nothing.
- Update pesanan: produk_id and sesi_live_id can never change. If the current status_pesanan is 'Batal', reject with 400 "Pesanan yang dibatalkan tidak dapat diubah". If jumlah changes, adjust stock by the difference (reject with the stock message if there is not enough) and recompute total_harga with the STORED harga_satuan. If status_pesanan becomes 'Batal', add jumlah back to produk.stok in the same transaction.
- Delete pesanan: owner only. If status_pesanan is not 'Batal', return jumlah to stock first, in the same transaction.
- Delete kategori is blocked if any produk uses it. Delete produk is blocked if any pesanan uses it. Delete sesi_live is blocked if it has any pesanan. Check first and return the messages in section 7 (also treat MySQL FK error 1451 as a fallback).
- Staf (/staf): works only on users with role 'staf'. Passwords are hashed. PUT password is optional (empty means unchanged). An owner cannot delete their own account, and /staf can never edit or delete an owner account. Deleting a staf keeps their pesanan (user_id becomes NULL).
- sesi_live list and detail include jumlah_pesanan (count excluding 'Batal') and total_omzet (omzet rule above).
- Pagination: total_pages = ceil(total / limit), minimum 1.
- Refresh token lookup: store sha256(token) in refresh_tokens.token_hash so it can be looked up directly, and compare with hash_equals.

## 7. Exact server messages (Indonesian)
- "Email sudah terdaftar" (400), "Email atau password salah" (401), "Anda tidak memiliki akses" (403)
- "Kategori masih dipakai oleh produk" (400), "Produk sudah dipakai pada pesanan" (400), "Sesi live sudah memiliki pesanan" (400)
- "Stok tidak cukup (tersisa X)" (400, X is the remaining stock)
- "Pesanan yang dibatalkan tidak dapat diubah" (400), "Foto harus JPG atau PNG dan maksimal 2 MB" (400), "Data tidak ditemukan" (404)
- Other validation errors: short Indonesian messages naming the field (for example "Nama wajib diisi").
- "Belum ada data" and "Tidak dapat terhubung ke server" are app-side messages, not API messages.

## 8. Routing requirements
- The router must strip the base folder, so /0015_API_Sellora/api/auth/login is handled as api/auth/login. Use dirname($_SERVER['SCRIPT_NAME']) and also strip a leading /index.php.
- .htaccess must send every request that is not a real file or folder to index.php, and must pass the Authorization header to PHP (HTTP_AUTHORIZATION).
- Match specific routes before generic ones (produk/{id}/foto before produk/{id}). {id} must be digits only. Unknown route: JSON 404. Wrong HTTP method on a known route: JSON 405. OPTIONS requests: 200 with CORS headers.
- Do not leave debugging output, echo, or var_dump in any file.

## 9. Definition of done
- php -l passes for every .php file.
- The database equals section 3 (six tables, no "staf" table) and database/sellora.sql contains the schema only, no data.
- Every endpoint in section 5 behaves as described, and no endpoint outside it exists.
- No secrets are committed (config/local.php and uploads are gitignored).
- README.md exists in Indonesian (setup in Laragon, database import, endpoint list, weekly progress, endpoint status).
- Real curl.exe results are saved in docs/API_TEST.md.
