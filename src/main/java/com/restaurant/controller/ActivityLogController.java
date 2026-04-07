package com.restaurant.controller;

import com.restaurant.dao.ActivityLogDAO;
import com.restaurant.dao.impl.ActivityLogDAOImpl;
import com.restaurant.model.entity.ActivityLog;

import java.util.List;

/**
 * Controller quản lý nhật ký hoạt động (Activity Log) của hệ thống.
 * Cung cấp các phương thức để ghi log, lấy danh sách log và xóa toàn bộ log.
 */
public class ActivityLogController {
    // Khởi tạo đối tượng DAO để tương tác với cơ sở dữ liệu nhật ký
    private final ActivityLogDAO activityLogDAO = new ActivityLogDAOImpl();

    /**
     * Ghi lại một hành động của người dùng vào hệ thống.
     * 
     * @param actionUser Tên người dùng thực hiện hành động.
     * @param actionType Loại hành động (ví dụ: LOGIN, ADD_ORDER, DELETE_ITEM, ...).
     * @param description Mô tả chi tiết về hành động.
     */
    public void logAction(String actionUser, String actionType, String description) {
        try {
            // Tạo đối tượng log mới với thông tin cung cấp
            ActivityLog log = new ActivityLog(actionUser, actionType, description);
            // Lưu log vào cơ sở dữ liệu
            activityLogDAO.addLog(log);
        } catch (Exception e) {
            // In lỗi ra console nếu có vấn đề xảy ra trong quá trình ghi log
            e.printStackTrace();
        }
    }

    /**
     * Lấy danh sách các bản ghi nhật ký gần đây nhất với số lượng giới hạn.
     * 
     * @param limit Số lượng bản ghi tối đa muốn lấy.
     * @return Danh sách các đối tượng ActivityLog.
     */
    public List<ActivityLog> getRecentLogs(int limit) {
        return activityLogDAO.getLogsByLimit(limit);
    }
    
    /**
     * Lấy toàn bộ danh sách bản ghi nhật ký có trong hệ thống.
     * 
     * @return Danh sách tất cả các đối tượng ActivityLog.
     */
    public List<ActivityLog> getAllLogs() {
        return activityLogDAO.getAllLogs();
    }

    /**
     * Xóa toàn bộ các bản ghi nhật ký trong cơ sở dữ liệu.
     * 
     * @throws Exception Các lỗi phát sinh trong quá trình xóa dữ liệu (ví dụ: lỗi kết nối DB).
     */
    public void deleteAllLogs() throws Exception {
        activityLogDAO.deleteAllLogs();
    }
}
