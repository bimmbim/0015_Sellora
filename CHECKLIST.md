# Sellora Compliance Checklist

Evidence must include a source file/line and a test result before status becomes `OK`.

## SRS requirements

| ID | Requirement | Status | Evidence / test |
|---|---|---|---|
| REQ-AUT-01 | Register Owner with name, email, password, confirmation | NEEDS MANUAL TEST | |
| REQ-AUT-02 | Validate email, duplicate email, password length, confirmation | NEEDS MANUAL TEST | |
| REQ-AUT-03 | Store passwords as bcrypt hashes | OK | controllers/auth.php:28,51; live register/login request passed |
| REQ-AUT-04 | Return 15-minute access and 7-day refresh tokens | OK | helpers/jwt.php:5-6,18-23; live login returned JWT and refresh token |
| REQ-AUT-05 | Invalid credentials show exact Indonesian message | NEEDS MANUAL TEST | |
| REQ-AUT-06 | Store access token, refresh token, and role in DataStore | NEEDS MANUAL TEST | |
| REQ-AUT-07 | Send Bearer access token on protected requests | NEEDS MANUAL TEST | |
| REQ-AUT-08 | Refresh expired access token and redirect on failed refresh | NEEDS MANUAL TEST | |
| REQ-AUT-09 | Delete server refresh token and local token data on logout | NEEDS MANUAL TEST | |
| REQ-AUT-10 | Role-specific menus for Owner and Staff | NEEDS MANUAL TEST | |
| REQ-AUT-11 | Backend checks roles and app shows exact 403 message | NEEDS MANUAL TEST | |
| REQ-AUT-12 | Staff accounts only created by Owner through Staff Management | NEEDS MANUAL TEST | |
| REQ-KAT-01 | Create validated category | NEEDS MANUAL TEST | |
| REQ-KAT-02 | Sorted category list and category details | NEEDS MANUAL TEST | |
| REQ-KAT-03 | Case-insensitive category search | NEEDS MANUAL TEST | |
| REQ-KAT-04 | Update category with add validation rules | NEEDS MANUAL TEST | |
| REQ-KAT-05 | Confirm category deletion and reject referenced categories | NEEDS MANUAL TEST | |
| REQ-KAT-06 | Only Owner can add, update, and delete categories | NEEDS MANUAL TEST | |
| REQ-PRD-01 | Owner creates product including optional photo | NEEDS MANUAL TEST | |
| REQ-PRD-02 | Validate product fields, price, stock, and category | NEEDS MANUAL TEST | |
| REQ-PRD-03 | Product list displays required fields with 20 records per page | NEEDS MANUAL TEST | |
| REQ-PRD-04 | Product details screen | NEEDS MANUAL TEST | |
| REQ-PRD-05 | Product name search and category filter | NEEDS MANUAL TEST | |
| REQ-PRD-06 | Owner updates all product data including photo | NEEDS MANUAL TEST | |
| REQ-PRD-07 | Confirm product deletion and reject ordered products | NEEDS MANUAL TEST | |
| REQ-PRD-08 | Owner mutation access; Staff view/search only | NEEDS MANUAL TEST | |
| REQ-SLV-01 | Create validated live session | NEEDS MANUAL TEST | |
| REQ-SLV-02 | Validate live session fields and time order | NEEDS MANUAL TEST | |
| REQ-SLV-03 | Use exact live-session status values | NEEDS MANUAL TEST | |
| REQ-SLV-04 | Newest live-session list and details | NEEDS MANUAL TEST | |
| REQ-SLV-05 | Session order count, revenue, and order list | NEEDS MANUAL TEST | |
| REQ-SLV-06 | Live-session search and platform/status filters | NEEDS MANUAL TEST | |
| REQ-SLV-07 | Owner updates all live-session data | NEEDS MANUAL TEST | |
| REQ-SLV-08 | Confirm session deletion and reject sessions with orders | NEEDS MANUAL TEST | |
| REQ-SLV-09 | Owner mutation access; Staff view/search only | NEEDS MANUAL TEST | |
| REQ-PSN-01 | Create order with required fields and validation | NEEDS MANUAL TEST | |
| REQ-PSN-02 | Reject insufficient stock with exact message | NEEDS MANUAL TEST | |
| REQ-PSN-03 | Preserve unit price and calculate total price | NEEDS MANUAL TEST | |
| REQ-PSN-04 | Atomic stock reduction and order creation transaction | OK | controllers/pesanan.php:3; live POST order request succeeded |
| REQ-PSN-05 | Exact initial payment and order statuses | NEEDS MANUAL TEST | |
| REQ-PSN-06 | Exact payment and order status values | NEEDS MANUAL TEST | |
| REQ-PSN-07 | Newest order list/details with 20 records per page | NEEDS MANUAL TEST | |
| REQ-PSN-08 | Buyer/session/payment/order filters | NEEDS MANUAL TEST | |
| REQ-PSN-09 | Update allowed order fields only | NEEDS MANUAL TEST | |
| REQ-PSN-10 | Adjust stock by quantity difference atomically | NEEDS MANUAL TEST | |
| REQ-PSN-11 | Restore stock on cancellation and prevent repeat changes | NEEDS MANUAL TEST | |
| REQ-PSN-12 | Owner-only confirmed deletion with stock restoration | NEEDS MANUAL TEST | |
| REQ-PSN-13 | Owner and Staff create/view/search/update; Staff cannot delete | NEEDS MANUAL TEST | |
| REQ-STF-01 | Owner creates Staff with validated unique credentials | NEEDS MANUAL TEST | |
| REQ-STF-02 | Staff list and details | NEEDS MANUAL TEST | |
| REQ-STF-03 | Staff name/email search | NEEDS MANUAL TEST | |
| REQ-STF-04 | Update Staff name/email and reset password | NEEDS MANUAL TEST | |
| REQ-STF-05 | Confirm Staff deletion and preserve historical orders | NEEDS MANUAL TEST | |
| REQ-STF-06 | Prevent self-deletion and Staff access to Staff menu | NEEDS MANUAL TEST | |
| REQ-REK-01 | Revenue uses paid, non-cancelled orders | NEEDS MANUAL TEST | |
| REQ-REK-02 | Display total revenue, orders, and sessions | NEEDS MANUAL TEST | |
| REQ-REK-03 | Compose bar chart for 10 newest sessions | NEEDS MANUAL TEST | |
| REQ-REK-04 | Display five best-selling non-cancelled products | NEEDS MANUAL TEST | |
| REQ-REK-05 | Backend aggregation queries calculate recaps | OK | controllers/rekap.php:6-16; live recap requests succeeded |
| REQ-REK-06 | Owner-only recap access | NEEDS MANUAL TEST | |
| REQ-FIL-01 | Select product photos from gallery | NEEDS MANUAL TEST | |
| REQ-FIL-02 | JPG/PNG and maximum 2 MB photo validation | NEEDS MANUAL TEST | |
| REQ-FIL-03 | Display stored photos in list and details | NEEDS MANUAL TEST | |
| REQ-FIL-04 | Export correctly named session CSV with required contents | NEEDS MANUAL TEST | |
| REQ-FIL-05 | Store export locally and show success/error message | NEEDS MANUAL TEST | |
| REQ-FIL-06 | List and preview exported files from local storage | NEEDS MANUAL TEST | |

## Pedoman.md requirements

| Ref | Requirement | Status | Evidence / test |
|---|---|---|---|
| PED-01 | Individual project | NEEDS MANUAL TEST | |
| PED-02 | Project unique between students | NEEDS MANUAL TEST | |
| PED-03 | No late submission | NEEDS MANUAL TEST | |
| PED-04 | Attend scheduled presentation | NEEDS MANUAL TEST | |
| PED-05 | Explain absence if presentation missed | NEEDS MANUAL TEST | |
| PED-06 | No academic misconduct | NEEDS MANUAL TEST | |
| PED-07 | Use Jetpack Compose; other UI technology gets zero | OK | app/src/main/java/.../ui; compileDebugKotlin and assembleDebug passed |
| PED-08 | Use assigned final-project theme | NEEDS MANUAL TEST | |
| PED-09 | Align project with SRS | NEEDS MANUAL TEST | |
| PED-10 | At least one weekly GitHub progress update in README with commit | NEEDS MANUAL TEST | |
| PED-11 | Repository name follows `4LastDigitsOfStudentID_ProjectName` | NEEDS MANUAL TEST | |
| PED-12 | Minimum 30 commits | OK | git history contains 36 Android commits; repository inspection |
| PED-13 | Multiple branches allowed | NEEDS MANUAL TEST | |
| PED-14 | Login and registration | NEEDS MANUAL TEST | |
| PED-15 | JWT access and refresh tokens | NEEDS MANUAL TEST | |
| PED-16 | Role-based authorization | NEEDS MANUAL TEST | |
| PED-17 | Navigation Compose only | OK | ui/navigation/NavGraph.kt; compileDebugKotlin passed |
| PED-18 | MVVM state management | OK | ui/*/*ViewModel.kt; compileDebugKotlin passed |
| PED-19 | At least four connected dynamic data entities displayed | NEEDS MANUAL TEST | |
| PED-20 | At least five full CRUDS features for local entities and API data | NEEDS MANUAL TEST | |
| PED-21 | REST API JSON requests/parsing | OK | data/remote/ApiService.kt; live API requests passed |
| PED-22 | MySQL database; no Room | OK | backend PDO/schema.sql; API live requests passed |
| PED-23 | Save and read local files | OK | data/local/FileStorage.kt; compileDebugKotlin passed |
| PED-24 | Mature Jetpack Compose UI/UX | NEEDS MANUAL TEST | |
| PED-25 | Project ready and running for presentation | NEEDS MANUAL TEST | |
| PED-26 | README feature status updated throughout development | NEEDS MANUAL TEST | |


