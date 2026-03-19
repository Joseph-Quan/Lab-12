# Android HttpURLConnection Demo

Ứng dụng Android đơn giản minh họa cách sử dụng `HttpURLConnection` để tải dữ liệu từ một API (JSON) và hiển thị lên giao diện người dùng.

## Tính năng
- Sử dụng `HttpURLConnection` để thực hiện các yêu cầu mạng (Network Requests).
- Sử dụng `ExecutorService` để chạy tác vụ ngầm (Background Thread), tránh gây treo giao diện (ANR).
- Cập nhật giao diện thông qua `Handler` và `Looper.getMainLooper()`.
- Hiển thị dữ liệu JSON trong `TextView` có khả năng cuộn (`ScrollingMovementMethod`).

## Kết quả thực tế

|        Trạng thái ban đầu         |     Sau khi tải dữ liệu      |
|:---------------------------------:|:----------------------------:|
| ![Trạng thái ban đầu](before.png) | ![Dữ liệu đã tải](after.png) |

## Cách hoạt động
1. **Giao diện:** Gồm một `TextView` để hiển thị kết quả và một `Button` để kích hoạt việc tải dữ liệu.
2. **Quyền truy cập:** Đã thêm quyền `<uses-permission android:name="android.permission.INTERNET" />` trong `AndroidManifest.xml`.
3. **Xử lý mạng:**
   - Khi nhấn nút "Download Data", ứng dụng sẽ khởi tạo một luồng phụ.
   - Kết nối tới URL: `https://jsonplaceholder.typicode.com/users`.
   - Đọc luồng dữ liệu (`InputStream`) và chuyển đổi thành chuỗi.
   - Đưa chuỗi kết quả về luồng chính (Main Thread) để hiển thị lên màn hình.

## Mã nguồn tiêu biểu (MainActivity.java)
```java
URL url = new URL("https://jsonplaceholder.typicode.com/users");
HttpURLConnection conn = (HttpURLConnection) url.openConnection();
conn.setRequestMethod("GET");

if (conn.getResponseCode() == HttpURLConnection.HTTP_OK) {
    BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
    // Đọc dữ liệu...
}
```
