package com.restaurant.controller;

import com.restaurant.model.entity.DiningTable;
import com.restaurant.model.enumtype.TableStatus;
import com.restaurant.service.TableService;
import com.restaurant.service.impl.TableServiceImpl;
import java.util.List;

/**
 * Controller quản lý danh sách các bàn ăn trong nhà hàng.
 * Cung cấp các chức năng thêm, sửa trạng thái, lấy danh sách và xóa bàn.
 */
public class TableController {
    private final TableService tableService = new TableServiceImpl();

    /**
     * Thêm một bàn ăn mới vào hệ thống.
     * 
     * @param tableNo Số bàn hoặc tên bàn (ví dụ: "Bàn 01").
     * @param capacity Sức chứa tối đa của bàn (số người).
     */
    public void addTable(String tableNo, Integer capacity) {
        tableService.addTable(tableNo, capacity);
    }

    /**
     * Cập nhật trạng thái hiện tại của bàn (Trống, Có khách, Đã đặt, ...).
     * 
     * @param tableId ID của bàn cần cập nhật.
     * @param status Trạng thái mới.
     */
    public void updateStatus(Long tableId, TableStatus status) {
        tableService.updateTableStatus(tableId, status);
    }

    /**
     * Lấy danh sách tất cả các bàn ăn hiện có.
     * 
     * @return Danh sách các đối tượng DiningTable.
     */
    public List<DiningTable> getAllTables() {
        return tableService.getAllTables();
    }

    /**
     * Xóa một bàn ăn khỏi hệ thống dựa trên ID.
     * 
     * @param id ID của bàn cần xóa.
     */
    public void deleteTable(Long id) {
        tableService.deleteTable(id);
    }
}
