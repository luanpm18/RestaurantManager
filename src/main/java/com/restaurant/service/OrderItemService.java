package com.restaurant.service;
import com.restaurant.model.entity.OrderItem;
import java.util.List;

/**
 * Giao diện định nghĩa các nghiệp vụ liên quan đến Chi tiết đơn hàng.
 */
public interface OrderItemService {
    /** Lấy danh sách chi tiết món ăn của một hóa đơn cụ thể */
    List<OrderItem> getItemsByOrderId(Long orderId);
}