package com.restaurant.controller;

import com.restaurant.model.dto.DishDTO;
import com.restaurant.model.entity.Dish;
import com.restaurant.model.enumtype.DishCategory;
import com.restaurant.service.DishService;
import com.restaurant.service.impl.DishServiceImpl;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Controller quản lý danh mục món ăn.
 * Cung cấp các chức năng lấy menu, thêm, sửa, xóa và cập nhật giá món ăn.
 */
public class DishController {
    private final DishService dishService = new DishServiceImpl();

    /**
     * Lấy danh sách thực đơn các món ăn đang sẵn sàng phục vụ.
     * 
     * @return Danh sách DishDTO chứa thông tin món ăn.
     */
    public List<DishDTO> getAvailableMenu() {
        return dishService.getMenuForCustomer().stream()
                .map(d -> new DishDTO(d.getId(), d.getDishCode(), d.getDishName(), d.getUnitPrice(), d.getCategory().getDisplayName()))
                .collect(Collectors.toList());
    }

    /**
     * Tạo mới một món ăn và thêm vào thực đơn.
     * 
     * @param dto Đối tượng DishDTO chứa thông tin cơ bản của món ăn.
     * @param category Danh mục phân loại của món ăn (Khai vị, Món chính, Đồ uống, ...).
     */
    public void createDish(DishDTO dto, DishCategory category) {
        Dish d = new Dish();
        d.setDishCode(dto.getDishCode());
        d.setDishName(dto.getDishName());
        d.setUnitPrice(dto.getUnitPrice());
        d.setCategory(category);
        dishService.addDish(d);
    }

    /**
     * Cập nhật giá bán mới cho một món ăn.
     * 
     * @param id ID của món ăn cần cập nhật.
     * @param newPrice Giá bán mới.
     */
    public void updateDishPrice(Long id, Double newPrice) {
        dishService.updateDishPrice(id, newPrice);
    }

    /**
     * Cập nhật thông tin chi tiết của một món ăn đã tồn tại.
     * 
     * @param dto Đối tượng DishDTO chứa thông tin cập nhật.
     * @param category Danh mục phân loại mới (nếu có thay đổi).
     */
    public void updateDish(DishDTO dto, DishCategory category) {
        Dish d = dishService.getDishById(dto.getId());
        if (d != null) {
            d.setDishCode(dto.getDishCode());
            d.setDishName(dto.getDishName());
            d.setUnitPrice(dto.getUnitPrice());
            d.setCategory(category);
            dishService.updateDish(d);
        }
    }

    /**
     * Xóa một món ăn khỏi hệ thống dựa trên ID.
     * 
     * @param id ID của món ăn cần xóa.
     */
    public void deleteDish(Long id) {
        dishService.deleteDish(id);
    }
}