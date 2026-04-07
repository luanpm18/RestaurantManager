package com.restaurant.model.dto;

import java.time.LocalDate;

/**
 * Đối tượng vận chuyển dữ liệu (DTO) cho Đơn hàng/Hóa đơn.
 */
public class FoodOrderDTO {
    private Long id; // ID hóa đơn
    private String orderNo; // Số hóa đơn (VD: HD001)
    private LocalDate orderDate; // Ngày lập hóa đơn
    private String customerName; // Tên khách hàng (hoặc "Khách lẻ")
    private Double totalAmount; // Tổng tiền thanh toán
    private String status; // Trạng thái (tiếng Việt)

    public FoodOrderDTO() {}

    public FoodOrderDTO(Long id, String orderNo, LocalDate orderDate, String customerName, Double totalAmount, String status) {
        this.id = id;
        this.orderNo = orderNo;
        this.orderDate = orderDate;
        this.customerName = customerName;
        this.totalAmount = totalAmount;
        this.status = status;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getOrderNo() { return orderNo; }
    public void setOrderNo(String orderNo) { this.orderNo = orderNo; }
    public LocalDate getOrderDate() { return orderDate; }
    public void setOrderDate(LocalDate orderDate) { this.orderDate = orderDate; }
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public Double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(Double totalAmount) { this.totalAmount = totalAmount; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}