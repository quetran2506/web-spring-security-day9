# Ví dụ 1 — Đăng nhập bằng Email, Role và MapStruct

Theo phần Ví dụ 1 trong tài liệu Spring Security 7: biểu mẫu đăng nhập tùy chỉnh dùng email, mật khẩu BCrypt, thông tin người dùng hiển thị ở header, phân quyền ADMIN/USER và MapStruct chuyển Entity sang DTO. Không dùng Thymeleaf Layout Dialect.

## Chạy

```powershell
mvn spring-boot:run
```

Mở `http://localhost:8091`. H2 tự tạo dữ liệu mẫu ở lần chạy đầu.

| Role | Email | Mật khẩu |
|---|---|---|
| ADMIN | `admin@example.test` | `Admin@123` |
| USER | `user@example.test` | `User@123` |

`/demo/hello` cho khách xem; `/demo/user` yêu cầu đăng nhập; `/demo/admin` chỉ dành cho ADMIN. Đăng xuất bằng nút trên header. H2 Console: `/h2-console`, JDBC URL `jdbc:h2:file:./data/day9example1`, user `sa`, password trống.

## SQL Server tùy chọn

Tạo database `Day9Example1`, đặt `DB_USERNAME` và `DB_PASSWORD`, sau đó chạy `mvn spring-boot:run "-Dspring-boot.run.profiles=sqlserver"`.
