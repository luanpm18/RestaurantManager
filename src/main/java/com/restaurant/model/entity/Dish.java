package com.restaurant.model.entity;

import com.restaurant.model.enumtype.DishCategory;
import jakarta.persistence.*;

/**
 * Thực thể đại diện cho Món ăn trong thực đơn.
 */
@Entity
@Table(name = "dishes")
public class Dish {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Mã ID món ăn

    @Column(name = "dish_code", nullable = false, unique = true, length = 30)
    private String dishCode; // Mã món ăn (ví dụ: M01, D05)

    @Column(name = "dish_name", nullable = false, length = 150)
    private String dishName; // Tên món ăn

    @Enumerated(EnumType.STRING)
    @Column(name = "category")
    private DishCategory category; // Phân loại (KHAI VỊ, MÓN CHÍNH, TRÁNG MIỆNG, ĐỒ UỐNG)

    @Column(name = "unit_price", nullable = false)
    private Double unitPrice; // Đơn giá niêm yết

    @Column(name = "is_available")
    private boolean available = true; // Trạng thái sẵn sàng phục vụ

    public Dish() {}

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getDishCode() { return dishCode; }
    public void setDishCode(String dishCode) { this.dishCode = dishCode; }

    public String getDishName() { return dishName; }
    public void setDishName(String dishName) { this.dishName = dishName; }

    public DishCategory getCategory() { return category; }
    public void setCategory(DishCategory category) { this.category = category; }

    public Double getUnitPrice() { return unitPrice; }
    public void setUnitPrice(Double unitPrice) { this.unitPrice = unitPrice; }

    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
}