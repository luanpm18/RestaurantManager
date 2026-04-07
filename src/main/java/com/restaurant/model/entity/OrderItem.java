package com.restaurant.model.entity;

import jakarta.persistence.*;

/**
 * Thực thể đại diện cho một Chi tiết món ăn trong hóa đơn (OrderItem).
 */
@Entity
@Table(name = "order_items")
public class OrderItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Mã ID chi tiết hóa đơn

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private FoodOrder order; // Thuộc hóa đơn nào

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dish_id", nullable = false)
    private Dish dish; // Món ăn được chọn

    @Column(name = "quantity", nullable = false)
    private Integer quantity; // Số lượng món

    @Column(name = "price_at_order", nullable = false)
    private Double priceAtOrder; // Giá của món tại thời điểm đặt (để giữ lịch sử nếu giá món thay đổi)

    public OrderItem() {}

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public FoodOrder getOrder() { return order; }
    public void setOrder(FoodOrder order) { this.order = order; }

    public Dish getDish() { return dish; }
    public void setDish(Dish dish) { this.dish = dish; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public Double getPriceAtOrder() { return priceAtOrder; }
    public void setPriceAtOrder(Double priceAtOrder) { this.priceAtOrder = priceAtOrder; }
}