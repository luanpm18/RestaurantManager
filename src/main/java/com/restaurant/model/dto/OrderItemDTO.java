package com.restaurant.model.dto;

/**
 * Đối tượng vận chuyển dữ liệu (DTO) cho Chi tiết đơn hàng.
 * Dùng để truyền thông tin món ăn và số lượng trong một đơn hàng.
 */
public class OrderItemDTO {
    private Long dishId; // ID món ăn
    private String dishName; // Tên món ăn
    private Integer quantity; // Số lượng đặt
    private Double unitPrice; // Đơn giá tại thời điểm đặt

    public OrderItemDTO() {}

    public OrderItemDTO(Long dishId, String dishName, Integer quantity, Double unitPrice) {
        this.dishId = dishId;
        this.dishName = dishName;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public OrderItemDTO(String dishName, Integer quantity, Double unitPrice) {
        this.dishName = dishName;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public Long getDishId() { return dishId; }
    public void setDishId(Long dishId) { this.dishId = dishId; }

    public String getDishName() { return dishName; }
    public void setDishName(String dishName) { this.dishName = dishName; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public Double getUnitPrice() { return unitPrice; }
    public void setUnitPrice(Double unitPrice) { this.unitPrice = unitPrice; }

    /** Tính tổng tiền cho món ăn này (số lượng * đơn giá) */
    public Double getTotalPrice() {
        return quantity * unitPrice;
    }
}