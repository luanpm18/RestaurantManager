package com.restaurant.service;
import com.restaurant.model.entity.Dish;
import java.util.List;

/**
 * Giao diện định nghĩa các nghiệp vụ liên quan đến Thực đơn/Món ăn.
 */
public interface DishService {
    /** Thêm món ăn mới vào thực đơn */
    void addDish(Dish dish);
    /** Lấy danh sách toàn bộ món ăn trong hệ thống */
    List<Dish> getAllDishes();
    /** Lấy danh sách món ăn đang sẵn sàng phục vụ cho khách hàng */
    List<Dish> getMenuForCustomer();
    /** Tìm món ăn theo ID */
    Dish getDishById(Long id);
    /** Cập nhật giá bán của một món ăn */
    void updateDishPrice(Long id, Double newPrice);
    /** Cập nhật toàn bộ thông tin một món ăn */
    void updateDish(Dish dish);
    /** Xóa món ăn khỏi hệ thống */
    void deleteDish(Long id);
}