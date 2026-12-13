# Day 9 — Spring Security

Ba ví dụ được tách thành ba project Maven độc lập theo tài liệu bài giảng. Các project dùng Spring Boot 4.1.1 và Spring Security 7.1.x. Tài liệu ghi Java 26; môi trường hiện có Java 21 nên `java.version` được đặt là 21 để vẫn chạy được trên máy này.

## Chạy từng ví dụ

Mở terminal tại thư mục ví dụ cần chạy, rồi dùng `mvn spring-boot:run`:

| Ví dụ | Thư mục | Trang mở | Đăng nhập mẫu |
|---|---|---|---|
| 1 — Login bằng email, Role và MapStruct | `example1-security7-email-login` | `http://localhost:8091` | admin@example.test / Admin@123; user@example.test / User@123 |
| 2 — Login bằng username hoặc email, hiện hồ sơ ở header | `example2-custom-login` | `http://localhost:8092` | admin01 / Admin@123; user01 / User@123 |
| 3 — Đăng ký OTP, forgot password, CRUD User/Product | `example3-shop-security-otp` | `http://localhost:8093` | admin / Admin@123; user01 / User@123 |

Ví dụ 1 và 2 dùng H2 mặc định. Ví dụ 3 cũng chạy H2 mặc định; có cấu hình SQL Server riêng trong `application-sqlserver.properties`. Dữ liệu H2 được tạo tại thư mục `data` của từng project.

### Ví dụ 3: OTP và dịch vụ ngoài

Mặc định `EMAIL_MODE=console`: mã OTP được in vào terminal để có thể thực hành mà chưa cần cấu hình hộp thư. Mặc định `STORAGE_MODE=local`: ảnh lưu trong `uploads/`. Để gửi email thật, cấu hình `MAIL_HOST`, `MAIL_PORT`, `MAIL_USERNAME`, `MAIL_PASSWORD`, đặt `EMAIL_MODE=smtp`. Để dùng Cloudinary, cấu hình `CLOUDINARY_CLOUD_NAME`, `CLOUDINARY_API_KEY`, `CLOUDINARY_API_SECRET`, đặt `STORAGE_MODE=cloudinary`.

Không đưa `.env` hoặc mật khẩu thật lên Git. Mỗi ví dụ có README riêng và `.env.example` chỉ chứa cấu hình mẫu.
