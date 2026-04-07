package com.restaurant.model.enumtype;

/**
 * Trạng thái của một Bàn ăn.
 */
public enum TableStatus {
    AVAILABLE("Trống"),
    OCCUPIED("Đang có khách"),
    RESERVED("Đã đặt trước"),
    OUT_OF_ORDER("Đang sửa chữa");

    private final String displayName;

    TableStatus(String displayName) {
        this.displayName = displayName;
    }

    /** Lấy tên hiển thị trạng thái tiếng Việt */
    public String getDisplayName() {
        return displayName;
    }

    /** Tìm kiếm trạng thái dựa trên tên hiển thị tiếng Việt */
    public static TableStatus valueOfDisplayName(String displayName) {
        for (TableStatus status : values()) {
            if (status.getDisplayName().equals(displayName)) return status;
        }
        return AVAILABLE;
    }
}
