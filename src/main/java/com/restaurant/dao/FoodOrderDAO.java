package com.restaurant.dao;

import com.restaurant.model.entity.FoodOrder;
import com.restaurant.model.enumtype.OrderStatus;
import java.time.LocalDate;
import java.util.List;

/**
 * Giao diện định nghĩa các thao tác dữ liệu cho Đơn hàng món ăn.
 */
public interface FoodOrderDAO {
    void save(FoodOrder order);
    List<FoodOrder> findAll();
    FoodOrder findById(Long id);
    void updateStatus(Long id, OrderStatus status);
    Double getTotalSalesByEmployee(String employeeCode, LocalDate date);
    Long countOrdersByEmployee(String employeeCode, LocalDate date);
    Double getTotalSales(LocalDate date);
    Long countOrders(LocalDate date);
}