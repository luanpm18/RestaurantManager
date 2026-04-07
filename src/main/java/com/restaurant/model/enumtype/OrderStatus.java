package com.restaurant.model.enumtype;

/**
 * Trạng thái của một Đơn hàng/Hóa đơn.
 */
public enum OrderStatus {
    PENDING("Chờ xác nhận"),
    CONFIRMED("Đã xác nhận"),
    SERVED("Đã phục vụ"),
    CANCELLED("Đã hủy"),
    UNPAID("Chưa thanh toán"),
    PAID("Đã thanh toán");

    private final String displayName;

    OrderStatus(String displayName) {
        this.displayName = displayName;
    }

    /** Lấy tên hiển thị trạng thái tiếng Việt */
    public String getDisplayName() {
        return displayName;
    }
}