package com.restaurant.service;
import com.restaurant.model.entity.FoodOrder;
import java.util.List;

/**
 * Giao diện định nghĩa các nghiệp vụ xử lý đơn hàng và doanh thu.
 */
public interface OrderService {
    /** Khách hàng hoặc nhân viên thực hiện đặt món */
    void placeOrder(FoodOrder order);
    /** Lấy danh sách toàn bộ hóa đơn trong hệ thống */
    List<FoodOrder> getAllOrders();
    /** Xác nhận đơn hàng (chuyển trạng thái sang CONFIRMED) */
    void confirmOrder(Long orderId);
    /** Hủy đơn hàng và giải phóng bàn ăn (nếu có) */
    void cancelOrder(Long orderId);
    /** Lấy tổng doanh thu trong ngày của một nhân viên cụ thể */
    Double getDailySalesByEmployee(String employeeCode);
    /** Đếm tổng số đơn hàng đã hoàn thành trong ngày của một nhân viên */
    Long countDailyOrdersByEmployee(String employeeCode);
    /** Lấy tổng doanh thu toàn hệ thống trong ngày hiện tại */
    Double getGlobalDailySales();
    /** Đếm tổng số đơn hàng toàn hệ thống trong ngày hiện tại */
    Long getGlobalDailyOrderCount();
}