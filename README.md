# Mini Management System - Quản Lý Voucher Khuyến Mãi

Hệ thống được thiết kế để hỗ trợ doanh nghiệp quản lý các chiến dịch phát hành voucher khuyến mãi, quản lý danh sách người dùng và theo dõi chi tiết lịch sử sử dụng. Dự án được xây dựng theo tư duy thiết kế phần mềm hiện đại, tuân thủ chặt chẽ các nguyên tắc của **Clean Architecture** và **Domain-Driven Design (DDD)** nhằm đảm bảo tính mở rộng, dễ bảo trì và tách biệt hoàn toàn giữa Core Logic và Framework.

---

## Tính năng nổi bật

### 1. Quản lý Voucher (Voucher Module)
- **Quản lý toàn diện:** Hỗ trợ thêm mới, cập nhật thông tin, xóa và xem danh sách các mã khuyến mãi.
- **Tìm kiếm thông minh:** Tìm kiếm voucher theo mã code (hỗ trợ tìm kiếm tương đối không phân biệt hoa/thường).
- **Validation chặt chẽ:** Đảm bảo tính toàn vẹn dữ liệu từ tầng DTO đến Domain (Mã không trùng, % giảm giá từ 1-100, ngày hết hạn phải lớn hơn hiện tại, số lượng hợp lệ).

### 2. Quản lý Người dùng (User Module)
- **Lưu trữ khách hàng:** Đăng ký người dùng mới vào hệ thống với các thông tin cơ bản.
- **Kiểm soát dữ liệu:** Validate định dạng email chuẩn và đảm bảo tính duy nhất của email trên toàn hệ thống.

### 3. Nghiệp vụ Sử dụng Voucher (Usage Logic)
- **Business Logic chuyên sâu:** Xử lý nghiệp vụ lõi an toàn thông qua UseCase. Hệ thống kiểm tra đồng thời nhiều điều kiện khắt khe trước khi cấp phép:
  - User và Voucher phải tồn tại.
  - Voucher phải trong trạng thái `ACTIVE`.
  - Voucher chưa hết hạn.
  - Số lượng Voucher (Quantity) phải > 0.
- **Transaction Safety:** Tự động trừ số lượng voucher và ghi nhận lịch sử giao dịch trong cùng một Transaction, chống thất thoát dữ liệu.

---

## Công nghệ sử dụng & Kiến trúc

### Backend (Clean Architecture / N-Layered)
- **Ngôn ngữ:** Java 21
- **Framework:** Spring Boot (Web, Data JPA, Validation)
- **Kiến trúc:** Clean Architecture (Domain, Application/UseCase, Infrastructure, Web/Controller).
- **Mapping:** MapStruct (Chuyển đổi dữ liệu an toàn giữa DTO - Domain - Entity).
- **Database:** MySQL.
- **Xử lý lỗi:** Global Exception Handler tập trung, trả về API Response đồng nhất.

### Frontend (Giao diện người dùng)
- **Framework:** ReactJS.
- **Styling:** Tailwind CSS (Responsive & Modern UI).
- **Routing & HTTP:** React Router DOM, Axios.
- **UI Components:** Lucide React (Icons), React-Hot-Toast (Thông báo nổi).

---

## Kiến trúc dữ liệu (Database Schema)

- `users`: Lưu trữ thông tin tài khoản (id, full_name, email, phone, created_at).
- `vouchers`: Quản lý danh mục khuyến mãi (id, code, discount_percent, quantity, expired_date, status, created_at).
- `voucher_usages`: Bảng lưu vết giao dịch (id, user_id, voucher_id, used_at) với khóa ngoại liên kết.

---
## Giao diện ứng dụng (Screenshots)

|                                           Voucher Management                                            |
| :------------------------------------------------------------------------------------------------------: |
| ![VoucherManagementTab ](https://github.com/methaihuy1505/voucher-management/blob/main/images/VoucherManagementTab.png) |

|                                              User Management                                                |
| :--------------------------------------------------------------------------------------------------------------------: |
| ![UserManagementTab](https://github.com/methaihuy1505/voucher-management/blob/main/images/UserManagementTab.png) |

|                                              Usage History                                                 |
| :--------------------------------------------------------------------------------------------------------------------: |
| ![UsageHistoryTab](https://github.com/methaihuy1505/voucher-management/blob/main/images/UsageHistoryTab.png) |
---
## Hướng dẫn cài đặt và chạy dự án (Local)

### 1. Yêu cầu hệ thống
- Java Development Kit (JDK 17 trở lên)
- Maven
- Node.js (Phiên bản LTS)
- MySQL Server

### 2. Thiết lập Database
1. Sử dụng công cụ quản lý DB (MySQL Workbench/DBeaver) chạy lệnh sau để tạo schema:
   ```sql
   CREATE DATABASE voucher_mangement_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   ```
2. Mở file src/main/resources/application.properties ở phía Backend và cấu hình kết nối:
    ```properties
    spring.datasource.url=jdbc:mysql://localhost:3306/voucher_mangement_db
    spring.datasource.username=root
    spring.datasource.password=your_password
    spring.jpa.hibernate.ddl-auto=update
    ```
*(Lưu ý: Spring Data JPA sẽ tự động generate các bảng dựa trên Entity, không cần chạy file SQL thủ công).*

### 3. Khởi chạy Backend (Spring Boot)
1. Mở terminal tại thư mục gốc chứa source code Java.
2. Build và tải dependencies:
   ```bash
   mvn clean install
   ```
3. Chạy ứng dụng:
   ```bash
   mvn spring-boot:run
   ```
*(Server Backend sẽ khởi chạy tại `http://localhost:8080`)*

### 4. Khởi chạy Frontend (React Vite)
1. Mở terminal tại thư mục chứa source code Frontend.
2. Cài đặt các thư viện cần thiết:
   ```bash
   npm install
   ```
3. Chạy server phát triển:
   ```bash
   npm run dev
   ```
*(Truy cập giao diện quản trị tại đường dẫn được Vite cấp, thường là `http://localhost:5173`)*

---

## Danh sách API (Endpoints)

| Phân hệ | Method | Endpoint | Mô tả |
| :--- | :--- | :--- | :--- |
| **Vouchers** | `GET` | `/api/vouchers` | Lấy danh sách toàn bộ voucher. |
| | `GET` | `/api/vouchers/search?code={txt}` | Tìm kiếm voucher theo mã code. |
| | `POST` | `/api/vouchers` | Tạo mới một voucher. |
| | `PUT` | `/api/vouchers/{id}` | Cập nhật thông tin voucher (trừ mã code). |
| | `DELETE` | `/api/vouchers/{id}` | Xóa một voucher khỏi hệ thống. |
| **Users** | `GET` | `/api/users` | Lấy danh sách người dùng. |
| | `POST` | `/api/users` | Đăng ký người dùng mới. |
| **Usages** | `POST` | `/api/voucher-usages` | Xử lý logic sử dụng voucher. |
| | `GET` | `/api/voucher-usages` | Xem toàn bộ lịch sử cấp phát/sử dụng. |

---

## Tác giả

[methaihuy1505](https://github.com/methaihuy1505)