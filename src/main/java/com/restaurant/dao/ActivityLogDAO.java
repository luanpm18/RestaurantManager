package com.restaurant.dao;

import com.restaurant.model.entity.ActivityLog;
import java.util.List;

/**
 * Giao diện (Interface) định nghĩa các thao tác dữ liệu cho Nhật ký hoạt động.
 */
public interface ActivityLogDAO {
    /**
     * Thêm một bản ghi nhật ký mới.
     */
    void addLog(ActivityLog log);

    /**
     * Lấy toàn bộ danh sách nhật ký.
     */
    List<ActivityLog> getAllLogs();

    /**
     * Lấy danh sách nhật ký với số lượng giới hạn.
     */
    List<ActivityLog> getLogsByLimit(int limit);

    /**
     * Xóa sạch toàn bộ dữ liệu nhật ký.
     */
    void deleteAllLogs();
}
