package com.restaurant.model.enumtype;

/**
 * Các danh mục món ăn trong thực đơn.
 */
public enum DishCategory {
    APPETIZER("Món khai vị"),
    MAIN_COURSE("Món chính"),
    DESSERT("Món tráng miệng"),
    DRINK("Đồ uống"),
    SIDE_DISH("Món thêm");

    private final String displayName;

    DishCategory(String displayName) {
        this.displayName = displayName;
    }

    /** Lấy tên hiển thị tiếng Việt */
    public String getDisplayName() {
        return displayName;
    }

    /** Tìm kiếm enum từ tên hiển thị tiếng Việt */
    public static DishCategory valueOfDisplayName(String displayName) {
        for (DishCategory category : values()) {
            if (category.getDisplayName().equals(displayName)) return category;
        }
        return MAIN_COURSE; // Giá trị mặc định nếu không tìm thấy
    }
}