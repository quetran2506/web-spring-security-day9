-- Chạy thủ công trên SQL Server nếu muốn dùng SQL Server thay cho H2 mặc định.
IF DB_ID(N'Day9Example3') IS NULL CREATE DATABASE Day9Example3;
GO
-- Chọn Spring profile 'sqlserver' và đặt DB_URL, DB_USERNAME, DB_PASSWORD.
-- Hibernate tự tạo/cập nhật bảng theo các entity trong source.
