package com.restaurant.service.impl;

import com.restaurant.dao.FoodOrderDAO;
import com.restaurant.dao.impl.FoodOrderDAOImpl;
import com.restaurant.model.entity.FoodOrder;
import com.restaurant.model.enumtype.OrderStatus;
import com.restaurant.service.OrderService;
import java.time.LocalDate;
import java.util.List;

/**
 * Triển khai các nghiệp vụ xử lý Đơn hàng và Doanh thu.
 */
public class OrderServiceImpl implements OrderService {

    private FoodOrderDAO orderDAO = new FoodOrderDAOImpl();

    /** Thực hiện đặt món mới */
    @Override
    public void placeOrder(FoodOrder order) {
        if (order.getStatus() == null) {
            order.setStatus(OrderStatus.PENDING); // Mặc định là chờ xác nhận
        }
        orderDAO.save(order);
    }

    /** Lấy danh sách toàn bộ hóa đơn */
    @Override
    public List<FoodOrder> getAllOrders() {
        return orderDAO.findAll();
    }

    /** Xác nhận đơn hàng */
    @Override
    public void confirmOrder(Long orderId) {
        orderDAO.updateStatus(orderId, OrderStatus.CONFIRMED);
    }

    /** Hủy bỏ đơn hàng */
    @Override
    public void cancelOrder(Long orderId) {
        orderDAO.updateStatus(orderId, OrderStatus.CANCELLED);
    }

    /** Tính doanh thu trong ngày của một nhân viên */
    @Override
    public Double getDailySalesByEmployee(String employeeCode) {
        return orderDAO.getTotalSalesByEmployee(employeeCode, LocalDate.now());
    }

    /** Đếm số lượng đơn hàng trong ngày của một nhân viên */
    @Override
    public Long countDailyOrdersByEmployee(String employeeCode) {
        return orderDAO.countOrdersByEmployee(employeeCode, LocalDate.now());
    }

    /** Tính tổng doanh thu toàn hệ thống trong ngày hiện tại */
    @Override
    public Double getGlobalDailySales() {
        return orderDAO.getTotalSales(LocalDate.now());
    }

    /** Đếm tổng số đơn hàng toàn hệ thống trong ngày hiện tại */
    @Override
    public Long getGlobalDailyOrderCount() {
        return orderDAO.countOrders(LocalDate.now());
    }
}