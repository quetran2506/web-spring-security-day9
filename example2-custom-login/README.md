# Ví dụ 2 — Custom Login bằng username hoặc email

Ví dụ dùng Spring Boot 4.1.1, Spring Security 7.1.x, Spring Data JPA, MapStruct và Thymeleaf Layout Dialect. `UserDetailsService` tìm tài khoản theo username hoặc email; principal mang theo họ tên, email, ảnh và Role để header hiển thị sau khi đăng nhập.

## Chạy

```powershell
mvn spring-boot:run
```

Mở `http://localhost:8092`.

| Role | Username | Email | Mật khẩu |
|---|---|---|---|
| ADMIN | `admin01` | `admin01@example.test` | `Admin@123` |
| USER | `user01` | `user01@example.test` | `User@123` |

Thử `/admin` để xem kiểm tra role; tài khoản USER bị từ chối. `/profile` yêu cầu đăng nhập. H2 Console ở `/h2-console`, JDBC URL `jdbc:h2:file:./data/day9example2`.

SQL Server là profile tùy chọn: tạo database `Day9Example2`, đặt `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`, rồi chạy `mvn spring-boot:run "-Dspring-boot.run.profiles=sqlserver"`.
