# TechShop

Ứng dụng TechShop là một project Spring Boot (Java 17) minh họa cửa hàng bán hàng điện tử nhỏ.

## Yêu cầu

- Java 17
- Maven (dùng `mvnw` có sẵn trong repo)
- MySQL (cục bộ hoặc container)

## Tệp quan trọng

- Cấu hình chính: [src/main/resources/application.properties](src/main/resources/application.properties)
- Cấu hình PayOS: [src/main/java/com/example/techshop/config/WebMVCConfig.java](src/main/java/com/example/techshop/config/WebMVCConfig.java)
- Controller thanh toán: [src/main/java/com/example/techshop/controller/admin/PaymentController.java](src/main/java/com/example/techshop/controller/admin/PaymentController.java)

## Biến môi trường (PayOS)

Chỉ cần đặt khi bạn dùng tính năng thanh toán. Không commit giá trị thật.

- `PAYOS_CLIENT_ID`
- `PAYOS_API_KEY`
- `PAYOS_CHECKSUM_KEY`

## Thiết lập nhanh (local)

1) Tạo database (nếu chưa có):

```sql
CREATE DATABASE IF NOT EXISTS techshop CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

2) Chỉnh `application.properties` nếu cần (`spring.datasource.*`, `server.port`).

3) Chạy ứng dụng (PowerShell):

```powershell
# (tùy chọn) đặt biến PayOS tạm cho phiên hiện tại
$env:PAYOS_CLIENT_ID="placeholder"
$env:PAYOS_API_KEY="placeholder"
$env:PAYOS_CHECKSUM_KEY="placeholder"

.\mvnw clean spring-boot:run
```

Hoặc build jar rồi chạy:

```powershell
.\mvnw clean package
java -jar target\TechShop-0.0.1-SNAPSHOT.jar
```

Ứng dụng sẽ khởi động ở cổng cấu hình trong `application.properties` (hiện là 8081).

## Chạy MySQL bằng Docker (gợi ý)

```powershell
docker run -d -p 3307:3306 --name techshop-mysql -e MYSQL_ROOT_PASSWORD=admin123 -e MYSQL_DATABASE=techshop mysql:latest
```

Sau đó đặt `spring.datasource.url=jdbc:mysql://localhost:3307/techshop` và chạy app.

## Vấn đề hay gặp & khắc phục

- Port bị chiếm: kiểm tra bằng `netstat -ano | findstr :8081` và dừng tiến trình (quyền admin) hoặc đổi `server.port`.
- PayOS bean không khởi tạo: đặt biến môi trường PayOS hoặc tạm tắt tính năng.
- MySQL không kết nối: kiểm tra `spring.datasource.*` và đảm bảo MySQL đang chạy.

## Muốn tôi làm gì tiếp theo?

- Thêm `docker-compose.yml` để khởi MySQL + app cùng lúc.
- Tạo script PowerShell để tự động đặt biến môi trường và chạy app.
- Viết hướng dẫn deploy lên server (Windows/Linux).

Ghi rõ chọn 1 mục, tôi sẽ tiếp tục thực hiện.