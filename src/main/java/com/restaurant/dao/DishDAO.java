package com.restaurant.dao;

import com.restaurant.model.entity.Dish;
import java.util.List;

/**
 * Giao diện định nghĩa các thao tác dữ liệu cho Món ăn.
 */
public interface DishDAO {
    /** Lưu món ăn mới */
    void save(Dish dish);
    /** Lấy toàn bộ thực đơn */
    List<Dish> findAll();
    /** Lấy các món đang sẵn sàng phục vụ */
    List<Dish> findAvailableDishes();
    /** Tìm món ăn theo ID */
    Dish findById(Long id);
    /** Cập nhật thông tin món ăn */
    void update(Dish dish);
}
