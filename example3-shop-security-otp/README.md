# Ví dụ 3 — Shop, Spring Security, OTP

Ứng dụng Spring Boot 4.1.1 / Spring Security 7, Thymeleaf Layout Dialect, MapStruct, JPA, H2 (mặc định) và tùy chọn SQL Server. Mã nguồn tách Entity, DTO, Mapper, Repository, Service và Controller.

## Chạy local

Yêu cầu Java 21+ và Maven 3.9+.

```powershell
cd D:\WEB\Exercise_day9\example3-shop-security-otp
mvn spring-boot:run
```

Mở `http://localhost:8093`. H2 console tại `/h2-console` (JDBC URL `jdbc:h2:file:./data/day9example3`, user `sa`, mật khẩu để trống).

Tài khoản dữ liệu mẫu:

| Role | Username | Mật khẩu |
|---|---|---|
| ADMIN | `admin` | `Admin@123` |
| USER | `user01` | `User@123` |

## Các chức năng

- Đăng ký user, lưu mật khẩu BCrypt, OTP đăng ký hết hạn sau 5 phút, giới hạn 5 lần nhập và gửi lại mã.
- Đăng nhập username/email bằng Spring Security form login và session; logout hủy session.
- Quên mật khẩu: gửi OTP, xác nhận OTP, đặt mật khẩu mới.
- ADMIN: tìm kiếm/phân trang CRUD User, chọn role, kích hoạt tài khoản, xem số product mỗi user.
- User: CRUD/search/pagination sản phẩm của mình. ADMIN xem và quản lý sản phẩm mọi user. Giá/ảnh/mô tả và quan hệ Product → User.
- Upload ảnh bằng Cloudinary khi bật cấu hình; local mode lưu trong `uploads/` để chạy không cần tài khoản Cloudinary.

### OTP và email

Mặc định `EMAIL_MODE=console`; OTP sẽ xuất hiện ở terminal nơi chạy ứng dụng, không gửi mail thật. Muốn gửi email thật, đặt `EMAIL_MODE=smtp`, `MAIL_HOST`, `MAIL_PORT`, `MAIL_USERNAME`, `MAIL_PASSWORD`, `MAIL_FROM`. Không dùng mật khẩu email cá nhân thông thường; nếu SMTP cần app password thì dùng app password riêng.

### Ảnh local / Cloudinary

Mặc định `STORAGE_MODE=local`. Để dùng Cloudinary, đặt `STORAGE_MODE=cloudinary` và `CLOUDINARY_CLOUD_NAME`, `CLOUDINARY_API_KEY`, `CLOUDINARY_API_SECRET`. Không commit `.env` hoặc bất kỳ bí mật nào; `.env.example` chỉ có giá trị giả.

### SQL Server tùy chọn

Tạo database với script `src/main/resources/database/Day9Example3.sql`, rồi chạy:

```powershell
$env:DB_URL='jdbc:sqlserver://localhost:1433;databaseName=Day9Example3;encrypt=true;trustServerCertificate=true'
$env:DB_USERNAME='sa'
$env:DB_PASSWORD='your-local-password'
mvn spring-boot:run '-Dspring-boot.run.profiles=sqlserver'
```

Schema được Hibernate cập nhật bằng `ddl-auto=update`. H2 vẫn là mặc định để người chấm có thể chạy ngay.
