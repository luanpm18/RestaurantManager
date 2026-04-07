package com.restaurant.model.entity;

import com.restaurant.model.enumtype.TableStatus;
import jakarta.persistence.*;

/**
 * Thực thể đại diện cho Bàn ăn trong nhà hàng.
 */
@Entity
@Table(name = "dining_tables")
public class DiningTable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // ID định danh

    @Column(name = "table_no", nullable = false, unique = true)
    private String tableNo; // Số hiệu bàn (ví dụ: B01, B02)

    @Column(name = "capacity")
    private Integer capacity; // Sức chứa (số người tối đa)

    @Enumerated(EnumType.STRING)
    private TableStatus status = TableStatus.AVAILABLE; // Trạng thái bàn (TRỐNG, ĐANG CÓ KHÁCH, ĐÃ ĐẶT)

    public DiningTable() {}

    public DiningTable(String tableNo, Integer capacity) {
        this.tableNo = tableNo;
        this.capacity = capacity;
    }

    public DiningTable(String tableNo, Integer capacity, TableStatus status) {
        this.tableNo = tableNo;
        this.capacity = capacity;
        this.status = status;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTableNo() { return tableNo; }
    public void setTableNo(String tableNo) { this.tableNo = tableNo; }

    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }

    public TableStatus getStatus() { return status; }
    public void setStatus(TableStatus status) { this.status = status; }

    /**
     * Hiển thị thông tin bàn dưới dạng chuỗi (Số hiệu bàn + Trạng thái).
     */
    @Override
    public String toString() {
        return tableNo + " (" + (status != null ? status.getDisplayName() : "N/A") + ")";
    }
}
