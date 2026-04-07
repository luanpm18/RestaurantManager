package com.restaurant.model.entity;

import com.restaurant.model.enumtype.OrderStatus; // Import đúng enum của bạn
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Thực thể đại diện cho một Hóa đơn (Đơn hàng) trong hệ thống.
 * Chứa thông tin về khách hàng, nhân viên thu ngân, bàn ăn và tổng tiền.
 */
@Entity
@Table(name = "orders")
public class FoodOrder {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Mã ID định danh hóa đơn

    @Column(name = "order_no", nullable = false)
    private String orderNo; // Số hóa đơn (ví dụ: HD001, HD002)
    
    @Column(name = "order_date", nullable = false)
    private LocalDate orderDate;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @ManyToOne
    @JoinColumn(name = "employee_code")
    private Employee cashier; // Nhân viên thu ngân (người thanh toán)

    @ManyToOne
    @JoinColumn(name = "table_id")
    private DiningTable table; // Bàn ăn (null nếu là đơn mang về)

    private Double totalAmount; // Tổng giá trị hóa đơn (sau giảm giá nếu có)

    // SỬA TẠI ĐÂY: Đổi String thành OrderStatus
    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private OrderStatus status = OrderStatus.PENDING; // Trạng thái: CHỜ, ĐÃ THANH TOÁN, ĐÃ HỦY

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
    private List<OrderItem> items = new ArrayList<>(); // Danh sách chi tiết các món trong hóa đơn

    public FoodOrder() { this.orderDate = LocalDate.now(); }

    // Getter và Setter
    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getOrderNo() { return orderNo; }
    public void setOrderNo(String orderNo) { this.orderNo = orderNo; }

    public LocalDate getOrderDate() { return orderDate; }
    public void setOrderDate(LocalDate orderDate) { this.orderDate = orderDate; }

    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }

    public Employee getCashier() { return cashier; }
    public void setCashier(Employee cashier) { this.cashier = cashier; }

    public Double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(Double totalAmount) { this.totalAmount = totalAmount; }

    public DiningTable getTable() { return table; }
    public void setTable(DiningTable table) { this.table = table; }

    public List<OrderItem> getItems() { return items; }
    public void setItems(List<OrderItem> items) { this.items = items; }
}