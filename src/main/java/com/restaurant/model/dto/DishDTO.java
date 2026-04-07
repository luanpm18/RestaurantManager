package com.restaurant.model.dto;

/**
 * Đối tượng vận chuyển dữ liệu (DTO) cho Món ăn.
 */
public class DishDTO {
    private Long id; // ID món ăn
    private String dishCode; // Mã món ăn
    private String dishName; // Tên món ăn
    private Double unitPrice; // Đơn giá
    private String category; // Danh mục (tiếng Việt)

    public DishDTO() {}

    public DishDTO(Long id, String dishCode, String dishName, Double unitPrice, String category) {
        this.id = id;
        this.dishCode = dishCode;
        this.dishName = dishName;
        this.unitPrice = unitPrice;
        this.category = category;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getDishCode() { return dishCode; }
    public void setDishCode(String dishCode) { this.dishCode = dishCode; }
    public String getDishName() { return dishName; }
    public void setDishName(String dishName) { this.dishName = dishName; }
    public Double getUnitPrice() { return unitPrice; }
    public void setUnitPrice(Double unitPrice) { this.unitPrice = unitPrice; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
}