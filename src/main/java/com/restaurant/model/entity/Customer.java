package com.restaurant.model.entity;

import com.restaurant.model.enumtype.CustomerType;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Thực thể đại diện cho Khách hàng trong hệ thống.
 * Lưu trữ thông tin cá nhân, điểm thưởng và hạng khách hàng.
 */
@Entity
@Table(name = "customers")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Mã ID tự tăng

    @Column(name = "customer_code", nullable = false, unique = true, length = 20)
    private String customerCode; // Mã khách hàng duy nhất

    @Column(name = "full_name", nullable = false, length = 150)
    private String fullName; // Họ và tên khách hàng

    @Column(name = "phone", length = 20)
    private String phone; // Số điện thoại liên lạc

    @Column(name = "active")
    private boolean active = true; // Trạng thái hoạt động

    @Column(name = "points")
    private Integer points = 0; // Điểm tích lũy

    @Enumerated(EnumType.STRING)
    @Column(name = "customer_type")
    private CustomerType customerType = CustomerType.NEW; // Phân hạng khách hàng

    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL)
    private List<FoodOrder> orders = new ArrayList<>(); // Danh sách hóa đơn

    public Customer() {}

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCustomerCode() { return customerCode; }
    public void setCustomerCode(String customerCode) { this.customerCode = customerCode; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    public Integer getPoints() { 
        return points == null ? 0 : points; 
    }
    public void setPoints(Integer points) { this.points = points; }

    public CustomerType getCustomerType() { return customerType; }
    public void setCustomerType(CustomerType customerType) { this.customerType = customerType; }

    public List<FoodOrder> getOrders() { return orders; }
    public void setOrders(List<FoodOrder> orders) { this.orders = orders; }
}