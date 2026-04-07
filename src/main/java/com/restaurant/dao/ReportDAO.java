package com.restaurant.dao;

import java.util.List;

/**
 * Giao diện định nghĩa các thao tác dữ liệu cho báo cáo và thống kê.
 */
public interface ReportDAO {
    // Nhóm A: Truy vấn cơ bản
    /** Thu thập tổng doanh thu toàn hệ thống */
    Double getTotalRevenue();
    /** Thu thập tổng số lượng đơn hàng */
    Long getTotalOrders();

    // Nhóm B: Truy vấn sản phẩm/món ăn
    /** Lấy danh sách món ăn bán chạy nhất */
    List<Object[]> getTopSellingDishes(int limit);
    /** Lấy danh sách món ăn chưa bao giờ được đặt */
    List<Object[]> getDishesNeverOrdered();

    // Nhóm C: Truy vấn doanh thu & Khách hàng
    /** Lấy doanh thu theo từng tháng trong năm */
    List<Object[]> getRevenueByMonth(int year);
    /** Lấy doanh thu theo từng ngày trong tháng */
    List<Object[]> getRevenueByDay(int month, int year);
    /** Lấy danh sách khách hàng chi tiêu nhiều nhất */
    List<Object[]> getTopSpendingCustomers(int limit);

    // Nhóm D: Quản trị
    /** Thống kê số lượng đơn hàng theo trạng thái */
    List<Object[]> getOrderCountByStatus();
    /** Tính giá trị trung bình của mỗi đơn hàng */
    Double getAverageOrderValue();
}