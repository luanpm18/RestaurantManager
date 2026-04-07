package com.restaurant.dao;

import com.restaurant.model.entity.OrderItem;
import java.util.List;

/**
 * Giao diện định nghĩa các thao tác dữ liệu cho Món ăn trong đơn hàng.
 */
public interface OrderItemDAO {
    /** Tìm danh sách món ăn theo mã hóa đơn */
    List<OrderItem> findByOrderId(Long orderId);
}