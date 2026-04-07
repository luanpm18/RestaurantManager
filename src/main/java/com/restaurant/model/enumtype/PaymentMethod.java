package com.restaurant.model.enumtype;

/**
 * Các phương thức thanh toán được hỗ trợ.
 */
public enum PaymentMethod {
    CASH("Tiền mặt"),
    BANK_TRANSFER("Chuyển khoản"),
    E_WALLET("Ví điện tử"),
    CREDIT_CARD("Thẻ tín dụng");

    private final String displayName;

    PaymentMethod(String displayName) {
        this.displayName = displayName;
    }

    /** Lấy tên hiển thị phương thức tiếng Việt */
    public String getDisplayName() {
        return displayName;
    }
}