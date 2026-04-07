package com.restaurant.model.enumtype;

/**
 * Các hạng mức thành viên của khách hàng.
 */
public enum CustomerType {
    NEW("Khách mới"),
    REGULAR("Khách thân thiết"),
    VIP("Khách VIP");

    private final String displayName;

    CustomerType(String displayName) {
        this.displayName = displayName;
    }

    /** Lấy tên hiển thị theo tiếng Việt */
    public String getDisplayName() {
        return displayName;
    }
}