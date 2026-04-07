package com.restaurant.service.impl;
import com.restaurant.dao.DishDAO;
import com.restaurant.dao.impl.DishDAOImpl;
import com.restaurant.model.entity.Dish;
import com.restaurant.service.DishService;
import java.util.List;

/**
 * Triển khai các nghiệp vụ quản lý Thực đơn.
 */
public class DishServiceImpl implements DishService {
    private DishDAO dishDAO = new DishDAOImpl();

    /** Thêm món ăn mới */
    @Override
    public void addDish(Dish dish) {
        dishDAO.save(dish);
    }

    /** Lấy toàn bộ danh sách món ăn */
    @Override
    public List<Dish> getAllDishes() {
        return dishDAO.findAll();
    }

    /** Lấy danh sách các món đang sẵn sàng phục vụ */
    @Override
    public List<Dish> getMenuForCustomer() {
        return dishDAO.findAvailableDishes();
    }

    /** Tìm món ăn theo ID */
    @Override
    public Dish getDishById(Long id) {
        return dishDAO.findById(id);
    }

    /** Cập nhật riêng đơn giá của món ăn */
    @Override
    public void updateDishPrice(Long id, Double newPrice) {
        Dish dish = dishDAO.findById(id);
        if (dish != null) {
            dish.setUnitPrice(newPrice);
            dishDAO.update(dish);
        }
    }

    /** Cập nhật thông tin chi tiết món ăn */
    @Override
    public void updateDish(Dish dish) {
        dishDAO.update(dish);
    }

    /** Xóa món ăn khỏi thực đơn (xóa mềm bằng cách đặt available = false) */
    @Override
    public void deleteDish(Long id) {
        Dish dish = dishDAO.findById(id);
        if (dish != null) {
            dish.setAvailable(false);
            dishDAO.update(dish);
        }
    }
}