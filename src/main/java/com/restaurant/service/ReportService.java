package com.restaurant.service;
import java.util.List;

/**
 * Giao diện định nghĩa các nghiệp vụ liên quan đến Báo cáo và Thống kê.
 */
public interface ReportService {
    /** Lấy tổng doanh thu tích lũy của toàn bộ hệ thống */
    Double getRevenue();
    /** Lấy danh sách các món ăn bán chạy nhất */
    List<Object[]> getTopSelling();
    /** Lấy thống kê doanh thu theo từng tháng trong năm */
    List<Object[]> getMonthlyRevenue(int year);
    /** Lấy thống kê doanh thu theo từng ngày trong một tháng cụ thể */
    List<Object[]> getDailyRevenue(int month, int year);
    /** Lấy tóm tắt số lượng đơn hàng theo trạng thái */
    List<Object[]> getOrderSummary();
    /** Lấy tổng số lượng đơn hàng đã thực hiện */
    Long getTotalOrders();
}