package com.restaurant.dao;

import com.restaurant.model.entity.DiningTable;
import com.restaurant.model.enumtype.TableStatus;
import java.util.List;

/**
 * Giao diện định nghĩa các thao tác dữ liệu cho Bàn ăn.
 */
public interface TableDAO {
    /** Lưu bàn ăn mới */
    void save(DiningTable table);
    /** Cập nhật thông tin bàn ăn */
    void update(DiningTable table);
    /** Xóa bàn ăn theo ID */
    void delete(Long id);
    /** Tìm bàn ăn theo ID */
    DiningTable findById(Long id);
    /** Tìm bàn ăn theo số hiệu bàn */
    DiningTable findByTableNo(String tableNo);
    /** Lấy danh sách toàn bộ bàn ăn */
    List<DiningTable> findAll();
    /** Tìm danh sách bàn ăn theo trạng thái */
    List<DiningTable> findByStatus(TableStatus status);
}
