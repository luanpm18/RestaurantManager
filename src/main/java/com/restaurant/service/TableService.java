package com.restaurant.service;

import com.restaurant.model.entity.DiningTable;
import com.restaurant.model.enumtype.TableStatus;
import java.util.List;

/**
 * Giao diện định nghĩa các nghiệp vụ liên quan đến quản lý Bàn ăn.
 */
public interface TableService {
    /** Thêm một bàn ăn mới vào hệ thống */
    void addTable(String tableNo, Integer capacity);
    /** Cập nhật trạng thái hiện tại của bàn ăn (Trống, Có khách, Đã đặt) */
    void updateTableStatus(Long tableId, TableStatus status);
    /** Lấy danh sách toàn bộ các bàn ăn */
    List<DiningTable> getAllTables();
    /** Tìm thông tin bàn ăn theo ID */
    DiningTable getTableById(Long id);
    /** Xóa bàn ăn khỏi hệ thống */
    void deleteTable(Long id);
}
