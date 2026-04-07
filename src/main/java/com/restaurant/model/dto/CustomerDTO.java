package com.restaurant.model.dto;

/**
 * Đối tượng vận chuyển dữ liệu (DTO) cho Khách hàng.
 * Dùng để hiển thị thông tin khách hàng trên giao diện người dùng.
 */
public class CustomerDTO {
    private Long id; // ID khách hàng
    private String customerCode; // Mã khách hàng
    private String fullName; // Họ và tên
    private String phone; // Số điện thoại
    private Integer points; // Điểm tích lũy
    private String rank; // Hạng thành viên (tiếng Việt)

    public CustomerDTO() {}

    public CustomerDTO(Long id, String customerCode, String fullName, String phone, Integer points, String rank) {
        this.id = id;
        this.customerCode = customerCode;
        this.fullName = fullName;
        this.phone = phone;
        this.points = points;
        this.rank = rank;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCustomerCode() { return customerCode; }
    public void setCustomerCode(String customerCode) { this.customerCode = customerCode; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public Integer getPoints() { return points; }
    public void setPoints(Integer points) { this.points = points; }
    public String getRank() { return rank; }
    public void setRank(String rank) { this.rank = rank; }
}