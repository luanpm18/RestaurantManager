package com.restaurant.service.impl;
import com.restaurant.dao.OrderItemDAO;
import com.restaurant.dao.impl.OrderItemDAOImpl;
import com.restaurant.model.entity.OrderItem;
import com.restaurant.service.OrderItemService;
import java.util.List;

/**
 * Triển khai các nghiệp vụ quản lý Chi tiết món ăn trong đơn hàng.
 */
public class OrderItemServiceImpl implements OrderItemService {
    private OrderItemDAO orderItemDAO = new OrderItemDAOImpl();

    /** Lấy toàn bộ danh sách các món ăn thuộc một mã hóa đơn nhất định */
    @Override
    public List<OrderItem> getItemsByOrderId(Long orderId) {
        return orderItemDAO.findByOrderId(orderId);
    }
}