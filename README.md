# 🍽️ Restaurant Manager / Cafe MIS

Ứng dụng **Quản lý nhà hàng / Quán Cafe** xây dựng trên nền tảng Java Desktop (Windows), áp dụng mô hình phân tầng chuẩn và sử dụng các công nghệ hiện đại.

## 🚀 Tính năng nổi bật

- **Quản lý Đăng nhập & Phân quyền:** Hệ thống xác thực người dùng (Admin, Nhân viên).
- **Giao diện Bán hàng (POS - Employee Dashboard):**
  - Quản lý danh sách bàn, trạng thái bàn (trống, đang phục vụ, đã gọi món).
  - Đặt món ăn/thức uống, hỗ trợ quy trình "Mang về" (Takeaway).
  - Quy trình "Gọi món trước - Thanh toán sau".
  - Chức năng sửa/xóa món trên hóa đơn, thao tác linh hoạt.
- **Quản lý Thanh toán & Tích điểm Khách hàng:**
  - Tab "Thanh toán" chuyên dụng để xử lý các hóa đơn đang chờ (Pending bills).
  - Tự động tra cứu và cộng điểm khách hàng thân thiết (Loyalty Points) sau khi thanh toán thành công.
- **Báo cáo Thống kê (Admin Dashboard):**
  - Biểu đồ doanh thu với JFreeChart.
  - Báo cáo ca làm việc (Shift report) và thống kê thu chi chi tiết hàng ngày.

## 💻 Công nghệ & Kiến trúc

**1. Kiến trúc hệ thống:**
Dự án được ứng dụng chuẩn kiến trúc 3 lớp:
- **Presentation Layer (View):** Thiết kế giao diện với Java Swing (FlatLaf Look and Feel & Nimbus).
- **Business Logic Layer (Service):** Xử lý quy trình nghiệp vụ (Order, Payment, Loyalty Points).
- **Data Access Layer (DAO):** Tương tác với CSDL.

**2. Công nghệ sử dụng:**
- **Ngôn ngữ:** Java 21 (JDK 21).
- **Quản lý dự án:** Maven.
- **Database:** MySQL 8+.
- **ORM / Database Framework:** Hibernate 7.3 & JPA (Jakarta Persistence API 3.2).
- **Biểu đồ thống kê:** JFreeChart.
- **Giao diện hiện đại (Look & Feel):** FlatLaf.

## 🛠 Cài đặt & Khởi chạy

### Yêu cầu cấu hình:
- **JDK:** Phiên bản 21 trở lên.
- **MySQL:** Có sẵn Server và tạo trước database.
- **Maven:** Cài đặt sẵn môi trường Maven.

### Hướng dẫn chạy dự án:

1. **Clone / Tải dự án** về máy.
2. **Cấu hình Database:** Mở file `src/main/resources/META-INF/persistence.xml` (nếu có), kiểm tra và cập nhật các thông tin kết nối Database của bạn:
   ```xml
   <property name="jakarta.persistence.jdbc.url" value="jdbc:mysql://localhost:3306/ten_database_cua_ban"/>
   <property name="jakarta.persistence.jdbc.user" value="root"/>
   <property name="jakarta.persistence.jdbc.password" value="mat_khau_cua_ban"/>
   ```
3. **Cài đặt thư viện (Maven):**
   Mở terminal tại thư mục gốc dự án và chạy:
   ```bash
   mvn clean install
   ```
4. **Khởi chạy ứng dụng:**
   Khởi chạy class Entry Point trực tiếp từ IDE hoặc qua Maven:
   **`src/main/java/com/restaurant/MainApp.java`**

## 📂 Cấu trúc thư mục

```
RestaurantManager/
├── src/
│   ├── main/
│   │   ├── java/com/restaurant/
│   │   │   ├── dao/          # Database Access Object
│   │   │   ├── dto/          # Data Transfer Object (Dữ liệu truyền tải)
│   │   │   ├── model/        # Các Entity JPA ánh xạ với Database
│   │   │   ├── service/      # Logic nghiệp vụ (Interfaces & Impl)
│   │   │   ├── util/         # Các class tiện ích (JPAUtil...)
│   │   │   ├── view/         # Giao diện Swing cho Admin, Employee
│   │   │   └── MainApp.java  # Entry point
│   │   └── resources/
│   │       └── META-INF/
│   │           └── persistence.xml # Thông tin cấu hình Hibernate/JPA
└── pom.xml                   # Cấu hình cài đặt Maven dependencies
```
